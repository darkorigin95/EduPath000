package com.edupath.app.data.repository

import com.edupath.app.data.local.dao.LessonDao
import com.edupath.app.domain.model.Lesson
import com.edupath.app.domain.repository.LessonRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class LessonRepositoryImpl(
    private val lessonDao: LessonDao,
) : LessonRepository {

    override fun observeLessons(courseId: String): Flow<List<Lesson>> =
        lessonDao.observeByCourse(courseId).map { list ->
            list.map {
                Lesson(
                    id = it.id,
                    courseId = it.courseId,
                    title = it.title,
                    content = it.content,
                    orderIndex = it.orderIndex,
                )
            }
        }

    override suspend fun getLesson(lessonId: String): Lesson? =
        lessonDao.getById(lessonId)?.let {
            Lesson(
                id = it.id,
                courseId = it.courseId,
                title = it.title,
                content = it.content,
                orderIndex = it.orderIndex,
            )
        }
}
