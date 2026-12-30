package com.edupath.app.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.edupath.app.data.local.dao.BookmarkDao
import com.edupath.app.data.local.dao.CourseDao
import com.edupath.app.data.local.dao.LessonDao
import com.edupath.app.data.local.dao.ProgressDao
import com.edupath.app.data.local.entity.BookmarkEntity
import com.edupath.app.data.local.entity.CourseEntity
import com.edupath.app.data.local.entity.LessonEntity
import com.edupath.app.data.local.entity.ProgressEntity

@Database(
    entities = [
        CourseEntity::class,
        LessonEntity::class,
        ProgressEntity::class,
        BookmarkEntity::class,
    ],
    version = 1,
    exportSchema = false,
)
abstract class EduPathDatabase : RoomDatabase() {
    abstract fun courseDao(): CourseDao
    abstract fun lessonDao(): LessonDao
    abstract fun progressDao(): ProgressDao
    abstract fun bookmarkDao(): BookmarkDao

    companion object {
        fun build(context: Context): EduPathDatabase =
            Room.databaseBuilder(
                context.applicationContext,
                EduPathDatabase::class.java,
                "edupath.db",
            ).build()
    }
}
