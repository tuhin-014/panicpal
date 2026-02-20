package com.panicpal.util

import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import com.panicpal.data.model.ShakeSensitivity
import kotlin.math.sqrt

class ShakeDetector(
    private val onShake: () -> Unit
) : SensorEventListener {
    private var sensitivity = ShakeSensitivity.MEDIUM
    private var lastShakeTime = 0L
    private var shakeCount = 0

    fun setSensitivity(s: ShakeSensitivity) { sensitivity = s }

    override fun onSensorChanged(event: SensorEvent?) {
        event ?: return
        val x = event.values[0]
        val y = event.values[1]
        val z = event.values[2]
        val acceleration = sqrt((x * x + y * y + z * z).toDouble()).toFloat() - SensorManager.GRAVITY_EARTH

        if (acceleration > sensitivity.threshold) {
            val now = System.currentTimeMillis()
            if (now - lastShakeTime < 500) {
                shakeCount++
                if (shakeCount >= 2) {
                    shakeCount = 0
                    lastShakeTime = now
                    onShake()
                }
            } else {
                shakeCount = 1
            }
            lastShakeTime = now
        }
    }

    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
}
