package com.edupath.app.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.edupath.app.data.local.entity.BookmarkEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface BookmarkDao {
    @Query("SELECT lessonId FROM bookmarks")
    fun observeLessonIds(): Flow<List<String>>

    @Query("SELECT * FROM bookmarks WHERE lessonId = :lessonId LIMIT 1")
    suspend fun getByLesson(lessonId: String): BookmarkEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(bookmark: BookmarkEntity)

    @Query("DELETE FROM bookmarks WHERE lessonId = :lessonId")
    suspend fun delete(lessonId: String)
}
