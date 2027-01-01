package com.example.data.local

import android.content.Context
import androidx.room.Dao
import androidx.room.Database
import androidx.room.Entity
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.PrimaryKey
import androidx.room.Query
import androidx.room.Room
import androidx.room.RoomDatabase
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "lesson_progress")
data class LessonProgressEntity(
    @PrimaryKey val lessonId: String,
    val levelCode: String,
    val isCompleted: Boolean,
    val bestQuizScore: Int,
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "vocab_progress")
data class VocabProgressEntity(
    @PrimaryKey val vocabId: String,
    val levelCode: String,
    val isBookmarked: Boolean = false,
    val isMastered: Boolean = false,
    val reviewCount: Int = 0,
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "mock_exam_results")
data class MockExamResultEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val levelCode: String,
    val correctCount: Int,
    val totalCount: Int,
    val percentage: Int,
    val elapsedSeconds: Int,
    val timestamp: Long = System.currentTimeMillis()
)

@Dao
interface TocflProgressDao {

    @Query("SELECT * FROM lesson_progress")
    fun observeAllLessonProgress(): Flow<List<LessonProgressEntity>>

    @Query("SELECT * FROM vocab_progress")
    fun observeAllVocabProgress(): Flow<List<VocabProgressEntity>>

    @Query("SELECT * FROM mock_exam_results ORDER BY timestamp DESC")
    fun observeAllExamResults(): Flow<List<MockExamResultEntity>>

    @Query("SELECT * FROM lesson_progress WHERE lessonId = :lessonId LIMIT 1")
    suspend fun getLessonProgress(lessonId: String): LessonProgressEntity?

    @Query("SELECT * FROM vocab_progress WHERE vocabId = :vocabId LIMIT 1")
    suspend fun getVocabProgress(vocabId: String): VocabProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertLessonProgress(entity: LessonProgressEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertVocabProgress(entity: VocabProgressEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertExamResult(entity: MockExamResultEntity)

    @Query("DELETE FROM lesson_progress")
    suspend fun clearLessonProgress()

    @Query("DELETE FROM vocab_progress")
    suspend fun clearVocabProgress()

    @Query("DELETE FROM mock_exam_results")
    suspend fun clearExamResults()
}

@Database(
    entities = [
        LessonProgressEntity::class,
        VocabProgressEntity::class,
        MockExamResultEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class TocflDatabase : RoomDatabase() {
    abstract fun progressDao(): TocflProgressDao

    companion object {
        @Volatile
        private var INSTANCE: TocflDatabase? = null

        fun getInstance(context: Context): TocflDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    TocflDatabase::class.java,
                    "tocfl_viet_progress.db"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
