package io.github.nyasanchez.lexi.ui

import android.app.Activity
import android.app.Application
import android.net.ConnectivityManager
import android.net.Network
import androidx.credentials.exceptions.GetCredentialCancellationException
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import io.github.nyasanchez.lexi.data.account.AccountUser
import io.github.nyasanchez.lexi.data.account.ProgressSync
import io.github.nyasanchez.lexi.data.account.SyncStatus
import io.github.nyasanchez.lexi.data.progress.GameRecord
import io.github.nyasanchez.lexi.data.progress.ProgressSnapshot
import io.github.nyasanchez.lexi.data.progress.SavedGame
import io.github.nyasanchez.lexi.data.vocabulary.LocalVocabularyRepository
import io.github.nyasanchez.lexi.data.vocabulary.VocabularyLanguage
import io.github.nyasanchez.lexi.domain.daily.DailyChallenge
import io.github.nyasanchez.lexi.domain.daily.DailyChallenges
import io.github.nyasanchez.lexi.domain.hints.HintRules
import io.github.nyasanchez.lexi.domain.level.LevelRules
import io.github.nyasanchez.lexi.domain.level.LevelStatus
import io.github.nyasanchez.lexi.domain.practice.PracticeHistory
import io.github.nyasanchez.lexi.domain.review.ReviewItem
import io.github.nyasanchez.lexi.domain.review.ReviewRules
import io.github.nyasanchez.lexi.domain.streak.StreakRules
import io.github.nyasanchez.lexi.domain.streak.StreakState
import io.github.nyasanchez.lexi.domain.time.StreakCalendar
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.launch
import java.time.LocalDate
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.ExperimentalCoroutinesApi

sealed interface ProgressUiState {
    data object Loading : ProgressUiState
    data class Ready(val data: ProgressSnapshot) : ProgressUiState
    data object Error : ProgressUiState
}

enum class SaveStatus { IDLE, SAVING, SAVED, ERROR }
/**
 * Cuenta que se muestra en Progreso. `available` es false si la compilación no incluye Firebase.
 * `signedOut` indica que se cerró la sesión y sigue visible el progreso de la última cuenta.
 */
data class AccountUiState(
    val available: Boolean = false,
    val user: AccountUser? = null,
    val signedOut: Boolean = false,
    val sync: SyncStatus = SyncStatus.IDLE,
    val working: Boolean = false,
    val failed: Boolean = false,
)

/** Resultado guardado del reto de un día; `game` es null si esa cuenta todavía no lo termina. */
data class DailyPlay(val owner: String, val game: SavedGame?)

sealed interface DailyUiState {
    data object Loading : DailyUiState

    /** Sin la hora del servidor no se sabe qué palabra toca. */
    data object NeedsConnection : DailyUiState

    /** El reto todavía no empieza. */
    data object Unavailable : DailyUiState
    data class Ready(val challenge: DailyChallenge, val owner: String, val result: SavedGame?) : DailyUiState
}

data class SaveUiState(val sessionId: String = "", val status: SaveStatus = SaveStatus.IDLE)

/** Compartido por la actividad: una rotación no cancela el guardado. Room evita duplicados. */
@OptIn(ExperimentalCoroutinesApi::class)
class ProgressViewModel(application: Application) : AndroidViewModel(application) {
    private val sync = ProgressSync.get(application)
    private val repository = sync.repository

    /** La cuenta con sesión iniciada; sin sesión, la última que se usó en este teléfono. */
    private val owner = sync.owner

    /** Cambia al volver a la app o al recibir la hora del servidor, para recalcular qué día es hoy. */
    private val today = MutableStateFlow(currentDay())
    private val mutableProgress = MutableStateFlow<ProgressUiState>(ProgressUiState.Loading)
    val progress = mutableProgress.asStateFlow()
    private val mutableSave = MutableStateFlow(SaveUiState())
    val save = mutableSave.asStateFlow()
    private var observation: Job? = null

