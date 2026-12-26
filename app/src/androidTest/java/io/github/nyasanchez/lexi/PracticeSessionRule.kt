package io.github.nyasanchez.lexi

import android.content.Context
import androidx.test.platform.app.InstrumentationRegistry
import io.github.nyasanchez.lexi.data.account.ProgressSync
import io.github.nyasanchez.lexi.data.progress.ProgressDatabase
import org.junit.Assume.assumeTrue
import org.junit.rules.ExternalResource

/**
 * Aísla las sesiones recordadas y las partidas entre pruebas, y las restaura cuando la actividad ya cerró.
 * La práctica continúa según las partidas guardadas, así que cada prueba necesita empezar sin historial.
 */
class PracticeSessionRule : ExternalResource() {
    private val context get() = InstrumentationRegistry.getInstrumentation().targetContext
    private val preferences get() = context.getSharedPreferences("lexi-practice-session", Context.MODE_PRIVATE)
    private val database get() = ProgressDatabase.get(context).openHelper.writableDatabase
    private var original: Map<String, *>? = null

    override fun before() {
        // Con una cuenta abierta, las partidas de prueba se subirían a la nube.
        assumeTrue("Cierra la sesión de Google antes de estas pruebas.", ProgressSync.get(context).account.user.value == null)
        original = preferences.all.toMap()
        check(preferences.edit().clear().commit())
        database.execSQL("UPDATE game_records SET ownerId = '$HIDDEN' WHERE ownerId = ''")
    }

    override fun after() {
        val saved = original ?: return
        database.execSQL("DELETE FROM completed_games WHERE sessionId IN (SELECT sessionId FROM game_records WHERE ownerId = '')")
        database.execSQL("DELETE FROM game_records WHERE ownerId = ''")
        database.execSQL("UPDATE game_records SET ownerId = '' WHERE ownerId = '$HIDDEN'")
        val edit = preferences.edit().clear()
        saved.forEach { (key, value) ->
            when (value) {
                is String -> edit.putString(key, value)
                is Long -> edit.putLong(key, value)
                else -> error("Tipo de preferencia inesperado: $key")
            }
        }
        check(edit.commit())
    }

    private companion object {
        const val HIDDEN = "test-hidden"
    }
}
