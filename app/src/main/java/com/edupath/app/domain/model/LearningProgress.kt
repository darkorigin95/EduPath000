package com.edupath.app.domain.model

data class LearningProgress(
    val lessonId: String,
    val courseId: String,
    val completed: Boolean,
    val lastOpenedAt: Long,
)