    init { reload() }

    private val catalog = LocalVocabularyRepository().allLevels()

    /**
     * Estado de Básico, Intermedio y Avanzado para cada modo (idioma de respuesta), calculado con las
     * partidas ya guardadas. Cada modo lleva su propio avance y su propio desbloqueo.
     * Vale null mientras se lee la base de datos, para no mostrar niveles bloqueados por error.
     */
    val levels: StateFlow<Map<VocabularyLanguage, List<LevelStatus>>?> = owner.flatMapLatest { repository.observeWonEntries(it) }
        .map { won ->
            VocabularyLanguage.entries.associateWith { language ->
                val wonIds = won.filter { it.answerLanguage == language.name }.map { it.entryId }.toSet()
                LevelRules.statuses(catalog, wonIds)
            }
        }
        .stateIn(viewModelScope, SharingStarted.Lazily, null)

    /**
     * Palabras perdidas que todavía no se han acertado en ese modo, para Repaso. Al acertar una (en Repaso o en la
     * práctica normal) se guarda como partida ganada: sale de esta lista y suma en `levels` sin más cambios.
     * Vale null mientras se lee la base de datos.
     */
    val review: StateFlow<List<ReviewItem>?> = owner.flatMapLatest { repository.observeReviewEntries(it) }
        .map { ReviewRules.items(catalog, it) }
        .stateIn(viewModelScope, SharingStarted.Lazily, null)

    /** Palabras ya jugadas por la cuenta actual, para continuar la práctica. Vale null mientras se lee la base de datos. */
    val history: StateFlow<PracticeHistory?> = owner
        .flatMapLatest { id -> repository.observePlayedEntries(id).map { PracticeHistory.from(id, it) } }
        .stateIn(viewModelScope, SharingStarted.Lazily, null)

    /** Solo usa días heredados o confirmados por el servidor; nunca la fecha del teléfono al jugar. */
    val streak: StateFlow<StreakState> = combine(
        owner.flatMapLatest { repository.observeWinningDays(it) },
        owner.flatMapLatest { repository.observePendingDays(it) },
        today,
    ) { days, pending, day -> StreakRules.calculate(days.map { LocalDate.parse(it) }, day, pending > 0) }
        .stateIn(viewModelScope, SharingStarted.Lazily, StreakState(0, false))

    /** Pistas de la cuenta actual según su historial; no descuenta las palabras sin terminar. Null mientras se lee. */
    val hints: StateFlow<Int?> = owner.flatMapLatest { repository.observeHintGames(it) }
        .map { HintRules.balance(catalog, it) }
        .flowOn(Dispatchers.Default)
        .stateIn(viewModelScope, SharingStarted.Lazily, null)

    /** Hay una consulta de la hora en curso. */
    private val checkingTime = MutableStateFlow(true)

    /** Día en la Ciudad de México según el servidor; null si aún no hay hora verificada. Nota el cambio de medianoche. */
    private val verifiedDay: Flow<LocalDate?> = flow {
        while (true) {
            val day = sync.clock.nowMillis()?.let(StreakCalendar::dayOf)
            emit(day)
            delay(if (day == null) 1_000 else 15_000)
        }
    }.distinctUntilChanged()

