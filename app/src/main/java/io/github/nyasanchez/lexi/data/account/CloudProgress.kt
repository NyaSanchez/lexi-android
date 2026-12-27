package io.github.nyasanchez.lexi.data.account

import android.content.Context
import com.google.firebase.Timestamp
import com.google.firebase.firestore.CollectionReference
import com.google.firebase.firestore.DocumentSnapshot
import com.google.firebase.firestore.FieldValue
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.FirebaseFirestoreException
import com.google.firebase.firestore.Query
import com.google.firebase.firestore.Source
import io.github.nyasanchez.lexi.data.progress.DayStatus
import io.github.nyasanchez.lexi.data.progress.GameRecord
import io.github.nyasanchez.lexi.data.progress.ProgressDao
import io.github.nyasanchez.lexi.data.progress.SavedGame
import java.time.LocalDate

/**
 * Copia de las partidas de una cuenta en Firestore: `users/{cuenta}/games/{partida}`.
 * Las partidas no se modifican después de subirlas; las reglas están en firebase/firestore.rules.
 */
class CloudProgress(context: Context, private val dao: ProgressDao) {
    private val prefs = context.applicationContext.getSharedPreferences("lexi-cloud", Context.MODE_PRIVATE)
    private val firestore by lazy { FirebaseFirestore.getInstance() }

    private fun games(owner: String): CollectionReference =
        firestore.collection("users").document(owner).collection("games")

    /** Sube lo que falte y descarga lo que se jugó en otros teléfonos. Repetirlo no duplica partidas. */
    suspend fun sync(owner: String) {
        upload(owner)
        download(owner)
    }

    private suspend fun upload(owner: String) {
        dao.recordsToUpload(owner).chunked(BATCH_SIZE).forEach { records ->
            val pairs = records.mapNotNull { record -> dao.find(record.sessionId)?.let { it to record } }
            try {
                val batch = firestore.batch()
                pairs.forEach { (game, record) -> batch.set(games(owner).document(game.sessionId), toMap(game, record)) }
                batch.commit().await()
                dao.markUploaded(records.map { it.sessionId })
            } catch (error: FirebaseFirestoreException) {
                if (error.code != FirebaseFirestoreException.Code.PERMISSION_DENIED) throw error
                // Un rechazo anula todo el grupo: se repite de una en una para no detener las demás.
                pairs.forEach { (game, record) -> uploadOne(owner, game, record) }
            }
        }
    }

    private suspend fun uploadOne(owner: String, game: SavedGame, record: GameRecord) {
        val document = games(owner).document(game.sessionId)
        try {
            document.set(toMap(game, record)).await()
        } catch (error: FirebaseFirestoreException) {
            if (error.code != FirebaseFirestoreException.Code.PERMISSION_DENIED || record.streakDay == null) throw error
            // El servidor no aceptó el día (por ejemplo, más de 30 días sin conexión): se conserva la partida.
            document.set(toMap(game, record.copy(streakDay = null, dayStatus = DayStatus.NONE.name))).await()
            dao.setDay(game.sessionId, null, DayStatus.NONE.name)
        }
        dao.markUploaded(listOf(game.sessionId))
    }

    private suspend fun download(owner: String) {
        val key = "lastSync.$owner"
        var last = Timestamp(prefs.getLong("$key.seconds", 0L), prefs.getInt("$key.nanos", 0))
        while (true) {
            // startAt incluye el último ya leído: así no se pierden partidas subidas en el mismo instante.
            val documents = games(owner).orderBy("syncedAt", Query.Direction.ASCENDING).startAt(last)
                .limit(PAGE_SIZE).get(Source.SERVER).await().documents
            documents.forEach { document -> toGame(document, owner)?.let { (game, record) -> dao.insertDownloaded(game, record) } }
            val newest = documents.lastOrNull()?.getTimestamp("syncedAt") ?: return
            val advanced = newest > last
            last = newest
            prefs.edit().putLong("$key.seconds", last.seconds).putInt("$key.nanos", last.nanoseconds).apply()
            if (documents.size < PAGE_SIZE || !advanced) return
        }
    }

    /** Borra todas las partidas de la cuenta en la nube. */
    suspend fun deleteAll(owner: String) {
        while (true) {
            val documents = games(owner).limit(BATCH_SIZE.toLong()).get(Source.SERVER).await().documents
            if (documents.isEmpty()) break
            val batch = firestore.batch()
            documents.forEach { batch.delete(it.reference) }
            batch.commit().await()
        }
        prefs.edit().remove("lastSync.$owner.seconds").remove("lastSync.$owner.nanos").apply()
    }

    private fun toMap(game: SavedGame, record: GameRecord): Map<String, Any?> = mapOf(
        "entryId" to game.entryId,
        "answerLanguage" to game.answerLanguage,
        "answer" to game.answer,
        "translation" to game.translation,
        "won" to game.won,
        "attempts" to game.attempts,
        "completedAt" to game.completedAt,
        "localDate" to game.localDate,
        "zoneId" to game.zoneId,
        "streakDay" to record.streakDay,
        "dayStatus" to record.dayStatus,
        "syncedAt" to FieldValue.serverTimestamp(),
    ) + if (record.hintsSpent > 0) mapOf("hintsSpent" to record.hintsSpent) else emptyMap()

    /** Un documento incompleto o alterado se ignora en lugar de interrumpir la sincronización. */
    private fun toGame(document: DocumentSnapshot, owner: String): Pair<SavedGame, GameRecord>? = runCatching {
        SavedGame(
            sessionId = document.id,
            entryId = requireNotNull(document.getString("entryId")),
            answerLanguage = requireNotNull(document.getString("answerLanguage")),
            answer = requireNotNull(document.getString("answer")),
            translation = requireNotNull(document.getString("translation")),
            won = requireNotNull(document.getBoolean("won")),
            attempts = requireNotNull(document.getLong("attempts")).toInt(),
            completedAt = requireNotNull(document.getLong("completedAt")),
            localDate = requireNotNull(document.getString("localDate")),
            zoneId = requireNotNull(document.getString("zoneId")),
        ) to GameRecord(
            sessionId = document.id,
            ownerId = owner,
            streakDay = document.getString("streakDay")?.let { LocalDate.parse(it).toString() },
            dayStatus = DayStatus.valueOf(requireNotNull(document.getString("dayStatus"))).name,
            uploaded = true,
            hintsSpent = document.getLong("hintsSpent")?.toInt() ?: 0,
        )
    }.getOrNull()

    private companion object {
        const val BATCH_SIZE = 400
        const val PAGE_SIZE = 500L
    }
}
