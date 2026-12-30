package com.edupath.app.data.repository

import com.edupath.app.data.local.dao.BookmarkDao
import com.edupath.app.data.local.entity.BookmarkEntity
import com.edupath.app.domain.repository.BookmarkRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class BookmarkRepositoryImpl(
    private val bookmarkDao: BookmarkDao,
) : BookmarkRepository {

    override fun observeBookmarkedLessonIds(): Flow<Set<String>> =
        bookmarkDao.observeLessonIds().map { it.toSet() }

    override suspend fun toggleBookmark(lessonId: String) {
        val existing = bookmarkDao.getByLesson(lessonId)
        if (existing == null) {
            bookmarkDao.insert(
                BookmarkEntity(
                    lessonId = lessonId,
                    createdAt = System.currentTimeMillis(),
                )
            )
        } else {
            bookmarkDao.delete(lessonId)
        }
    }
}
