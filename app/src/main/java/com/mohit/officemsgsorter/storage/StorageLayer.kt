package com.mohit.officemsgsorter.storage

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Index
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Entity(
    tableName = "saved_messages",
    indices = [
        Index(value = ["bucket", "timestamp"]),
        Index(value = ["contentHash"], unique = true)
    ]
)
data class SavedMessageEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0L,
    val bucket: String,
    val subType: String,
    val primaryId: String,
    val routeOrLocation: String,
    val metricOrTime: String,
    val extraTag: String,
    val groupName: String,
    val rawMessage: String,
    val contentHash: String,
    val timestamp: Long = System.currentTimeMillis()
)

@Dao
interface MessageDao {
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertIfNew(msg: SavedMessageEntity): Long

    @Update
    suspend fun update(msg: SavedMessageEntity)

    @Query("SELECT * FROM saved_messages ORDER BY timestamp ASC, id ASC")
    fun observeAll(): Flow<List<SavedMessageEntity>>

    @Query("SELECT * FROM saved_messages ORDER BY id ASC")
    suspend fun getAllOnce(): List<SavedMessageEntity>

    @Query("SELECT * FROM saved_messages WHERE bucket = :bucket ORDER BY id DESC")
    suspend fun getByBucketOnce(bucket: String): List<SavedMessageEntity>

    @Query("SELECT * FROM saved_messages WHERE bucket = :bucket AND timestamp BETWEEN :minTs AND :maxTs ORDER BY id DESC")
    suspend fun getByBucketInWindow(bucket: String, minTs: Long, maxTs: Long): List<SavedMessageEntity>

    @Query("SELECT * FROM saved_messages WHERE contentHash = :hash LIMIT 1")
    suspend fun getByContentHash(hash: String): SavedMessageEntity?

    @Query("SELECT COUNT(*) FROM saved_messages WHERE timestamp >= :sinceMillis")
    suspend fun countSince(sinceMillis: Long): Int

    @Query("SELECT id FROM saved_messages WHERE bucket = :bucket")
    suspend fun getIdsByBucket(bucket: String): List<Long>

    @Query("SELECT * FROM saved_messages ORDER BY timestamp DESC, id DESC LIMIT 1")
    suspend fun getLatestOnce(): SavedMessageEntity?

    @Query("SELECT * FROM saved_messages WHERE bucket = :bucket ORDER BY timestamp ASC, id ASC")
    fun observeByBucket(bucket: String): Flow<List<SavedMessageEntity>>

    /**
     * LIKE-based search. Callers must escape user input with [escapeLikeQuery] so that
     * '%' and '_' are treated as literal characters rather than SQL wildcards.
     * For raw unescaped user input, prefer [searchAllLiteral].
     */
    @Query("SELECT * FROM saved_messages WHERE rawMessage LIKE '%' || :query || '%' ESCAPE '\\' OR primaryId LIKE '%' || :query || '%' ESCAPE '\\' ORDER BY timestamp ASC, id ASC")
    fun searchAll(query: String): Flow<List<SavedMessageEntity>>

    /** Case-insensitive literal substring search; no LIKE wildcards are interpreted. */
    @Query("SELECT * FROM saved_messages WHERE instr(lower(rawMessage), lower(:query)) > 0 OR instr(lower(primaryId), lower(:query)) > 0 ORDER BY timestamp ASC, id ASC")
    fun searchAllLiteral(query: String): Flow<List<SavedMessageEntity>>

    @Query("DELETE FROM saved_messages WHERE id = :id")
    suspend fun deleteById(id: Long)

    @Query("DELETE FROM saved_messages WHERE timestamp < :cutoffMillis")
    suspend fun deleteOlderThan(cutoffMillis: Long): Int

    @Query("DELETE FROM saved_messages")
    suspend fun deleteAll()
}

@Database(
    entities = [SavedMessageEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun messageDao(): MessageDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun get(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "tsd_ssb_sorter.db"
                ).build().also { INSTANCE = it }
            }
        }
    }
}

/** Escapes SQLite LIKE wildcards for use with [MessageDao.searchAll]. */
fun escapeLikeQuery(query: String): String =
    query.replace("\\", "\\\\").replace("%", "\\%").replace("_", "\\_")

data class RestoreSummary(
    val totalRecords: Int,
    val inserted: Int,
    val updated: Int,
    val skipped: Int,
    val customRulesRestored: Int
)
