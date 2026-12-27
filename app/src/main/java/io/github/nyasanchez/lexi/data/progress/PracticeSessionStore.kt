package io.github.nyasanchez.lexi.data.progress

import android.content.Context
import io.github.nyasanchez.lexi.data.vocabulary.VocabularyLevel
import io.github.nyasanchez.lexi.domain.game.WordGame
import io.github.nyasanchez.lexi.domain.hints.UsedHints

/**
 * Recuerda dónde se quedó la persona en cada modo y nivel. Los resultados terminados siguen en Room.
 * Cada combinación de modo y nivel guarda su propia palabra.
 */
class PracticeSessionStore(context: Context) {
    companion object {
        /**
         * Clave de guardado de un modo y un nivel. El nivel Básico conserva la clave que ya se usaba
         * antes de que existieran los niveles, para no perder el avance de quien ya estaba practicando.
         */
        fun key(modeId: String, level: VocabularyLevel, owner: String = GameRecord.GUEST): String =
            prefix(owner) + if (level == VocabularyLevel.BASIC) modeId else "$modeId.${level.name.lowercase()}"

        // Quien juega sin cuenta conserva las claves anteriores; cada cuenta tiene las suyas.
        private fun prefix(owner: String): String = if (owner == GameRecord.GUEST) "" else "$owner/"
    }

    private val prefs = context.applicationContext
        .getSharedPreferences("lexi-practice-session", Context.MODE_PRIVATE)

    data class Session(
        val entryId: String,
        val attempts: List<String>,
        val sessionId: String,
        val completedAt: Long,
        val zoneId: String,
        /** Pistas usadas en la palabra a medias (UsedHints.encode). */
        val hints: String = "",
    )

    fun load(modeId: String): Session? = try {
        val entryId = prefs.getString("$modeId.entry", null)
        val sessionId = prefs.getString("$modeId.session", null)
        val attempts = prefs.getString("$modeId.attempts", "").orEmpty()
            .split(",").filter { it.isNotBlank() }
        if (entryId == null || sessionId == null || attempts.size > WordGame.MAX_ATTEMPTS) null
        else Session(
            entryId, attempts, sessionId,
            prefs.getLong("$modeId.completedAt", 0L),
            prefs.getString("$modeId.zone", "").orEmpty(),
            prefs.getString("$modeId.hints", "").orEmpty(),
        )
    } catch (_: Exception) {
        null // datos corruptos: se empieza desde la primera palabra
    }

    fun save(modeId: String, session: Session) {
        prefs.edit()
            .putString("$modeId.entry", session.entryId)
            .putString("$modeId.session", session.sessionId)
            .putString("$modeId.attempts", session.attempts.joinToString(","))
            .putLong("$modeId.completedAt", session.completedAt)
            .putString("$modeId.zone", session.zoneId)
            .putString("$modeId.hints", session.hints)
            .apply()
    }

    private fun belongsTo(key: String, owner: String): Boolean =
        if (owner == GameRecord.GUEST) '/' !in key else key.startsWith(prefix(owner))

    /** Pistas gastadas en palabras sin terminar, que todavía no están en el historial. */
    fun hintsInProgress(owner: String, except: String? = null): Int = prefs.all.keys
        .filter { it.endsWith(".hints") && belongsTo(it, owner) }
        .map { it.removeSuffix(".hints") }
        .filter { it != except }
        .mapNotNull { load(it) }
        .filter { it.completedAt == 0L }
        .sumOf { UsedHints.decode(it.hints).cost }

    /**
     * Pasa las palabras a medias de un dueño a otro, igual que sus partidas al iniciar sesión o borrar la cuenta.
     * Si el destino ya tiene una palabra en ese modo y nivel, conserva la suya.
     */
    fun move(from: String, to: String) {
        val source = prefix(from)
        val saved = prefs.all
        val own = saved.filterKeys { belongsTo(it, from) }
        if (own.isEmpty()) return
        val edit = prefs.edit()
        own.forEach { (key, value) ->
            val name = key.removePrefix(source)
            if ("${prefix(to)}${name.substringBeforeLast('.')}.entry" !in saved) {
                when (value) {
                    is String -> edit.putString(prefix(to) + name, value)
                    is Long -> edit.putLong(prefix(to) + name, value)
                }
            }
            edit.remove(key)
        }
        edit.apply()
    }
}