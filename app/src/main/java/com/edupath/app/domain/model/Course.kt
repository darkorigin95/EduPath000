package com.edupath.app.domain.model

data class Course(
    val id: String,
    val title: String,
    val subject: String,
    val description: String,
    val unitsCount: Int,
    val lessonsCount: Int,
)
