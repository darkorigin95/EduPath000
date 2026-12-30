package com.edupath.app

import android.content.Context
import com.edupath.app.data.local.EduPathDatabase
import com.edupath.app.data.local.preferences.PreferencesDataStore
import com.edupath.app.data.repository.BookmarkRepositoryImpl
import com.edupath.app.data.repository.CourseRepositoryImpl
import com.edupath.app.data.repository.LessonRepositoryImpl
import com.edupath.app.data.repository.ProgressRepositoryImpl
import com.edupath.app.domain.repository.BookmarkRepository
import com.edupath.app.domain.repository.CourseRepository
import com.edupath.app.domain.repository.LessonRepository
import com.edupath.app.domain.repository.ProgressRepository

class AppContainer(context: Context) {
    private val database: EduPathDatabase = EduPathDatabase.build(context)

    val preferencesDataStore: PreferencesDataStore = PreferencesDataStore(context)

    val courseRepository: CourseRepository = CourseRepositoryImpl(
        courseDao = database.courseDao(),
        lessonDao = database.lessonDao(),
    )

    val lessonRepository: LessonRepository = LessonRepositoryImpl(
        lessonDao = database.lessonDao(),
    )

    val progressRepository: ProgressRepository = ProgressRepositoryImpl(
        progressDao = database.progressDao(),
    )

    val bookmarkRepository: BookmarkRepository = BookmarkRepositoryImpl(
        bookmarkDao = database.bookmarkDao(),
    )
}
