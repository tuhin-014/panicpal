package com.panicpal.data.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.UUID

@Entity(tableName = "breathing_sessions")
data class BreathingSession(
    @PrimaryKey val id: String = UUID.randomUUID().toString(),
    val pattern: String = "FOUR_SEVEN_EIGHT",
    val durationSeconds: Int = 0,
    val completed: Boolean = false,
    val completedAt: Long = System.currentTimeMillis()
)
