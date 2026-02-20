package com.panicpal.data.db.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_settings")
data class UserSettings(
    @PrimaryKey val id: Int = 1,
    val defaultPattern: String = "FOUR_SEVEN_EIGHT",
    val sessionDurationSec: Int = 300,
    val hapticEnabled: Boolean = true,
    val hapticIntensity: String = "MEDIUM",
    val soundEnabled: Boolean = false,
    val shakeSOSEnabled: Boolean = true,
    val shakeSensitivity: String = "MEDIUM",
    val companionEnabled: Boolean = true,
    val dailyCheckInEnabled: Boolean = false,
    val dailyCheckInHour: Int = 20,
    val dailyCheckInMinute: Int = 0,
    val theme: String = "SYSTEM",
    val onboardingCompleted: Boolean = false,
    val autoStartBreathing: Boolean = false
)
