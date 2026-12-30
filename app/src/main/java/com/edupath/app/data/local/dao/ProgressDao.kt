package com.edupath.app.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.edupath.app.data.local.entity.ProgressEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ProgressDao {
    @Query("SELECT * FROM learning_progress ORDER BY lastOpenedAt DESC")
    fun observeAll(): Flow<List<ProgressEntity>>

    @Query("SELECT * FROM learning_progress WHERE lessonId = :lessonId LIMIT 1")
    fun observeByLesson(lessonId: String): Flow<ProgressEntity?>

    @Query("SELECT * FROM learning_progress WHERE lessonId = :lessonId LIMIT 1")
    suspend fun getByLesson(lessonId: String): ProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(progress: ProgressEntity)

    @Query("SELECT COUNT(*) FROM learning_progress WHERE completed = 1")
    fun observeCompletedCount(): Flow<Int>
}
