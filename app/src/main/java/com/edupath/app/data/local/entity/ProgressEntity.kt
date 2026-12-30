package com.edupath.app.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "learning_progress")
data class ProgressEntity(
    @PrimaryKey val lessonId: String,
    val courseId: String,
    val completed: Boolean,
    val lastOpenedAt: Long,
)