    /** Reto de hoy. A diferencia de la racha, nunca usa la fecha del teléfono. */
    val daily: StateFlow<DailyUiState> = verifiedDay.flatMapLatest { day ->
        val challenge = day?.let { DailyChallenges.forDate(it) }
        when {
            day == null -> checkingTime.map { if (it) DailyUiState.Loading else DailyUiState.NeedsConnection }
            challenge == null -> flowOf(DailyUiState.Unavailable)
            else -> dailyPlay(day).map { DailyUiState.Ready(challenge, it.owner, it.game) }
        }
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), DailyUiState.Loading)

    fun dailyPlay(date: LocalDate): Flow<DailyPlay> = owner.flatMapLatest { id ->
        repository.observeDailyGame(id, date).map { DailyPlay(id, it) }
    }

    /** Milisegundos hasta el reto siguiente al de esa fecha; null sin hora verificada o si ya está disponible. */
    fun nextWordInMillis(date: LocalDate): Long? {
        val now = sync.clock.nowMillis() ?: return null
        val next = date.plusDays(1).atStartOfDay(StreakCalendar.zone).toInstant().toEpochMilli()
        return (next - now).takeIf { it > 0 }
    }

    private val accountAction = MutableStateFlow(AccountUiState(available = sync.account.available))
    val account: StateFlow<AccountUiState> = combine(
        accountAction, sync.account.user, sync.status, sync.lastOwner,
    ) { action, user, status, last ->
        action.copy(user = user, sync = status, signedOut = user == null && last != GameRecord.GUEST)
    }.stateIn(viewModelScope, SharingStarted.Lazily, accountAction.value)

    private val connectivity = application.getSystemService(ConnectivityManager::class.java)
    private val networkCallback = object : ConnectivityManager.NetworkCallback() {
        override fun onAvailable(network: Network) = refresh()
    }

    init { connectivity.registerDefaultNetworkCallback(networkCallback) }

    override fun onCleared() {
        connectivity.unregisterNetworkCallback(networkCallback)
    }

    /** Sin conexión todavía no hay hora del servidor: la del teléfono solo sirve para mostrar la racha. */
    private fun currentDay(): LocalDate = StreakCalendar.dayOf(sync.clock.nowMillis() ?: System.currentTimeMillis())

    /** Al abrir la app, recuperar Internet o terminar una partida: confirma días y sincroniza. */
    fun refresh() {
        today.value = currentDay()
        checkingTime.value = true
        viewModelScope.launch {
            try {
                sync.refresh()
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (_: Exception) {
                // El progreso ya está guardado en el teléfono; se reintenta en la siguiente ocasión.
            }
            checkingTime.value = false
            today.value = currentDay()
        }
    }

    fun signIn(activity: Activity) = runAccountAction {
        sync.account.signIn(activity)
        refresh()
    }

    fun signOut() = runAccountAction { sync.signOut() }

    fun deleteAccount(activity: Activity) = runAccountAction { sync.deleteAccount(activity) }

    private fun runAccountAction(action: suspend () -> Unit) {
        if (accountAction.value.working) return
        accountAction.value = accountAction.value.copy(working = true, failed = false)
        viewModelScope.launch {
            val failed = try {
                action()
                false
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (_: GetCredentialCancellationException) {
                false // la persona cerró la ventana de Google
            } catch (_: Exception) {
                true
            }
            accountAction.value = accountAction.value.copy(working = false, failed = failed)
        }
    }

    fun reload() {
        observation?.cancel()
        mutableProgress.value = ProgressUiState.Loading
        observation = viewModelScope.launch {
            try {
                owner.flatMapLatest { repository.observe(it) }.collect { mutableProgress.value = ProgressUiState.Ready(it) }
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (_: Exception) {
                mutableProgress.value = ProgressUiState.Error
            }
        }
    }

    fun save(game: SavedGame) = save(game, hintsSpent = 0)

    fun save(game: SavedGame, hintsSpent: Int) {
        val previous = mutableSave.value
        if (previous.sessionId == game.sessionId && previous.status in listOf(SaveStatus.SAVING, SaveStatus.SAVED)) return
        mutableSave.value = SaveUiState(game.sessionId, SaveStatus.SAVING)
        viewModelScope.launch {
            try {
                repository.save(game, sync.currentOwner(), hintsSpent)
                mutableSave.value = SaveUiState(game.sessionId, SaveStatus.SAVED)
                refresh()
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (_: Exception) {
                mutableSave.value = SaveUiState(game.sessionId, SaveStatus.ERROR)
            }
        }
    }
}
