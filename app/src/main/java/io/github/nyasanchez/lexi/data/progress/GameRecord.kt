package io.github.nyasanchez.lexi.data.progress

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

/** Cómo se determinó el día que una partida aporta a la racha. */
enum class DayStatus {
    /** Partida anterior a la verificación: se respeta la fecha que ya tenía. */
    LEGACY,

    /** Día confirmado con la hora del servidor. */
    VERIFIED,

    /** Acierto sin conexión: se confirmará al recuperar Internet. */
    PENDING,

    /** Sin día para la racha: derrota, o acierto que ya no se puede fechar. La partida sí cuenta. */
    NONE,
}

/**
 * Datos de una partida que no forman parte del resultado: de quién es, qué día aporta a la racha
 * y si ya está en la nube. Va en su propia tabla para no alterar `completed_games`.
 */
@Entity(tableName = "game_records", indices = [Index(value = ["ownerId"])])
data class GameRecord(
    @PrimaryKey val sessionId: String,
    val ownerId: String = GUEST,
    val streakDay: String? = null,
    val dayStatus: String = DayStatus.NONE.name,
    val elapsedMillis: Long? = null,
    val bootCount: Int? = null,
    val uploaded: Boolean = false,
    /** Pistas gastadas en la partida (HintType.cost). */
    @ColumnInfo(defaultValue = "0") val hintsSpent: Int = 0,
) {
    companion object {
        /** Progreso de quien juega sin iniciar sesión. */
        const val GUEST = ""
    }
}
