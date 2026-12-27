package io.github.nyasanchez.lexi.domain.streak

import java.time.LocalDate

/** `pending` indica que hay un acierto cuyo día falta confirmar con la hora del servidor. */
data class StreakState(val count: Int, val completedToday: Boolean, val pending: Boolean = false)

/** Reglas de la racha. No toca la base de datos ni la interfaz. */
object StreakRules {
    /** Días consecutivos con acierto que terminan hoy o ayer. Ignora repetidos y días futuros. */
    fun calculate(days: Collection<LocalDate>, today: LocalDate, pending: Boolean = false): StreakState {
        val valid = days.filter { !it.isAfter(today) }.toSet()
        val completedToday = today in valid
        var expected = if (completedToday) today else today.minusDays(1)
        var count = 0
        while (expected in valid) {
            count++
            expected = expected.minusDays(1)
        }
        return StreakState(count, completedToday, pending)
    }
}
