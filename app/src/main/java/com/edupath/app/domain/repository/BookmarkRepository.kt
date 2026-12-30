package com.edupath.app.domain.repository

import kotlinx.coroutines.flow.Flow

interface BookmarkRepository {
    fun observeBookmarkedLessonIds(): Flow<Set<String>>
    suspend fun toggleBookmark(lessonId: String)
}
