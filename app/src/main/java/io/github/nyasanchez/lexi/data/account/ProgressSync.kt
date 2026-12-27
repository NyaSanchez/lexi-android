package io.github.nyasanchez.lexi.data.account

import android.app.Activity
import android.content.Context
import io.github.nyasanchez.lexi.data.progress.GameRecord
import io.github.nyasanchez.lexi.data.progress.PracticeSessionStore
import io.github.nyasanchez.lexi.data.progress.ProgressDao
import io.github.nyasanchez.lexi.data.progress.ProgressDatabase
import io.github.nyasanchez.lexi.data.progress.ProgressRepository
import io.github.nyasanchez.lexi.data.time.ServerClock
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import kotlinx.coroutines.withTimeoutOrNull

enum class SyncStatus { IDLE, SYNCING, SYNCED, WAITING }

/** Coordina la hora del servidor, la cuenta y la nube. Una sola instancia por proceso. */
class ProgressSync private constructor(context: Context) {
    private val dao: ProgressDao = ProgressDatabase.get(context).progressDao()
    val clock = ServerClock(context)
    val account = AccountRepository(context)
    val repository = ProgressRepository(dao, clock)
    private val cloud = CloudProgress(context, dao)
    private val sessions = PracticeSessionStore(context)
    private val mutex = Mutex()
    private val mutableStatus = MutableStateFlow(SyncStatus.IDLE)
    val status = mutableStatus.asStateFlow()

    private val prefs = context.applicationContext.getSharedPreferences("lexi-account", Context.MODE_PRIVATE)
    private val mutableLastOwner = MutableStateFlow(prefs.getString(LAST_OWNER, null) ?: GameRecord.GUEST)

    /** Última cuenta usada en este teléfono, o GameRecord.GUEST si nunca se inició sesión. */
    val lastOwner = mutableLastOwner.asStateFlow()

    /**
     * Dueño del progreso que se muestra y de las partidas nuevas. Al cerrar sesión sigue siendo la última cuenta:
     * el avance no desaparece, y lo que se juegue después se sube cuando esa misma cuenta vuelva a entrar.
     */
    val owner: Flow<String> = combine(account.user, lastOwner) { user, last -> user?.id ?: last }.distinctUntilChanged()

    fun currentOwner(): String = account.user.value?.id ?: lastOwner.value

    private fun rememberOwner(id: String) {
        if (id == lastOwner.value) return
        prefs.edit().putString(LAST_OWNER, id).apply()
        mutableLastOwner.value = id
    }

    /** Recuerda la cuenta antes de cerrarla para que su progreso no se oculte ni un instante. */
    suspend fun signOut() {
        account.user.value?.let { rememberOwner(it.id) }
        account.signOut()
    }

    /** Confirma los días pendientes y sincroniza la cuenta. Sin Internet no pierde nada: se repite después. */
    suspend fun refresh() = mutex.withLock {
        // No requiere Internet: lo jugado antes de tener cuenta aparece en ella en cuanto se inicia sesión.
        account.user.value?.id?.let { claimGuestProgress(it) }
        val anchor = clock.refresh()
        if (anchor != null) repository.confirmPendingDays(anchor)
        val owner = account.user.value?.id
        if (owner == null) {
            mutableStatus.value = SyncStatus.IDLE
        } else if (anchor == null) {
            mutableStatus.value = SyncStatus.WAITING
        } else {
            syncAccount(owner)
        }
    }

    private suspend fun claimGuestProgress(owner: String) {
        dao.assignGuestGames(owner)
        sessions.move(from = GameRecord.GUEST, to = owner)
        rememberOwner(owner)
    }

    private suspend fun syncAccount(owner: String) {
        mutableStatus.value = SyncStatus.SYNCING
        val finished = try {
            withTimeoutOrNull(TIMEOUT_MILLIS) { cloud.sync(owner); true } ?: false
        } catch (cancelled: CancellationException) {
            mutableStatus.value = SyncStatus.WAITING
            throw cancelled
        } catch (_: Exception) {
            false
        }
        mutableStatus.value = if (finished) SyncStatus.SYNCED else SyncStatus.WAITING
    }

    /** Borra primero la copia en la nube y después la cuenta. El teléfono conserva el progreso. */
    suspend fun deleteAccount(activity: Activity) {
        account.confirmIdentity(activity)
        mutex.withLock {
            val owner = checkNotNull(account.user.value).id
            // Si el borrado se interrumpe, la cuenta sigue activa y sus partidas se vuelven a subir.
            dao.markNotUploaded(owner)
            val deleted = withTimeoutOrNull(TIMEOUT_MILLIS) {
                cloud.deleteAll(owner)
                account.deleteUser()
                true
            }
            check(deleted == true) { "No se pudo borrar la cuenta a tiempo." }
            dao.releaseGames(owner)
            sessions.move(from = owner, to = GameRecord.GUEST)
            rememberOwner(GameRecord.GUEST)
            mutableStatus.value = SyncStatus.IDLE
        }
    }

    companion object {
        private const val TIMEOUT_MILLIS = 60_000L
        private const val LAST_OWNER = "lastOwner"
        @Volatile private var instance: ProgressSync? = null

        fun get(context: Context): ProgressSync = instance ?: synchronized(this) {
            instance ?: ProgressSync(context.applicationContext).also { instance = it }
        }
    }
}
