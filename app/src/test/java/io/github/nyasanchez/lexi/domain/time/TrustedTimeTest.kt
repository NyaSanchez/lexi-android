package io.github.nyasanchez.lexi.domain.time

import java.time.Instant
import java.time.LocalDate
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class TrustedTimeTest {
    private val noon = Instant.parse("2026-12-24T18:00:00Z").toEpochMilli()
    private val hour = 3_600_000L
    private val anchor = TimeAnchor(noon, DeviceMoment(elapsedMillis = 100 * hour, bootCount = 7))

    @Test
    fun aGamePlayedOfflineBeforeConnectingRecoversItsRealTime() {
        val played = anchor.timeAt(DeviceMoment(70 * hour, 7))
        assertEquals(noon - 30 * hour, played)
        assertEquals(LocalDate.of(2026, 12, 23), StreakCalendar.dayOf(requireNotNull(played)))
    }

    @Test
    fun timeKeepsAdvancingWithoutConnectionAfterTheReference() {
        assertEquals(noon + 5 * hour, anchor.timeAt(DeviceMoment(105 * hour, 7)))
    }

    @Test
    fun aRestartMakesTheMomentsImpossibleToCompare() {
        assertNull(anchor.timeAt(DeviceMoment(70 * hour, 6)))
        assertNull(anchor.timeAt(DeviceMoment(1 * hour, 8)))
    }

    @Test
    fun theDayChangesAtMidnightInMexicoCityForEveryone() {
        val midnight = Instant.parse("2026-12-25T06:00:00Z").toEpochMilli()
        assertEquals(LocalDate.of(2026, 12, 24), StreakCalendar.dayOf(midnight - 1))
        assertEquals(LocalDate.of(2026, 12, 25), StreakCalendar.dayOf(midnight))
    }
}
