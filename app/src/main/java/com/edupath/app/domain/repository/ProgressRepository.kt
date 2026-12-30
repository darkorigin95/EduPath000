package com.edupath.app.domain.repository

import com.edupath.app.domain.model.LearningProgress
import kotlinx.coroutines.flow.Flow

interface ProgressRepository {
    fun observeProgress(): Flow<List<LearningProgress>>
    fun observeLessonProgress(lessonId: String): Flow<LearningProgress?>
    suspend fun markCompleted(lessonId: String, courseId: String)
    suspend fun markOpened(lessonId: String, courseId: String)
}
