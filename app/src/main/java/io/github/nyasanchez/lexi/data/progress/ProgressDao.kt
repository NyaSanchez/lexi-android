package io.github.nyasanchez.lexi.data.progress

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

/** Las consultas de progreso reciben `owner`: la cuenta con sesión iniciada o GameRecord.GUEST. */
@Dao
interface ProgressDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(game: SavedGame): Long

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertRecord(record: GameRecord): Long

    @Query("SELECT * FROM completed_games WHERE sessionId = :id")
    suspend fun find(id: String): SavedGame?

    @Query("SELECT * FROM game_records WHERE sessionId = :id")
    suspend fun findRecord(id: String): GameRecord?

    @Transaction
    suspend fun saveOnce(game: SavedGame, record: GameRecord = GameRecord(game.sessionId)) {
        if (insert(game) == -1L) {
            check(find(game.sessionId) == game) { "El identificador ya corresponde a otro resultado." }
        } else {
            insertRecord(record)
        }
    }

    /** Añade una partida descargada de la nube; si ya estaba en el teléfono no la cambia. */
    @Transaction
    suspend fun insertDownloaded(game: SavedGame, record: GameRecord) {
        if (insert(game) != -1L) insertRecord(record)
    }

    @Query("SELECT COUNT(*) FROM game_records WHERE ownerId = :owner")
    fun observeCount(owner: String): Flow<Long>

    @Query(
        """
        SELECT COUNT(*) AS total,
            COALESCE(SUM(CASE WHEN won = 1 THEN 1 ELSE 0 END), 0) AS wins,
            COALESCE(SUM(CASE WHEN won = 0 THEN 1 ELSE 0 END), 0) AS losses,
            COUNT(DISTINCT CASE WHEN won = 1 THEN entryId ELSE NULL END) AS uniqueWords
        FROM completed_games INNER JOIN game_records USING (sessionId)
        WHERE ownerId = :owner
    """
    )
    suspend fun summary(owner: String): ProgressSummary

    @Query(
        """
        SELECT completed_games.* FROM completed_games INNER JOIN game_records USING (sessionId)
        WHERE ownerId = :owner
        ORDER BY completedAt DESC, sessionId ASC LIMIT 20
    """
    )
    suspend fun recent(owner: String): List<SavedGame>

    @Transaction
    suspend fun snapshot(owner: String = GameRecord.GUEST): ProgressSnapshot =
        ProgressSnapshot(summary(owner), recent(owner))

    /** Días con al menos un acierto que cuentan para la racha: heredados o confirmados por el servidor. */
    @Query(
        """
        SELECT DISTINCT streakDay FROM completed_games INNER JOIN game_records USING (sessionId)
        WHERE ownerId = :owner AND won = 1 AND streakDay IS NOT NULL
        ORDER BY streakDay DESC
    """
    )
    fun observeWinningDays(owner: String): Flow<List<String>>

    /**
     * Partida del Reto diario de un día, reconocida por el inicio de su identificador (DailyChallenges.sessionPrefix).
     * Si se jugó en dos teléfonos antes de sincronizar, vale la primera.
     */
    @Query(
        """
        SELECT completed_games.* FROM completed_games INNER JOIN game_records USING (sessionId)
        WHERE ownerId = :owner AND substr(sessionId, 1, length(:prefix)) = :prefix
        ORDER BY completedAt ASC, sessionId ASC LIMIT 1
    """
    )
    fun observeDailyGame(owner: String, prefix: String): Flow<SavedGame?>

    /** Historial en orden, para calcular las pistas ganadas y gastadas (HintRules). */
    @Query(
        """
        SELECT sessionId, entryId, answerLanguage, won, streakDay, hintsSpent
        FROM completed_games INNER JOIN game_records USING (sessionId)
        WHERE ownerId = :owner
        ORDER BY completedAt ASC, sessionId ASC
    """
    )
    fun observeHintGames(owner: String): Flow<List<HintGame>>

    @Query("SELECT COUNT(*) FROM game_records WHERE ownerId = :owner AND dayStatus = 'PENDING'")
    fun observePendingDays(owner: String): Flow<Int>

    /** Palabras acertadas al menos una vez, con el idioma en que se respondió (el modo). */
    @Query(
        """
        SELECT DISTINCT entryId, answerLanguage
        FROM completed_games INNER JOIN game_records USING (sessionId)
        WHERE ownerId = :owner AND won = 1
    """
    )
    fun observeWonEntries(owner: String): Flow<List<WonEntry>>

    /** Palabras jugadas en cada modo; de aquí sale la palabra en la que continúa la práctica. */
    @Query(
        """
        SELECT entryId, answerLanguage, MAX(won) AS won
        FROM completed_games INNER JOIN game_records USING (sessionId)
        WHERE ownerId = :owner
        GROUP BY entryId, answerLanguage
    """
    )
    fun observePlayedEntries(owner: String): Flow<List<PlayedEntry>>

    /**
     * Palabras que se perdieron y todavía no se han acertado en ese mismo modo, las perdidas más recientes primero.
     * En cuanto se acierta la palabra (en Repaso o en la práctica normal) deja de aparecer.
     */
    @Query(
        """
        SELECT entryId, answerLanguage, MAX(completedAt) AS lastLostAt
        FROM completed_games INNER JOIN game_records USING (sessionId)
        WHERE ownerId = :owner
        GROUP BY entryId, answerLanguage
        HAVING MAX(won) = 0
        ORDER BY lastLostAt DESC, entryId ASC
    """
    )
    fun observeReviewEntries(owner: String = GameRecord.GUEST): Flow<List<ReviewEntry>>

    @Query("SELECT * FROM game_records WHERE dayStatus = 'PENDING'")
    suspend fun pendingRecords(): List<GameRecord>

    @Query("UPDATE game_records SET streakDay = :day, dayStatus = :status WHERE sessionId = :id")
    suspend fun setDay(id: String, day: String?, status: String)

    @Query("SELECT * FROM game_records WHERE ownerId = :owner AND uploaded = 0 AND dayStatus != 'PENDING'")
    suspend fun recordsToUpload(owner: String): List<GameRecord>

    @Query("UPDATE game_records SET uploaded = 1 WHERE sessionId IN (:ids)")
    suspend fun markUploaded(ids: List<String>)

    /** La copia en la nube ya no existe: se volverá a subir en la siguiente sincronización. */
    @Query("UPDATE game_records SET uploaded = 0 WHERE ownerId = :owner")
    suspend fun markNotUploaded(owner: String)

    /** El progreso jugado sin cuenta pasa a la cuenta con la que se inicia sesión. */
    @Query("UPDATE game_records SET ownerId = :owner WHERE ownerId = ''")
    suspend fun assignGuestGames(owner: String)

    /** Al borrar la cuenta, el teléfono conserva una copia local sin dueño. */
    @Query("UPDATE game_records SET ownerId = '', uploaded = 0 WHERE ownerId = :owner")
    suspend fun releaseGames(owner: String)
}
