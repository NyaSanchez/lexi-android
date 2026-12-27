package io.github.nyasanchez.lexi.ui

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.pluralStringResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import io.github.nyasanchez.lexi.R  
import io.github.nyasanchez.lexi.data.vocabulary.LocalVocabularyRepository
import io.github.nyasanchez.lexi.data.vocabulary.VocabularyLevel
import io.github.nyasanchez.lexi.domain.daily.DailyChallenges
import io.github.nyasanchez.lexi.domain.hints.HintRules
import io.github.nyasanchez.lexi.domain.level.LevelRules
import io.github.nyasanchez.lexi.domain.level.LevelStatus
import io.github.nyasanchez.lexi.ui.theme.LexiTheme
import java.time.LocalDate
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.material3.IconButton
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.TextButton
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll

@Composable
fun HomeScreen(
    selectedMode: PracticeMode,
    selectedLevel: VocabularyLevel,
    levels: List<LevelStatus>,
    streak: Int,
    completedToday: Boolean,
    onModeSelected: (PracticeMode) -> Unit,
    onLevelSelected: (VocabularyLevel) -> Unit,
    onStart: () -> Unit,
    streakPending: Boolean = false,
    daily: DailyUiState = DailyUiState.Loading,
    dailyInProgress: Boolean = false,
    hints: Int? = null,
    nextWordInMillis: (LocalDate) -> Long? = { null },
    onOpenDaily: (LocalDate) -> Unit = {},
    onRetryDaily: () -> Unit = {},
) {
    // 1. Variable local para saber si el usuario ya cerró el tutorial hoy
    var hasDismissedTutorial by rememberSaveable { mutableStateOf(false) }
    // Agrega esto al inicio de tu función HomeScreen, junto a tus otras variables de estado
    var showUpdateNotice by rememberSaveable { mutableStateOf(false) }
    var showHintsInfo by rememberSaveable { mutableStateOf(false) }

    // 2. Lógica para mostrarlo: racha en 0 y no haberlo cerrado
    // También se puede volver a abrir con «Ver tutorial»
    var reopenTutorial by rememberSaveable { mutableStateOf(false) }
    val shouldShowTutorial = reopenTutorial || (streak == 0 && !hasDismissedTutorial)

    // 3. Box principal para poder encimar el tutorial
    Box(modifier = Modifier.fillMaxSize()) {
        ScreenColumn {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                LexiBrand()

                Row(verticalAlignment = Alignment.CenterVertically) {
                    if (hints != null) HintCount(hints, onClick = { showHintsInfo = true })

                    // Botón para mostrar el aviso de actualización
                    IconButton(onClick = { showUpdateNotice = true }) {
                        Icon(
                            painter = painterResource(id = R.drawable.ic_warning_update),
                            contentDescription = "Aviso de actualización",
                            tint = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
                Text(
                text = stringResource(R.string.home_title),
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.semantics { heading() },
            )
            if (showUpdateNotice) {
                UpdateNoticeDialog(onDismiss = { showUpdateNotice = false })
            }
            if (showHintsInfo && hints != null) {
                HintsInfoDialog(count = hints, onDismiss = { showHintsInfo = false })
            }
            DailyGoalCard(streak = streak, completedToday = completedToday, pending = streakPending)
            DailyChallengeCard(
                state = daily,
                inProgress = dailyInProgress,
                nextWordInMillis = nextWordInMillis,
                onOpen = { (daily as? DailyUiState.Ready)?.let { onOpenDaily(it.challenge.date) } },
                onRetry = onRetryDaily,
            )
            ComboBox(
                label = stringResource(R.string.practice_mode_title),
                options = PracticeMode.entries.map { ComboOption(stringResource(it.title), stringResource(it.subtitle)) },
                selectedIndex = selectedMode.ordinal,
                onSelected = { onModeSelected(PracticeMode.entries[it]) },
                tag = "mode_combo",
            )
            if (levels.isNotEmpty()) {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    ComboBox(
                        label = stringResource(R.string.level_title),
                        options = levels.mapIndexed { index, status -> levelOption(status, levels.getOrNull(index - 1)) },
                        selectedIndex = levels.indexOfFirst { it.level == selectedLevel },
                        onSelected = { onLevelSelected(levels[it].level) },
                        tag = "level_combo",
                    )
                    levels.firstOrNull { it.level == selectedLevel }?.let { LevelProgress(it) }
                }
            }
            Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Button(
                    onClick = onStart,
                    modifier = Modifier.fillMaxWidth().heightIn(min = 56.dp),
                    shape = RoundedCornerShape(14.dp),
                ) {
                    Text(stringResource(R.string.start_practice), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                    Spacer(Modifier.size(12.dp))
                    Icon(painterResource(R.drawable.ic_arrow_forward), contentDescription = null)
                }
                TextButton(onClick = { reopenTutorial = true }, modifier = Modifier.fillMaxWidth()) {
                    Text(stringResource(R.string.view_tutorial))
                }
            }
        }

        // --- LA CAPA DEL TUTORIAL SUPERPUESTA ---
        if (shouldShowTutorial) {
            TutorialCarousel(
                onDismiss = {
                    hasDismissedTutorial = true
                    reopenTutorial = false
                }
            )
        }
    }
}

@Composable
private fun DailyGoalCard(streak : Int, completedToday: Boolean, pending: Boolean) {
    Surface(
        shape = RoundedCornerShape(20.dp),
        color = MaterialTheme.colorScheme.primaryContainer,
        contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
        modifier = Modifier.fillMaxWidth(),
    ) {
        Row(
            modifier = Modifier.padding(20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Icon(painterResource(R.drawable.ic_flame), contentDescription = null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(44.dp))
            Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                Text(stringResource(R.string.daily_practice_title), style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                val streakText = when {
                    pending && !completedToday -> stringResource(R.string.streak_pending_title)
                    completedToday && streak > 0 -> stringResource(R.string.daily_streak, streak)
                    !completedToday && streak > 0 -> "¡Racha en riesgo! " + stringResource(R.string.daily_goal)
                    else -> stringResource(R.string.daily_goal)
                }
                Text(streakText, style = MaterialTheme.typography.bodyMedium)
                if (pending) Text(stringResource(R.string.streak_pending), style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}

/** Un nivel bloqueado indica cuánto falta del nivel anterior para abrirlo, por ejemplo «42 de 70 para desbloquear». */
@Composable
private fun levelOption(status: LevelStatus, previous: LevelStatus?): ComboOption {
    val title = "${stringResource(status.level.labelRes)} · ${stringResource(status.level.cefrRangeRes)}"
    return if (!status.unlocked && previous != null) {
        ComboOption(
            title = title,
            detail = stringResource(R.string.level_locked_progress, previous.won, previous.required),
            enabled = false,
            state = stringResource(R.string.level_locked_hint, stringResource(previous.level.labelRes), LevelRules.UNLOCK_PERCENT),
        )
    } else {
        ComboOption(title, stringResource(R.string.level_won_progress, status.won, status.total), enabled = status.unlocked)
    }
}

/** Avance del nivel elegido. El número de palabras acertadas ya aparece en la lista desplegable. */
@Composable
private fun LevelProgress(status: LevelStatus) {
    // stringResource es composable y no puede llamarse dentro del lambda de joinToString.
    val sublevelLabels = status.sublevels.map {
        stringResource(R.string.level_sublevel_progress, it.cefr.name, it.won, it.total)
    }
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        LevelProgressBar(status.won, status.total)
        Text(
            sublevelLabels.joinToString("   "),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
        )
        if (status.completed || status.goalReached) {
            Text(
                stringResource(if (status.completed) R.string.level_completed else R.string.level_goal_reached),
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary,
            )
        }
    }
}

@Composable
private fun LevelProgressBar(value: Int, max: Int) {
    LinearProgressIndicator(
        progress = { if (max <= 0) 0f else (value.toFloat() / max).coerceIn(0f, 1f) },
        modifier = Modifier.fillMaxWidth(),
        trackColor = MaterialTheme.colorScheme.outlineVariant,
    )
}

@Preview(showBackground = true, widthDp = 360, name = "Inicio claro")
@Preview(showBackground = true, widthDp = 360, name = "Inicio oscuro", uiMode = Configuration.UI_MODE_NIGHT_YES)
@Preview(showBackground = true, widthDp = 320, fontScale = 1.5f, name = "Inicio texto grande")
@Composable
private fun HomePreview() {
    LexiTheme {
        HomeScreen(
            selectedMode = PracticeMode.ENGLISH,
            selectedLevel = VocabularyLevel.BASIC,
            levels = LevelRules.statuses(LocalVocabularyRepository().allLevels(), emptySet()),
            streak = 0,
            completedToday = false,
            onModeSelected = {},
            onLevelSelected = {},
            onStart = {},
            hints = 3,
            daily = DailyChallenges.forDate(DailyChallenges.START)
                ?.let { DailyUiState.Ready(it, owner = "", result = null) } ?: DailyUiState.Loading,
        )
    }
}

/** Explica para qué sirven las pistas y cómo ganar más. */
@Composable
private fun HintsInfoDialog(count: Int, onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        icon = {
            Icon(
                painterResource(R.drawable.ic_hint),
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(36.dp),
            )
        },
        title = { Text(pluralStringResource(R.plurals.hints_available, count, count), fontWeight = FontWeight.Bold) },
        text = {
            Column(
                modifier = Modifier.fillMaxWidth().verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                Text(stringResource(R.string.hints_use, HintRules.MAX_SAVED))
                Text(stringResource(R.string.hints_earn_title), fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                BulletPoint(stringResource(R.string.hints_earn_daily))
                BulletPoint(stringResource(R.string.hints_earn_streak))
                BulletPoint(stringResource(R.string.hints_earn_level))
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) { Text(stringResource(R.string.understood), fontWeight = FontWeight.Bold) }
        },
    )
}

@Composable
fun UpdateNoticeDialog(onDismiss: () -> Unit) {
    AlertDialog(
        onDismissRequest = onDismiss,
        icon = {
            Icon(
                painter = painterResource(id = R.drawable.ic_warning_update), // Asegúrate de usar el nombre en minúsculas
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(36.dp)
            )
        },
        title = {
            Text(text = "¡Nueva Actualización!", fontWeight = FontWeight.Bold)
        },
        text = {
            // Usamos una columna con scroll por si el texto es muy largo
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(text = "Novedades de esta versión:", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)

                // Lista de cambios
                BulletPoint("Reto diario: una palabra nueva cada día, igual para todos. Puedes retar a tus amigos.")
                BulletPoint("Pistas: mira un ejemplo o revela una letra cuando te atores. Gana más con el reto, tu racha y los niveles.")
                BulletPoint("Cuenta de Google: inicia sesión en Progreso para guardar tu avance y recuperarlo en otro teléfono.")
                BulletPoint("Rachas verificadas: el día se confirma por Internet, con la hora de la Ciudad de México.")
                BulletPoint("Palabras en distinto orden: cada modo tiene el suyo. Tu avance se conserva.")
                BulletPoint("Inicio más sencillo: elige el modo y el nivel desde listas, y abre el tutorial cuando quieras.")
            }
        },
        confirmButton = {
            TextButton(onClick = onDismiss) {
                Text(text = "¡Entendido!", fontWeight = FontWeight.Bold)
            }
        }
    )
}

// Función auxiliar para dibujar los puntitos de la lista de forma limpia
// Función auxiliar para dibujar los puntitos de la lista de forma limpia
@Composable
private fun BulletPoint(text: String) {
    Row(
        verticalAlignment = Alignment.Top, // <--- Aquí estaba el detalle
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(text = "•", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
        Text(text = text, style = MaterialTheme.typography.bodyMedium)
    }
}