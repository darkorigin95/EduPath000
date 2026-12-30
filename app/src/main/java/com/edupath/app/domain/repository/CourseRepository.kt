package com.edupath.app.domain.repository

import com.edupath.app.domain.model.Course
import kotlinx.coroutines.flow.Flow

interface CourseRepository {
    fun observeCourses(): Flow<List<Course>>
    suspend fun seedIfEmpty()
}
