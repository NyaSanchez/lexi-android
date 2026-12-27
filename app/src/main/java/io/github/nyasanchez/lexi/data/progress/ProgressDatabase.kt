package io.github.nyasanchez.lexi.data.progress

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(entities = [SavedGame::class, GameRecord::class], version = 3, exportSchema = true)
abstract class ProgressDatabase : RoomDatabase() {
    abstract fun progressDao(): ProgressDao

    companion object {
        @Volatile private var instance: ProgressDatabase? = null

        /** Conserva todas las partidas y las rachas que ya existían, con la fecha que tenían. */
        internal val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    "CREATE TABLE IF NOT EXISTS `game_records` (`sessionId` TEXT NOT NULL, `ownerId` TEXT NOT NULL, " +
                        "`streakDay` TEXT, `dayStatus` TEXT NOT NULL, `elapsedMillis` INTEGER, `bootCount` INTEGER, " +
                        "`uploaded` INTEGER NOT NULL, PRIMARY KEY(`sessionId`))",
                )
                db.execSQL("CREATE INDEX IF NOT EXISTS `index_game_records_ownerId` ON `game_records` (`ownerId`)")
                db.execSQL(
                    "INSERT INTO `game_records` (`sessionId`, `ownerId`, `streakDay`, `dayStatus`, `uploaded`) " +
                        "SELECT `sessionId`, '', `localDate`, 'LEGACY', 0 FROM `completed_games`",
                )
            }
        }

        /** Las partidas anteriores a las pistas no gastaron ninguna. */
        internal val MIGRATION_2_3 = object : Migration(2, 3) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE `game_records` ADD COLUMN `hintsSpent` INTEGER NOT NULL DEFAULT 0")
            }
        }

        fun get(context: Context): ProgressDatabase = instance ?: synchronized(this) {
            instance ?: Room.databaseBuilder(
                context.applicationContext, ProgressDatabase::class.java, "lexi-progress.db",
            ).addMigrations(MIGRATION_1_2, MIGRATION_2_3).build().also { instance = it }
        }
    }
}
