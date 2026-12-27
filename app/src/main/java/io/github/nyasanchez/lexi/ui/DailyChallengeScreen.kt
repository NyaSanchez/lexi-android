package io.github.nyasanchez.lexi.ui

import android.content.Context
import android.content.Intent
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.clearText
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.produceState
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import io.github.nyasanchez.lexi.R
import io.github.nyasanchez.lexi.data.progress.PracticeSessionStore
import io.github.nyasanchez.lexi.data.progress.SavedGame
import io.github.nyasanchez.lexi.data.vocabulary.VocabularyLevel
import io.github.nyasanchez.lexi.domain.daily.DailyChallenge
import io.github.nyasanchez.lexi.domain.daily.DailyChallenges
import io.github.nyasanchez.lexi.domain.game.GameState
import io.github.nyasanchez.lexi.domain.game.GameStatus
import io.github.nyasanchez.lexi.domain.game.GuessError
import io.github.nyasanchez.lexi.domain.game.SubmissionResult
import io.github.nyasanchez.lexi.domain.game.WordGame
import java.time.LocalDate
import java.time.ZoneId
import java.util.Locale
import java.util.UUID
import kotlinx.coroutines.delay

/** Clave de la partida del reto en este teléfono, separada por cuenta como las de la práctica. */
private fun dailySessionKey(owner: String) = PracticeSessionStore.key("daily", VocabularyLevel.BASIC, owner)

/** Indica si el reto de ese día quedó a medias en este teléfono. */
internal fun hasDailyInProgress(context: Context, owner: String, date: LocalDate): Boolean =
    PracticeSessionStore(context).load(dailySessionKey(owner))
        ?.let { it.entryId == date.toString() && it.attempts.isNotEmpty() } == true

/**
 * Reto de un día: una sola partida de seis intentos. Salir a medias conserva los intentos.
 * Si se abre antes de medianoche y se termina después, se resuelve la palabra que se abrió.
 * `played` es el resultado ya guardado de ese día, que puede venir de otro teléfono.
 */
