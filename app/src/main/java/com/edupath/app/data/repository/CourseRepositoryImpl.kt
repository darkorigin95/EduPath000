package com.edupath.app.data.repository

import com.edupath.app.data.local.dao.CourseDao
import com.edupath.app.data.local.dao.LessonDao
import com.edupath.app.data.local.entity.CourseEntity
import com.edupath.app.data.local.entity.LessonEntity
import com.edupath.app.domain.model.Course
import com.edupath.app.domain.repository.CourseRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class CourseRepositoryImpl(
    private val courseDao: CourseDao,
    private val lessonDao: LessonDao,
) : CourseRepository {

    override fun observeCourses(): Flow<List<Course>> =
        courseDao.observeAll().map { list ->
            list.map {
                Course(
                    id = it.id,
                    title = it.title,
                    subject = it.subject,
                    description = it.description,
                    unitsCount = it.unitsCount,
                    lessonsCount = it.lessonsCount,
                )
            }
        }

    override suspend fun seedIfEmpty() {
        if (courseDao.count() > 0) return
        seed()
    }

    suspend fun seed() {
        val courses = listOf(
            CourseEntity(
                id = "anthropology",
                title = "Anthropology",
                subject = "Social Science",
                description = "Introduction to human societies, culture, and evolution.",
                unitsCount = 2,
                lessonsCount = 2,
            ),
            CourseEntity(
                id = "biology",
                title = "Biology",
                subject = "Natural Science",
                description = "Cell structure, genetics, and living systems.",
                unitsCount = 1,
                lessonsCount = 2,
            ),
            CourseEntity(
                id = "english-skills-1",
                title = "English Skills I",
                subject = "Language",
                description = "Foundational reading, writing, and study skills.",
                unitsCount = 1,
                lessonsCount = 1,
            ),
        )
        courseDao.insertAll(courses)

        val lessons = listOf(
            LessonEntity(
                id = "anth-1",
                courseId = "anthropology",
                title = "What is Anthropology?",
                content = "Anthropology is the study of humanity across time and space. It examines culture, biology, language, and material remains.",
                orderIndex = 1,
            ),
            LessonEntity(
                id = "anth-2",
                courseId = "anthropology",
                title = "Culture and Society",
                content = "Culture is learned, shared, symbolic, and dynamic. Societies organize relationships through norms and institutions.",
                orderIndex = 2,
            ),
            LessonEntity(
                id = "bio-1",
                courseId = "biology",
                title = "The Cell",
                content = "The cell is the basic unit of life. Prokaryotic and eukaryotic cells differ in structure and complexity.",
                orderIndex = 1,
            ),
            LessonEntity(
                id = "bio-2",
                courseId = "biology",
                title = "Genetics Basics",
                content = "DNA carries hereditary information. Genes are segments of DNA that influence traits.",
                orderIndex = 2,
            ),
            LessonEntity(
                id = "eng-1",
                courseId = "english-skills-1",
                title = "Reading for Main Idea",
                content = "Identify the central point of a paragraph by looking for topic sentences and repeated key terms.",
                orderIndex = 1,
            ),
        )
        lessonDao.insertAll(lessons)
    }
}
