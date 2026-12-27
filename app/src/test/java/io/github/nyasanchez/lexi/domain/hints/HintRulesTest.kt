package io.github.nyasanchez.lexi.domain.hints

import io.github.nyasanchez.lexi.data.progress.HintGame
import io.github.nyasanchez.lexi.data.vocabulary.LocalVocabularyRepository
import io.github.nyasanchez.lexi.data.vocabulary.VocabularyLanguage
import io.github.nyasanchez.lexi.data.vocabulary.VocabularyLevel
import io.github.nyasanchez.lexi.domain.daily.DailyChallenges
import io.github.nyasanchez.lexi.domain.game.WordGame
import io.github.nyasanchez.lexi.domain.practice.PlayedWords
import io.github.nyasanchez.lexi.domain.practice.PracticeOrder
import java.time.LocalDate
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class HintRulesTest {
    private val catalog = LocalVocabularyRepository().allLevels()
    private val start = LocalDate.of(2026, 12, 21)
    private fun balance(games: List<HintGame>) = HintRules.balance(catalog, games)

    private fun game(
        id: String, entry: String = "house", won: Boolean = true, day: LocalDate? = null,
        spent: Int = 0, language: VocabularyLanguage = VocabularyLanguage.ENGLISH,
    ) = HintGame(id, entry, language.name, won, day?.toString(), spent)

    private fun daily(day: LocalDate, won: Boolean, suffix: String = "x") =
        game(DailyChallenges.sessionPrefix(day) + suffix, entry = "daily-001", won = won)

    @Test
    fun everyoneStartsWithThreeAndPracticeAloneGivesNone() {
        assertEquals(3, balance(emptyList()))
        assertEquals(3, balance(listOf(game("a"), game("b", "apple", won = false))))
    }

    @Test
    fun theDailyChallengeGivesOneOrTwoOncePerDay() {
        assertEquals(4, balance(listOf(daily(start, won = false))))
        assertEquals(5, balance(listOf(daily(start, won = true))))
        assertEquals(5, balance(listOf(daily(start, won = true, "a"), daily(start, won = true, "b"))))
        assertEquals(7, balance(listOf(daily(start, won = true), daily(start.plusDays(1), won = true))))
    }

    @Test
    fun everySevenDaysInARowGiveThree() {
        fun days(count: Long) = (0 until count).map { game("g$it", day = start.plusDays(it)) }
        assertEquals(3, balance(days(6)))
        assertEquals(6, balance(days(7)))
        assertEquals(6, balance(days(7) + game("again", day = start.plusDays(6))))
        assertEquals(9, balance(days(14)))
        // Un día sin acierto reinicia la cuenta.
        assertEquals(3, balance(days(6) + game("late", day = start.plusDays(7))))
    }

    @Test
    fun unlockingALevelGivesFiveInEachMode() {
        val basic = catalog.filter { it.level == VocabularyLevel.BASIC }.map { it.id }
        val almost = basic.take(69).map { game("en-$it", it) }
        assertEquals(3, balance(almost))
        val unlocked = almost + game("en-70", basic[69])
        assertEquals(8, balance(unlocked))
        assertEquals(8, balance(unlocked + game("en-71", basic[70])))
        val spanish = basic.take(70).map { game("es-$it", it, language = VocabularyLanguage.SPANISH) }
        assertEquals(9, balance(unlocked + game("spend", spent = 4) + spanish))
    }

    @Test
    fun theLimitIsAppliedInOrderAndTheBalanceIsNeverNegative() {
        val tenDays = (0L until 10L).map { daily(start.plusDays(it), won = true) }
        assertEquals(10, balance(tenDays))
        // Lo que no cupo no se guarda para después.
        assertEquals(6, balance(tenDays + game("spend", spent = 4)))
        assertEquals(0, balance(listOf(game("one", spent = 3), game("two", spent = 3))))
    }

    @Test
    fun atMostTwoHintsPerWordAndOnlyIfTheyCanBePaid() {
        val one = UsedHints(example = true)
        val two = one.copy(letters = listOf(0))
        assertEquals(3, two.cost)
        assertTrue(HintRules.canPay(HintType.LETTER, one, available = 2))
        assertFalse(HintRules.canPay(HintType.LETTER, one, available = 1))
        assertFalse(HintRules.canPay(HintType.EXAMPLE, two, available = 10))
    }

    @Test
    fun revealedLettersSkipTheKnownOnesAndNeverCompleteTheWord() {
        val house = requireNotNull(LocalVocabularyRepository().findById("house")).exerciseFor(VocabularyLanguage.ENGLISH)
        val guesses = WordGame.restore(house, listOf("HORSE")).state.guesses
        assertEquals(0, HintRules.nextLetter(5, emptyList(), UsedHints()))
        assertEquals(1, HintRules.nextLetter(5, emptyList(), UsedHints(letters = listOf(0))))
        assertNull(HintRules.nextLetter(5, guesses, UsedHints()))
        assertNull(HintRules.nextLetter(3, emptyList(), UsedHints(letters = listOf(0, 1))))
    }

    @Test
    fun usedHintsSurviveBeingSaved() {
        listOf(UsedHints(), UsedHints(true), UsedHints(false, listOf(0, 3)), UsedHints(true, listOf(2))).forEach {
            assertEquals(it, UsedHints.decode(it.encode()))
        }
    }

    @Test
    fun leavingARepeatedWordDoesNotReturnItsHints() {
        val words = PlayedWords(setOf("a"), setOf("a"))
        assertTrue(PracticeOrder.canResume("a", attempts = 0, finished = false, words = words, usedHints = true))
        assertFalse(PracticeOrder.canResume("a", attempts = 1, finished = true, words = words, usedHints = true))
    }

    @Test
    fun everyExampleHidesItsAnswer() {
        catalog.forEach { entry ->
            VocabularyLanguage.entries.forEach { language ->
                val exercise = entry.exerciseFor(language)
                val hidden = HintRules.hideAnswer(exercise.example, exercise.answer)
                assertTrue("${entry.id}: ${exercise.example}", hidden != null && "____" in hidden)
                // Tampoco debe quedar otra forma de la palabra, como un plural.
                if (exercise.answer.length >= 5) {
                    assertFalse("${entry.id}: $hidden", hidden.orEmpty().contains(exercise.answer.dropLast(1), ignoreCase = true))
                }
            }
        }
    }
}
