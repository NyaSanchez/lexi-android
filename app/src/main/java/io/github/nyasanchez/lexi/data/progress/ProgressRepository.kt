package io.github.nyasanchez.lexi.data.progress

import io.github.nyasanchez.lexi.data.time.ServerClock
import io.github.nyasanchez.lexi.domain.daily.DailyChallenges
import io.github.nyasanchez.lexi.domain.time.DeviceMoment
import io.github.nyasanchez.lexi.domain.time.StreakCalendar
import io.github.nyasanchez.lexi.domain.time.TimeAnchor
import java.time.LocalDate
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ProgressRepository(private val dao: ProgressDao, private val clock: ServerClock) {
    // Cada invalidación obtiene totales y últimas partidas dentro de una misma transacción.
    fun observe(owner: String): Flow<ProgressSnapshot> = dao.observeCount(owner).map { dao.snapshot(owner) }
    fun observeWinningDays(owner: String): Flow<List<String>> = dao.observeWinningDays(owner)
    fun observePendingDays(owner: String): Flow<Int> = dao.observePendingDays(owner)
    fun observeWonEntries(owner: String): Flow<List<WonEntry>> = dao.observeWonEntries(owner)
    fun observePlayedEntries(owner: String): Flow<List<PlayedEntry>> = dao.observePlayedEntries(owner)
    fun observeReviewEntries(owner: String): Flow<List<ReviewEntry>> = dao.observeReviewEntries(owner)
    fun observeHintGames(owner: String): Flow<List<HintGame>> = dao.observeHintGames(owner)
    fun observeDailyGame(owner: String, date: LocalDate): Flow<SavedGame?> =
        dao.observeDailyGame(owner, DailyChallenges.sessionPrefix(date))

    /** Guarda la partida siempre, con o sin Internet. El día de la racha nunca sale de la fecha del teléfono. */
    suspend fun save(game: SavedGame, owner: String, hintsSpent: Int = 0) =
        dao.saveOnce(game, recordFor(game, owner).copy(hintsSpent = hintsSpent))

    private fun recordFor(game: SavedGame, owner: String): GameRecord {
        if (!game.won) return GameRecord(game.sessionId, owner)
        val moment = clock.moment()
        val serverTime = clock.anchor()?.timeAt(moment)
        return GameRecord(
            sessionId = game.sessionId,
            ownerId = owner,
            streakDay = serverTime?.let { StreakCalendar.dayOf(it).toString() },
            dayStatus = (if (serverTime != null) DayStatus.VERIFIED else DayStatus.PENDING).name,
            elapsedMillis = moment.elapsedMillis,
            bootCount = moment.bootCount,
        )
    }

    /** Con la hora recién recibida, calcula el día real de los aciertos que se jugaron sin conexión. */
    suspend fun confirmPendingDays(anchor: TimeAnchor) {
        dao.pendingRecords().forEach { record ->
            val time = if (record.elapsedMillis != null && record.bootCount != null) {
                anchor.timeAt(DeviceMoment(record.elapsedMillis, record.bootCount))
            } else null
            if (time != null) {
                dao.setDay(record.sessionId, StreakCalendar.dayOf(time).toString(), DayStatus.VERIFIED.name)
            } else {
                // El teléfono se reinició antes de conectarse: la partida cuenta, pero ya no se sabe qué día fue.
                dao.setDay(record.sessionId, null, DayStatus.NONE.name)
            }
        }
    }
}
