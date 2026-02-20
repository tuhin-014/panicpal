package com.panicpal.data.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.util.UUID

@Entity(tableName = "favorite_reassurances")
data class FavoriteReassurance(
    @PrimaryKey val id: String = UUID.randomUUID().toString(),
    val messageIndex: Int,
    val favoritedAt: Long = System.currentTimeMillis()
)
