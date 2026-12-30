package com.edupath.app.data.repository

import com.edupath.app.data.local.dao.ProgressDao
import com.edupath.app.data.local.entity.ProgressEntity
import com.edupath.app.domain.model.LearningProgress
import com.edupath.app.domain.repository.ProgressRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class ProgressRepositoryImpl(
    private val progressDao: ProgressDao,
) : ProgressRepository {

    override fun observeProgress(): Flow<List<LearningProgress>> =
        progressDao.observeAll().map { list ->
            list.map {
                LearningProgress(
                    lessonId = it.lessonId,
                    courseId = it.courseId,
                    completed = it.completed,
                    lastOpenedAt = it.lastOpenedAt,
                )
            }
        }

    override fun observeLessonProgress(lessonId: String): Flow<LearningProgress?> =
        progressDao.observeByLesson(lessonId).map { entity ->
            entity?.let {
                LearningProgress(
                    lessonId = it.lessonId,
                    courseId = it.courseId,
                    completed = it.completed,
                    lastOpenedAt = it.lastOpenedAt,
                )
            }
        }

    override suspend fun markCompleted(lessonId: String, courseId: String) {
        val existing = progressDao.getByLesson(lessonId)
        progressDao.upsert(
            ProgressEntity(
                lessonId = lessonId,
                courseId = courseId,
                completed = true,
                lastOpenedAt = System.currentTimeMillis(),
            )
        )
    }

    override suspend fun markOpened(lessonId: String, courseId: String) {
        val existing = progressDao.getByLesson(lessonId)
        progressDao.upsert(
            ProgressEntity(
                lessonId = lessonId,
                courseId = courseId,
                completed = existing?.completed ?: false,
                lastOpenedAt = System.currentTimeMillis(),
            )
        )
    }
}
