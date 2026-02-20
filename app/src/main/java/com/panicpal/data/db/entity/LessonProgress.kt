package com.panicpal.data.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "lesson_progress")
data class LessonProgress(
    @PrimaryKey val lessonIndex: Int,
    val read: Boolean = false,
    val readAt: Long? = null
)
