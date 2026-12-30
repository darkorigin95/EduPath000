package com.edupath.app.domain.repository

import com.edupath.app.domain.model.Lesson
import kotlinx.coroutines.flow.Flow

interface LessonRepository {
    fun observeLessons(courseId: String): Flow<List<Lesson>>
    suspend fun getLesson(lessonId: String): Lesson?
}
