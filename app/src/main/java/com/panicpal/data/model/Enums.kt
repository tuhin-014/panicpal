package com.panicpal.data.model

enum class BreathingPattern(
    val displayName: String,
    val description: String,
    val inhaleSeconds: Int,
    val holdSeconds: Int,
    val exhaleSeconds: Int,
    val holdAfterExhaleSeconds: Int = 0
) {
    FOUR_SEVEN_EIGHT("4-7-8 Breathing", "Best for panic", 4, 7, 8),
    BOX_BREATHING("Box Breathing", "Navy SEAL technique", 4, 4, 4, 4),
    PHYSIOLOGICAL_SIGH("Physiological Sigh", "Stanford-validated fastest calm-down", 3, 0, 7),
    SIMPLE_CALM("Simple Calm", "Easiest for beginners", 4, 0, 6);

    val totalCycleSeconds: Int get() = inhaleSeconds + holdSeconds + exhaleSeconds + holdAfterExhaleSeconds
}

enum class AppTheme { LIGHT, DARK, SYSTEM }
enum class HapticLevel { LIGHT, MEDIUM, STRONG }
enum class ShakeSensitivity(val threshold: Float) {
    LOW(15f), MEDIUM(12f), HIGH(9f)
}

enum class BreathingPhase { INHALE, HOLD, EXHALE, HOLD_AFTER_EXHALE, IDLE }
