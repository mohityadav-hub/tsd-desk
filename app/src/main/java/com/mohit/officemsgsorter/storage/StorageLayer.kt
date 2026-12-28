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

    @Query("SELECT * FROM saved_messages WHERE bucket = :bucket ORDER BY timestamp ASC, id ASC")
    fun observeByBucket(bucket: String): Flow<List<SavedMessageEntity>>

    @Query("SELECT * FROM saved_messages WHERE rawMessage LIKE '%' || :query || '%' OR primaryId LIKE '%' || :query || '%' ORDER BY timestamp ASC, id ASC")
    fun searchAll(query: String): Flow<List<SavedMessageEntity>>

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

data class RestoreSummary(
    val totalRecords: Int,
    val inserted: Int,
    val updated: Int,
    val skipped: Int,
    val customRulesRestored: Int
)
