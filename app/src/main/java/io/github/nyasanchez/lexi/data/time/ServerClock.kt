package io.github.nyasanchez.lexi.data.time

import android.content.Context
import android.os.SystemClock
import android.provider.Settings
import io.github.nyasanchez.lexi.domain.time.DeviceMoment
import io.github.nyasanchez.lexi.domain.time.TimeAnchor
import java.io.IOException
import java.net.HttpURLConnection
import java.net.URL
import kotlin.random.Random
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

/**
 * Hora de referencia tomada de un servidor de Google por HTTPS (cabecera `Date`). No requiere cuenta.
 * Después de recibirla, la hora avanza con el cronómetro del teléfono, no con su reloj.
 */
class ServerClock(context: Context) {
    private val resolver = context.applicationContext.contentResolver
    private val prefs = context.applicationContext.getSharedPreferences("lexi-server-clock", Context.MODE_PRIVATE)

    fun moment() = DeviceMoment(SystemClock.elapsedRealtime(), bootCount())

    /** Última hora recibida durante este encendido, o null si todavía no hay ninguna. */
    fun anchor(): TimeAnchor? {
        val server = prefs.getLong("server", 0L)
        if (server == 0L) return null
        val anchor = TimeAnchor(server, DeviceMoment(prefs.getLong("elapsed", 0L), prefs.getInt("boot", 0)))
        return anchor.takeIf { it.moment.bootCount == bootCount() && it.moment.elapsedMillis <= SystemClock.elapsedRealtime() }
    }

    /** Hora real actual, o null si no se ha podido consultar el servidor en este encendido. */
    fun nowMillis(): Long? = anchor()?.timeAt(moment())

    /** Pide la hora al servidor. Devuelve null sin conexión o si la respuesta no es válida. */
    suspend fun refresh(): TimeAnchor? = withContext(Dispatchers.IO) {
        val connection = try {
            URL(TIME_URL).openConnection() as HttpURLConnection
        } catch (_: IOException) {
            return@withContext null
        }
        try {
            connection.requestMethod = "HEAD"
            connection.instanceFollowRedirects = false
            connection.useCaches = false
            connection.connectTimeout = TIMEOUT_MILLIS
            connection.readTimeout = TIMEOUT_MILLIS
            val sentAt = SystemClock.elapsedRealtime()
            connection.responseCode
            val receivedAt = SystemClock.elapsedRealtime()
            val server = connection.date
            if (server < OLDEST_VALID_TIME) return@withContext null
            TimeAnchor(server, DeviceMoment((sentAt + receivedAt) / 2, bootCount())).also(::store)
        } catch (_: IOException) {
            null
        } finally {
            connection.disconnect()
        }
    }

    private fun store(anchor: TimeAnchor) {
        prefs.edit()
            .putLong("server", anchor.serverMillis)
            .putLong("elapsed", anchor.moment.elapsedMillis)
            .putInt("boot", anchor.moment.bootCount)
            .apply()
    }

    private fun bootCount(): Int = Settings.Global.getInt(resolver, Settings.Global.BOOT_COUNT, processId)

    private companion object {
        const val TIME_URL = "https://www.google.com/generate_204"
        const val TIMEOUT_MILLIS = 8_000

        /** 1 de diciembre de 2026: ninguna respuesta válida puede ser anterior a esta versión. */
        const val OLDEST_VALID_TIME = 1_796_104_800_000L

        /** Si el fabricante no informa los reinicios, la referencia solo vale mientras viva la app. */
        val processId = -Random.nextInt(1, Int.MAX_VALUE)
    }
}
