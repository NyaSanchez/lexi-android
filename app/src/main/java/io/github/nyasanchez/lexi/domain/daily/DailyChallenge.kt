package io.github.nyasanchez.lexi.domain.daily

import io.github.nyasanchez.lexi.data.vocabulary.DailyVocabulary
import io.github.nyasanchez.lexi.data.vocabulary.VocabularyEntry
import io.github.nyasanchez.lexi.data.vocabulary.VocabularyExercise
import io.github.nyasanchez.lexi.data.vocabulary.VocabularyLanguage
import io.github.nyasanchez.lexi.domain.game.WordGame
import java.time.LocalDate
import java.time.temporal.ChronoUnit

/** La palabra de un día. Es la misma para todas las personas. */
data class DailyChallenge(val date: LocalDate, val entry: VocabularyEntry, val answerLanguage: VocabularyLanguage) {
    val exercise: VocabularyExercise get() = entry.exerciseFor(answerLanguage)
}

/** Decide el reto de cada día. No toca la base de datos, la interfaz ni el reloj del teléfono. */
object DailyChallenges {
    /**
     * Lunes en que se jugó la primera palabra.
     * PENDIENTE: poner el lunes de la semana de publicación. Después de publicar no debe cambiar.
     */
    val START: LocalDate = LocalDate.of(2026, 12, 21)

    private const val SESSION_PREFIX = "daily-"

    /**
     * Cada día avanza una palabra y alterna el idioma. El total es de semanas completas, así que la primera
     * palabra siempre cae en lunes; y es impar, así que en la siguiente vuelta cada palabra cambia de idioma.
     * Devuelve null si el reto todavía no empieza.
     */
    fun forDate(date: LocalDate, entries: List<VocabularyEntry> = DailyVocabulary.entries): DailyChallenge? {
        val index = ChronoUnit.DAYS.between(START, date)
        if (index < 0) return null
        return DailyChallenge(
            date = date,
            entry = entries[(index % entries.size).toInt()],
            answerLanguage = if (index % 2 == 0L) VocabularyLanguage.ENGLISH else VocabularyLanguage.SPANISH,
        )
    }

    /** Inicio del identificador de las partidas de ese día; permite saber si ya se jugó, también en otro teléfono. */
    fun sessionPrefix(date: LocalDate): String = "$SESSION_PREFIX$date-"

    /** Fecha del reto al que pertenece una partida, o null si es de la práctica. */
    fun dateOf(sessionId: String): String? =
        if (sessionId.startsWith(SESSION_PREFIX)) sessionId.removePrefix(SESSION_PREFIX).take(10) else null

    /** Invitación a resolver el mismo reto: lleva la pista que todos ven al abrirlo, nunca la respuesta. */
    fun shareText(challenge: DailyChallenge, won: Boolean, attempts: Int): String {
        val exercise = challenge.exercise
        val language = if (challenge.answerLanguage == VocabularyLanguage.ENGLISH) "inglés" else "español"
        val result = if (won) "Resolví el Reto diario de Lexi en $attempts de ${WordGame.MAX_ATTEMPTS} intentos 🎉"
        else "Hoy no pude con el Reto diario de Lexi 😅"
        // Sin decir «palabra» ni «respuesta»: también son soluciones del banco.
        val question = if (won) "¿Puedes resolverlo?" else "¿Tú sí puedes resolverlo?"
        return "$result\n\n$question\n\"${exercise.definition}\"\nPista: ${exercise.letterCount} letras, en $language."
    }
}