@Composable
fun DailyChallengeScreen(
    challenge: DailyChallenge,
    owner: String,
    played: SavedGame?,
    nextWordInMillis: (LocalDate) -> Long?,
    onGoBack: () -> Unit,
    saveState: SaveUiState,
    onSave: (SavedGame) -> Unit,
) {
    val context = LocalContext.current
    val store = remember { PracticeSessionStore(context) }
    val key = remember(owner) { dailySessionKey(owner) }
    val day = challenge.date.toString()
    val exercise = remember(challenge) { challenge.exercise }
    val mode = PracticeMode.forAnswerLanguage(challenge.answerLanguage)
    fun saved() = store.load(key)?.takeIf { it.entryId == day }

    var attempts by rememberSaveable(key, day, stateSaver = AttemptsSaver) {
        mutableStateOf(saved()?.attempts ?: emptyList<String>())
    }
    val input = rememberSaveable(key, day, saver = TextFieldState.Saver) { TextFieldState() }
    val sessionId = rememberSaveable(key, day) {
        saved()?.sessionId ?: (DailyChallenges.sessionPrefix(challenge.date) + UUID.randomUUID())
    }
    var completedAt by rememberSaveable(key, day) { mutableLongStateOf(saved()?.completedAt ?: 0L) }
    var completedZone by rememberSaveable(key, day) { mutableStateOf(saved()?.zoneId ?: "") }
    // Al volver a un reto terminado se muestra directamente su resultado.
    var showResult by rememberSaveable(key, day) { mutableStateOf(completedAt > 0) }
    var errorName by rememberSaveable(key, day) { mutableStateOf<String?>(null) }
    var rejectedDraft by rememberSaveable(key, day) { mutableStateOf<String?>(null) }
    var showExitDialog by rememberSaveable { mutableStateOf(false) }

    val game = remember(exercise, attempts) {
        runCatching { WordGame.restore(exercise, attempts) }.getOrElse { WordGame(exercise) }
    }
    val state = game.state
    LaunchedEffect(key, day, attempts, completedAt, completedZone) {
        store.save(key, PracticeSessionStore.Session(day, attempts, sessionId, completedAt, completedZone))
    }

    val completedGame = remember(state, completedAt, completedZone) {
        if (state.status != GameStatus.IN_PROGRESS && completedAt > 0) {
            SavedGame.from(state, sessionId, completedAt, completedZone)
        } else null
    }
    val saveStatus = when {
        completedGame == null -> SaveStatus.IDLE
        saveState.sessionId == sessionId -> saveState.status
        played?.sessionId == sessionId -> SaveStatus.SAVED
        else -> SaveStatus.SAVING
    }
    LaunchedEffect(completedGame) {
        completedGame?.let(onSave)
    }

    val keyboard = LocalSoftwareKeyboardController.current
    val focus = LocalFocusManager.current
    fun leave() {
        keyboard?.hide()
        focus.clearFocus()
        onGoBack()
    }
    fun requestExit() {
        when (saveStatus) {
            SaveStatus.SAVING -> Unit
            SaveStatus.ERROR -> showExitDialog = true
            else -> leave()
        }
    }
    BackHandler { requestExit() }

    // El reto se juega una vez: si ya hay un resultado de otro teléfono, se muestra ese.
    val playedElsewhere = played?.takeIf { it.sessionId != sessionId && completedGame == null }
    when {
        playedElsewhere != null -> DailyResult(
            challenge, playedElsewhere.won, playedElsewhere.attempts, null,
            SaveStatus.SAVED, onRetrySave = {}, nextWordInMillis = nextWordInMillis, onGoBack = ::requestExit,
        )
        completedGame != null && showResult -> DailyResult(
            challenge, completedGame.won, completedGame.attempts, state,
            saveStatus, onRetrySave = { onSave(completedGame) }, nextWordInMillis = nextWordInMillis, onGoBack = ::requestExit,
        )
        else -> PracticeContent(
            mode = mode,
            level = challenge.entry.level,
            cefr = challenge.entry.cefr,
            state = state,
            position = null,
            total = null,
            input = input,
            error = errorName?.takeIf { rejectedDraft == input.text.toString() }?.let { GuessError.valueOf(it) },
            showResult = false,
            onShowResult = { showResult = true },
            onSubmit = {
                when (val result = game.submit(input.text.toString())) {
                    is SubmissionResult.Accepted -> {
                        if (result.state.status != GameStatus.IN_PROGRESS) {
                            completedAt = System.currentTimeMillis()
                            completedZone = ZoneId.systemDefault().id
                        }
                        attempts = result.state.guesses.map { it.word }
                        input.clearText()
                        errorName = null
                        keyboard?.hide()
                        focus.clearFocus()
                    }
                    is SubmissionResult.Rejected -> {
                        rejectedDraft = input.text.toString()
                        errorName = result.error.name
                    }
                }
            },
            onNext = {},
            onGoBack = ::requestExit,
            saveStatus = saveStatus,
        )
    }

    if (showExitDialog) {
        AlertDialog(
            onDismissRequest = { showExitDialog = false },
            title = { Text(stringResource(R.string.leave_unsaved_title)) },
            text = { Text(stringResource(R.string.leave_unsaved_description)) },
            confirmButton = {
                TextButton(onClick = { showExitDialog = false; leave() }) { Text(stringResource(R.string.leave_game)) }
            },
            dismissButton = {
                TextButton(onClick = { showExitDialog = false }) { Text(stringResource(R.string.keep_playing)) }
            },
        )
    }
}

