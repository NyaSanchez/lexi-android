package io.github.nyasanchez.lexi.domain.practice

import io.github.nyasanchez.lexi.data.progress.PlayedEntry
import io.github.nyasanchez.lexi.data.vocabulary.VocabularyEntry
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
    private const val SPANISH_STEP = 21

    /**
     * Palabras de un nivel en el orden de cada modo, siempre del subnivel más sencillo al más difícil.
     * En inglés se sigue el catálogo; en español se recorre a saltos, para que un modo no adelante las respuestas del otro.
     * El orden es fijo: no depende del teléfono ni de la cuenta. Cambiarlo no borra avance, porque se guarda por palabra.
     */
    fun forMode(entries: List<VocabularyEntry>, answerLanguage: VocabularyLanguage): List<VocabularyEntry> {
        if (answerLanguage == VocabularyLanguage.ENGLISH) return entries
        return entries.groupBy { it.cefr }.toSortedMap().values.flatMap { words ->
            val jumps = words.indices.map { (it * SPANISH_STEP + words.size / 2) % words.size }
            // Con algunos tamaños los saltos no pasan por todas las palabras: las que falten van al final.
            (jumps + words.indices).distinct().map { words[it] }
        }
    }

    /**
     * Número de la palabra actual. La primera vez cuenta las ya jugadas, sin importar en qué orden se jugaron;
     * al repetir un nivel ya jugado indica el lugar de la palabra en la lista.
     */
    fun position(current: String, ids: List<String>, words: PlayedWords, repeating: Boolean): Int =
        if (repeating) ids.indexOf(current) + 1 else ids.count { it != current && it in words.played } + 1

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
     * o una que se está repitiendo y tiene intentos o pistas a medias.
     */
    fun canResume(
        entryId: String, attempts: Int, finished: Boolean, words: PlayedWords, usedHints: Boolean = false,
    ): Boolean = entryId !in words.played || ((attempts > 0 || usedHints) && !finished)
}
