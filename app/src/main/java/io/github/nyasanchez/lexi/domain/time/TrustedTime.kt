package io.github.nyasanchez.lexi.domain.time

import java.time.Instant
import java.time.LocalDate
import java.time.ZoneId

/**
 * Instante medido con el cronómetro interno del teléfono, que avanza desde el encendido y no cambia
 * aunque la persona modifique la fecha u hora. `bootCount` distingue un encendido de otro.
 */
data class DeviceMoment(val elapsedMillis: Long, val bootCount: Int)

/** Hora del servidor asociada al cronómetro del teléfono en el momento de recibirla. */
data class TimeAnchor(val serverMillis: Long, val moment: DeviceMoment) {
    /**
     * Hora real de otro instante del mismo encendido, anterior o posterior a esta referencia.
     * Tras un reinicio el cronómetro vuelve a cero, así que ya no se puede comparar y devuelve null.
     */
    fun timeAt(other: DeviceMoment): Long? =
        if (other.bootCount != moment.bootCount) null
        else serverMillis + (other.elapsedMillis - moment.elapsedMillis)
}

/** Las rachas de todas las personas cambian de día a medianoche de la Ciudad de México. */
object StreakCalendar {
    val zone: ZoneId = ZoneId.of("America/Mexico_City")

    fun dayOf(epochMillis: Long): LocalDate = Instant.ofEpochMilli(epochMillis).atZone(zone).toLocalDate()
}
