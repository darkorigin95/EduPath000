package com.edupath.app.domain.model

data class Lesson(
    val id: String,
    val courseId: String,
    val title: String,
    val content: String,
    val orderIndex: Int,
)
