package com.panicpal.util

import android.content.Context
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import android.os.VibratorManager
import com.panicpal.data.model.HapticLevel

class HapticManager(context: Context) {
    private val vibrator: Vibrator = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
        val vm = context.getSystemService(Context.VIBRATOR_MANAGER_SERVICE) as VibratorManager
        vm.defaultVibrator
    } else {
        @Suppress("DEPRECATION")
        context.getSystemService(Context.VIBRATOR_SERVICE) as Vibrator
    }

    private fun amplitudeFor(level: HapticLevel): Int = when (level) {
        HapticLevel.LIGHT -> 60
        HapticLevel.MEDIUM -> 130
        HapticLevel.STRONG -> 220
    }

    fun inhaleVibration(durationMs: Long, level: HapticLevel) {
        val effect = VibrationEffect.createOneShot(durationMs, amplitudeFor(level))
        vibrator.vibrate(effect)
    }

    fun exhaleVibration(durationMs: Long, level: HapticLevel) {
        val pulseCount = (durationMs / 200).toInt().coerceAtLeast(3)
        val timings = LongArray(pulseCount * 2) { if (it % 2 == 0) 80L else 120L }
        val amplitudes = IntArray(pulseCount * 2) { if (it % 2 == 0) amplitudeFor(level) else 0 }
        val effect = VibrationEffect.createWaveform(timings, amplitudes, -1)
        vibrator.vibrate(effect)
    }

    fun tick(level: HapticLevel) {
        val effect = VibrationEffect.createOneShot(50, amplitudeFor(level))
        vibrator.vibrate(effect)
    }

    fun doubleBuzz() {
        val timings = longArrayOf(0, 100, 80, 100)
        val amplitudes = intArrayOf(0, 180, 0, 180)
        vibrator.vibrate(VibrationEffect.createWaveform(timings, amplitudes, -1))
    }

    fun cancel() {
        vibrator.cancel()
    }
}
