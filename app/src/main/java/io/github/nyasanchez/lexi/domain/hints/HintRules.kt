package io.github.nyasanchez.lexi.domain.hints

import io.github.nyasanchez.lexi.data.progress.HintGame
import io.github.nyasanchez.lexi.data.vocabulary.VocabularyEntry
import io.github.nyasanchez.lexi.domain.daily.DailyChallenges
import io.github.nyasanchez.lexi.domain.game.EvaluatedGuess
import io.github.nyasanchez.lexi.domain.game.LetterMark
import io.github.nyasanchez.lexi.domain.level.LevelRules
import java.time.LocalDate

enum class HintType(val cost: Int) {
    /** La frase de ejemplo con un hueco en lugar de la respuesta. */
    EXAMPLE(1),

    /** Una letra correcta en su posición. */
    LETTER(2),
}

/** Pistas usadas en una partida. `letters` contiene las posiciones reveladas, desde cero. */
data class UsedHints(val example: Boolean = false, val letters: List<Int> = emptyList()) {
    val count: Int get() = letters.size + if (example) 1 else 0
    val cost: Int get() = letters.size * HintType.LETTER.cost + if (example) HintType.EXAMPLE.cost else 0

    /** Texto breve para recordar la partida en el teléfono, por ejemplo «E,0». */
    fun encode(): String = (listOfNotNull("E".takeIf { example }) + letters.map { it.toString() }).joinToString(",")

    companion object {
        fun decode(text: String): UsedHints {
            val parts = text.split(",")
            return UsedHints("E" in parts, parts.mapNotNull { it.toIntOrNull() }.distinct())
        }
    }
}

/** Reglas de las pistas. No toca la base de datos ni la interfaz. */
object HintRules {
    const val INITIAL = 3
    const val MAX_SAVED = 10
    const val MAX_PER_WORD = 2
    const val STREAK_DAYS = 7

    private const val DAILY_FINISHED = 1
    private const val DAILY_WON = 1
    private const val STREAK_REWARD = 3
    private const val LEVEL_REWARD = 5
    private const val GAP = "____"

    /**
     * Pistas disponibles, calculadas con el historial en orden. No se guarda un saldo: al sincronizar o reinstalar
     * se obtiene el mismo resultado. Lo que se gane por encima del máximo se pierde.
     */
    fun balance(catalog: List<VocabularyEntry>, games: List<HintGame>): Int {
        val rewardDays = streakRewardDays(games.filter { it.won }.mapNotNull { it.streakDay })
        val rewarded = mutableSetOf<String>()
        val dailyDates = mutableSetOf<String>()
        val won = mutableMapOf<String, MutableSet<String>>()
        val unlocked = mutableMapOf<String, Int>()
        var balance = INITIAL
        games.forEach { game ->
            var earned = 0
            DailyChallenges.dateOf(game.sessionId)?.let { date ->
                if (dailyDates.add(date)) earned += DAILY_FINISHED + if (game.won) DAILY_WON else 0
            }
            if (game.won && game.streakDay in rewardDays && rewarded.add(game.streakDay.orEmpty())) earned += STREAK_REWARD
            // Cada modo desbloquea sus propios niveles; el Básico siempre está disponible.
            if (game.won && won.getOrPut(game.answerLanguage) { mutableSetOf() }.add(game.entryId)) {
                val now = LevelRules.statuses(catalog, won.getValue(game.answerLanguage)).count { it.unlocked }
                earned += (now - (unlocked[game.answerLanguage] ?: 1)) * LEVEL_REWARD
                unlocked[game.answerLanguage] = now
            }
            balance = ((balance - game.hintsSpent).coerceAtLeast(0) + earned).coerceAtMost(MAX_SAVED)
        }
        return balance
    }

    /** Días en que una racha llega a 7, 14, 21… días seguidos. */
    private fun streakRewardDays(days: List<String>): Set<String> {
        var previous: LocalDate? = null
        var run = 0
        return days.map { LocalDate.parse(it) }.distinct().sorted().filter { day ->
            run = if (previous?.plusDays(1) == day) run + 1 else 1
            previous = day
            run % STREAK_DAYS == 0
        }.map { it.toString() }.toSet()
    }

    /** Siguiente letra por revelar, o null si solo falta una: la pista nunca completa la respuesta. */
    fun nextLetter(length: Int, guesses: List<EvaluatedGuess>, used: UsedHints): Int? {
        val known = used.letters + guesses.flatMap { guess ->
            guess.letters.indices.filter { guess.letters[it].mark == LetterMark.CORRECT }
        }
        val unknown = (0 until length).filter { it !in known }
        return unknown.firstOrNull().takeIf { unknown.size > 1 }
    }

    fun canPay(type: HintType, used: UsedHints, available: Int): Boolean =
        used.count < MAX_PER_WORD && available >= type.cost

    /** La frase con un hueco en lugar de la respuesta, o null si la frase no la contiene tal cual. */
    fun hideAnswer(example: String, answer: String): String? {
        val word = Regex("(?<!\\p{L})${Regex.escape(answer)}(?!\\p{L})", RegexOption.IGNORE_CASE)
        return example.replace(word, GAP).takeIf { it != example }
    }
}