@Composable
private fun DailyResult(
    challenge: DailyChallenge,
    won: Boolean,
    attempts: Int,
    board: GameState?,
    saveStatus: SaveStatus,
    onRetrySave: () -> Unit,
    nextWordInMillis: (LocalDate) -> Long?,
    onGoBack: () -> Unit,
) {
    val context = LocalContext.current
    val exercise = challenge.exercise
    var showAttempts by rememberSaveable { mutableStateOf(false) }
    ScreenColumn {
        Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
            IconButton(onClick = onGoBack, enabled = saveStatus != SaveStatus.SAVING) {
                Icon(painterResource(R.drawable.ic_arrow_back), stringResource(R.string.back_home))
            }
            Box(Modifier.weight(1f)) { LexiBrand() }
        }
        Surface(
            shape = RoundedCornerShape(24.dp),
            color = MaterialTheme.colorScheme.primaryContainer,
            contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
        ) {
            Column(Modifier.fillMaxWidth().padding(22.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(stringResource(R.string.daily_challenge_title), style = MaterialTheme.typography.labelLarge)
                Text(
                    stringResource(if (won) R.string.game_won else R.string.game_lost),
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.semantics { heading(); liveRegion = LiveRegionMode.Polite },
                )
                Text(
                    if (won) pluralStringResource(R.plurals.result_attempts, attempts, attempts)
                    else stringResource(R.string.daily_challenge_lost),
                    style = MaterialTheme.typography.bodyLarge,
                )
                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                Text(
                    stringResource(R.string.game_solution, exercise.answer.uppercase(Locale.ROOT), exercise.translation),
                    style = MaterialTheme.typography.headlineMedium,
                    fontWeight = FontWeight.Bold,
                )
            }
        }
        if (saveStatus == SaveStatus.SAVING) {
            Text(stringResource(R.string.saving_result), style = MaterialTheme.typography.bodyMedium)
        }
        if (saveStatus == SaveStatus.ERROR) {
            Column {
                Text(stringResource(R.string.save_result_error), color = MaterialTheme.colorScheme.error)
                TextButton(onClick = onRetrySave) { Text(stringResource(R.string.retry_save)) }
            }
        }
        Surface(shape = RoundedCornerShape(20.dp), border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant)) {
            Column(Modifier.fillMaxWidth().padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    stringResource(R.string.result_example_title),
                    style = MaterialTheme.typography.titleLarge,
                    fontWeight = FontWeight.Bold,
                )
                Text(exercise.example, style = MaterialTheme.typography.bodyLarge)
                Text(
                    exercise.translatedExample,
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
        // Los intentos de una partida jugada en otro teléfono no se sincronizan.
        if (board != null) {
            TextButton(onClick = { showAttempts = !showAttempts }, modifier = Modifier.fillMaxWidth()) {
                Text(stringResource(if (showAttempts) R.string.hide_attempts else R.string.show_attempts))
            }
            if (showAttempts) GuessBoard(board)
        }
        NextWordCountdown(challenge.date, nextWordInMillis)
        Button(
            onClick = { share(context, DailyChallenges.shareText(challenge, won, attempts)) },
            modifier = Modifier.fillMaxWidth().heightIn(min = 56.dp),
            shape = RoundedCornerShape(14.dp),
        ) {
            Text(stringResource(R.string.daily_challenge_share), fontWeight = FontWeight.Bold)
        }
        OutlinedButton(
            onClick = onGoBack,
            enabled = saveStatus != SaveStatus.SAVING,
            modifier = Modifier.fillMaxWidth().heightIn(min = 52.dp),
            shape = RoundedCornerShape(14.dp),
        ) {
            Text(stringResource(R.string.back_home))
        }
    }
}

/** Tiempo hasta la medianoche de la Ciudad de México. Se oculta si no hay hora del servidor. */
@Composable
internal fun NextWordCountdown(date: LocalDate, nextWordInMillis: (LocalDate) -> Long?, modifier: Modifier = Modifier) {
    val remaining by produceState(nextWordInMillis(date), date) {
        while (true) {
            value = nextWordInMillis(date)
            delay(20_000)
        }
    }
    remaining?.let { millis ->
        // Redondeo hacia arriba: nunca se anuncian cero minutos antes de tiempo.
        val minutes = ((millis + 59_999) / 60_000).toInt()
        Text(
            stringResource(R.string.daily_challenge_next, minutes / 60, minutes % 60),
            style = MaterialTheme.typography.bodyMedium,
            modifier = modifier,
        )
    }
}

private fun share(context: Context, text: String) {
    val intent = Intent(Intent.ACTION_SEND).setType("text/plain").putExtra(Intent.EXTRA_TEXT, text)
    context.startActivity(Intent.createChooser(intent, null))
}
