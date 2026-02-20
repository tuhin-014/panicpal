package com.panicpal.data.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.UUID

@Entity(tableName = "daily_checkins")
data class DailyCheckIn(
    @PrimaryKey val id: String = UUID.randomUUID().toString(),
    val date: Long = System.currentTimeMillis(),
    val anxietyLevel: Int = 3, // 1-5
    val note: String = "",
    val createdAt: Long = System.currentTimeMillis()
)
