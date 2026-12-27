package io.github.nyasanchez.lexi.domain.practice

import io.github.nyasanchez.lexi.data.progress.PlayedEntry
import io.github.nyasanchez.lexi.data.vocabulary.VocabularyLanguage

/** Palabras que una persona ya jugó y cuáles acertó, en un solo modo. */
data class PlayedWords(val played: Set<String> = emptySet(), val won: Set<String> = emptySet())

/** Historial de una cuenta (o de quien juega sin cuenta), separado por idioma de respuesta. */
data class PracticeHistory(val owner: String, val byLanguage: Map<VocabularyLanguage, PlayedWords>) {
    fun wordsFor(language: VocabularyLanguage): PlayedWords = byLanguage[language] ?: PlayedWords()

    companion object {
        fun from(owner: String, entries: List<PlayedEntry>) = PracticeHistory(
            owner,
            VocabularyLanguage.entries.associateWith { language ->
                val own = entries.filter { it.answerLanguage == language.name }
                PlayedWords(
                    played = own.map { it.entryId }.toSet(),
                    won = own.filter { it.won }.map { it.entryId }.toSet(),
                )
            },
        )
    }
}

/**
 * Decide qué palabra toca a partir de las partidas guardadas, que se sincronizan con la cuenta.
 * Por eso la posición es la misma al reinstalar la app o cambiar de teléfono.
 */
object PracticeOrder {
    /** Primera palabra sin jugar; si ya se jugaron todas, la primera sin acertar; si no falta ninguna, la primera. */
    fun first(ids: List<String>, words: PlayedWords): String =
        ids.firstOrNull { it !in words.played } ?: ids.firstOrNull { it !in words.won } ?: ids.first()

    /** Palabra que sigue a [current] con el mismo criterio, buscando hacia adelante y volviendo al principio. */
    fun next(current: String, ids: List<String>, words: PlayedWords): String {
        val index = ids.indexOf(current)
        val following = ids.drop(index + 1) + ids.take(index.coerceAtLeast(0))
        return following.firstOrNull { it !in words.played }
            ?: following.firstOrNull { it !in words.won }
            ?: following.firstOrNull()
            ?: current
    }

    /**
     * Indica si se retoma la sesión recordada en el teléfono: una palabra sin resultado guardado,
     * o una que se está repitiendo y tiene intentos a medias.
     */
    fun canResume(entryId: String, attempts: Int, finished: Boolean, words: PlayedWords): Boolean =
        entryId !in words.played || (attempts > 0 && !finished)
}
