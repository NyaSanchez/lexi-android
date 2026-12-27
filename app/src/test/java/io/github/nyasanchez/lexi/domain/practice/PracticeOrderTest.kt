package io.github.nyasanchez.lexi.domain.practice

import io.github.nyasanchez.lexi.data.progress.PlayedEntry
import io.github.nyasanchez.lexi.data.vocabulary.LocalVocabularyRepository
import io.github.nyasanchez.lexi.data.vocabulary.VocabularyLanguage
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class PracticeOrderTest {
    private val ids = listOf("a", "b", "c", "d")

    @Test
    fun afterSixWordsPracticeOpensOnTheSeventh() {
        val catalog = LocalVocabularyRepository().all().map { it.id }
        val six = catalog.take(6).toSet()
        assertEquals(catalog[6], PracticeOrder.first(catalog, PlayedWords(six, six)))
        assertEquals(catalog[0], PracticeOrder.first(catalog, PlayedWords()))
    }

    @Test
    fun lostWordsAreSkippedUntilEveryWordHasBeenPlayed() {
        assertEquals("c", PracticeOrder.first(ids, PlayedWords(setOf("a", "b"), setOf("a"))))
        assertEquals("b", PracticeOrder.first(ids, PlayedWords(ids.toSet(), setOf("a", "c"))))
        assertEquals("a", PracticeOrder.first(ids, PlayedWords(ids.toSet(), ids.toSet())))
    }

    @Test
    fun nextSkipsPlayedWordsAndWrapsAround() {
        assertEquals("d", PracticeOrder.next("b", ids, PlayedWords(setOf("b", "c"), setOf("b", "c"))))
        assertEquals("a", PracticeOrder.next("d", ids, PlayedWords(setOf("b", "c", "d"), setOf("d"))))
        assertEquals("b", PracticeOrder.next("c", ids, PlayedWords(ids.toSet(), setOf("a", "c", "d"))))
    }

    @Test
    fun aCompletedLevelCanBeRepeatedInOrder() {
        val all = PlayedWords(ids.toSet(), ids.toSet())
        assertEquals("c", PracticeOrder.next("b", ids, all))
        assertEquals("a", PracticeOrder.next("d", ids, all))
        assertEquals("a", PracticeOrder.next("a", listOf("a"), all))
    }

    @Test
    fun onlyUnfinishedOrUnsavedSessionsAreResumed() {
        val words = PlayedWords(setOf("a"), setOf("a"))
        assertTrue(PracticeOrder.canResume("b", attempts = 0, finished = false, words = words))
        assertTrue(PracticeOrder.canResume("b", attempts = 6, finished = true, words = words))
        assertTrue(PracticeOrder.canResume("a", attempts = 2, finished = false, words = words))
        assertFalse(PracticeOrder.canResume("a", attempts = 0, finished = false, words = words))
        assertFalse(PracticeOrder.canResume("a", attempts = 1, finished = true, words = words))
    }

    @Test
    fun eachModeHasItsOwnPosition() {
        val history = PracticeHistory.from(
            "account",
            listOf(PlayedEntry("a", "ENGLISH", true), PlayedEntry("b", "ENGLISH", false), PlayedEntry("a", "SPANISH", false)),
        )
        assertEquals(PlayedWords(setOf("a", "b"), setOf("a")), history.wordsFor(VocabularyLanguage.ENGLISH))
        assertEquals("b", PracticeOrder.first(ids, history.wordsFor(VocabularyLanguage.SPANISH)))
    }
}
