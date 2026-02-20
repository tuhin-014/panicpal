package com.panicpal.data.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.UUID

@Entity(tableName = "panic_entries")
data class PanicEntry(
    @PrimaryKey val id: String = UUID.randomUUID().toString(),
    val timestamp: Long = System.currentTimeMillis(),
    val intensity: Int = 5,
    val durationMinutes: Int = 10,
    val triggerTags: String = "", // comma-separated
    val techniquesUsed: String = "", // comma-separated
    val notes: String = "",
    val createdAt: Long = System.currentTimeMillis()
)
