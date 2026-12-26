package io.github.nyasanchez.lexi.domain.streak

import java.time.LocalDate
import org.junit.Assert.assertEquals
import org.junit.Test

class StreakRulesTest {
    private val today = LocalDate.of(2027, 1, 2)
    private fun daysAgo(vararg days: Long) = days.map { today.minusDays(it) }

    @Test
    fun consecutiveDaysEndingTodayAreCountedAcrossTheYear() {
        assertEquals(StreakState(3, true), StreakRules.calculate(daysAgo(0, 1, 2), today))
    }

    @Test
    fun theStreakStaysAliveUntilTheEndOfTheNextDay() {
        assertEquals(StreakState(2, false), StreakRules.calculate(daysAgo(1, 2), today))
        assertEquals(StreakState(0, false), StreakRules.calculate(daysAgo(2, 3), today))
    }

    @Test
    fun gapsRepeatedAndFutureDaysDoNotInflateTheStreak() {
        assertEquals(StreakState(2, true), StreakRules.calculate(daysAgo(0, 0, 1, 3, 4), today))
        assertEquals(StreakState(1, true), StreakRules.calculate(daysAgo(0) + today.plusDays(1), today))
        assertEquals(StreakState(0, false), StreakRules.calculate(emptyList(), today))
    }

    @Test
    fun aPendingDayIsReportedWithoutBeingCounted() {
        assertEquals(StreakState(1, false, pending = true), StreakRules.calculate(daysAgo(1), today, pending = true))
    }
}
