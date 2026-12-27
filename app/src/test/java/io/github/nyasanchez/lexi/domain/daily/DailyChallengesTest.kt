package io.github.nyasanchez.lexi.domain.daily

import io.github.nyasanchez.lexi.data.vocabulary.CefrLevel
import io.github.nyasanchez.lexi.data.vocabulary.DailyVocabulary
import io.github.nyasanchez.lexi.data.vocabulary.LocalVocabularyRepository
import io.github.nyasanchez.lexi.data.vocabulary.VocabularyLanguage.ENGLISH
import io.github.nyasanchez.lexi.data.vocabulary.VocabularyLanguage.SPANISH
import io.github.nyasanchez.lexi.domain.game.WordGame
import java.time.DayOfWeek
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class DailyChallengesTest {
    private val entries = DailyVocabulary.entries
    private fun day(index: Long) = requireNotNull(DailyChallenges.forDate(DailyChallenges.START.plusDays(index)))
    private fun containsWord(text: String, word: String) =
        Regex("(?iuU)\\b${Regex.escape(word)}\\b").containsMatchIn(text)

    @Test
    fun theChallengeStartsOnAMondayAndNotBefore() {
        assertEquals(DayOfWeek.MONDAY, DailyChallenges.START.dayOfWeek)
        assertNull(DailyChallenges.forDate(DailyChallenges.START.minusDays(1)))
        assertEquals("daily-001", day(0).entry.id)
    }

    @Test
    fun eachDayAdvancesOneWordAndAlternatesTheLanguage() {
        assertEquals(listOf("daily-001", "daily-002", "daily-008"), listOf(0L, 1L, 7L).map { day(it).entry.id })
        assertEquals(listOf(ENGLISH, SPANISH, ENGLISH, SPANISH), (0L..3L).map { day(it).answerLanguage })
    }

    @Test
    fun difficultyGrowsFromMondayToSundayEveryWeek() {
        listOf(0L, 52L, 53L, 200L).forEach { week ->
            val levels = (0L..6L).map { day(week * 7 + it).entry.cefr }
            assertEquals("semana $week", DailyVocabulary.weekLevels, levels)
            assertEquals("semana $week", levels.sorted(), levels)
        }
        assertEquals(CefrLevel.A1, day(0).entry.cefr)
        assertEquals(CefrLevel.C2, day(6).entry.cefr)
    }

    @Test
    fun wordsLastMoreThanAYearAndReturnInTheOtherLanguage() {
        assertTrue(entries.size >= 366)
        assertEquals(0, entries.size % 7)
        assertEquals(1, entries.size % 2)
        assertEquals(entries.size, (0 until entries.size).map { day(it.toLong()).entry.id }.distinct().size)
        val again = day(entries.size.toLong())
        assertEquals(day(0).entry, again.entry)
        assertEquals(SPANISH, again.answerLanguage)
    }

    @Test
    fun noWordRepeatsInTheBankOrInTheLevels() {
        val all = entries + LocalVocabularyRepository().allLevels()
        assertEquals(all.size, all.map { it.id }.distinct().size)
        assertEquals(all.size, all.map { it.spanish.word }.distinct().size)
        assertEquals(all.size, all.map { it.english.word }.distinct().size)
    }

    @Test
    fun wordsFitTheBoardAndTheirTextsAreUseful() {
        entries.forEach { entry ->
            listOf(entry.spanish, entry.english).forEach { text ->
                assertTrue("${entry.id}: ${text.word}", text.word.length in 3..10)
                assertFalse("${entry.id}: la definición contiene ${text.word}", containsWord(text.definition, text.word))
                assertTrue("${entry.id}: falta ${text.word} en el ejemplo", containsWord(text.example, text.word))
            }
            listOf(ENGLISH, SPANISH).forEach { language ->
                val exercise = entry.exerciseFor(language)
                assertEquals(1, WordGame.restore(exercise, listOf(exercise.answer)).state.attemptsUsed)
            }
        }
    }

    @Test
    fun theSharedMessageInvitesWithTheClueAndNotTheAnswer() {
        val house = requireNotNull(LocalVocabularyRepository().findById("house"))
        val english = DailyChallenge(DailyChallenges.START, house, ENGLISH)
        val spanish = DailyChallenge(DailyChallenges.START, house, SPANISH)
        assertEquals(
            "Resolví el Reto diario de Lexi en 3 de 6 intentos 🎉\n\n¿Puedes resolverlo?\n" +
                "\"${house.spanish.definition}\"\nPista: 5 letras, en inglés.",
            DailyChallenges.shareText(english, won = true, attempts = 3),
        )
        assertEquals(
            "Hoy no pude con el Reto diario de Lexi 😅\n\n¿Tú sí puedes resolverlo?\n" +
                "\"${house.english.definition}\"\nPista: 4 letras, en español.",
            DailyChallenges.shareText(spanish, won = false, attempts = 6),
        )
    }

    @Test
    fun noSharedMessageContainsItsAnswerOrTranslation() {
        // Dos vueltas del banco: cada palabra se comparte en los dos idiomas.
        (0L until entries.size * 2L).map(::day).forEach { challenge ->
            listOf(true, false).forEach { won ->
                val text = DailyChallenges.shareText(challenge, won, attempts = 6)
                listOf(challenge.entry.spanish.word, challenge.entry.english.word).forEach { word ->
                    assertFalse("${challenge.entry.id}: el mensaje contiene $word", containsWord(text, word))
                }
            }
        }
    }

    @Test
    fun sessionPrefixesIdentifyASingleDay() {
        assertEquals("daily-2026-12-21-", DailyChallenges.sessionPrefix(DailyChallenges.START))
    }
}
