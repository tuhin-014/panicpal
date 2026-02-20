package com.panicpal

import android.hardware.Sensor
import android.hardware.SensorManager
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.rememberNavController
import com.panicpal.data.model.AppTheme
import com.panicpal.data.model.ShakeSensitivity
import com.panicpal.ui.navigation.PanicPalNavGraph
import com.panicpal.ui.navigation.Routes
import com.panicpal.ui.theme.PanicPalTheme
import com.panicpal.util.HapticManager
import com.panicpal.util.ShakeDetector
import com.panicpal.viewmodel.PanicPalViewModel

class MainActivity : ComponentActivity() {
    private lateinit var hapticManager: HapticManager
    private lateinit var sensorManager: SensorManager
    private var shakeDetector: ShakeDetector? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        hapticManager = HapticManager(this)
        sensorManager = getSystemService(SENSOR_SERVICE) as SensorManager

        setContent {
            val viewModel: PanicPalViewModel = viewModel()
            val settings by viewModel.settings.collectAsState()
            val navController = rememberNavController()

            // Shake detector
            LaunchedEffect(settings.shakeSOSEnabled, settings.shakeSensitivity) {
                shakeDetector?.let {
                    sensorManager.unregisterListener(it)
                }
                if (settings.shakeSOSEnabled) {
                    shakeDetector = ShakeDetector {
                        hapticManager.doubleBuzz()
                        navController.navigate(Routes.BREATHING) {
                            launchSingleTop = true
                        }
                    }.also {
                        it.setSensitivity(ShakeSensitivity.valueOf(settings.shakeSensitivity))
                        sensorManager.registerListener(
                            it,
                            sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER),
                            SensorManager.SENSOR_DELAY_UI
                        )
                    }
                }
            }

            val startDest = if (settings.onboardingCompleted) {
                if (settings.autoStartBreathing) Routes.BREATHING else Routes.HOME
            } else Routes.ONBOARDING

            PanicPalTheme(appTheme = AppTheme.valueOf(settings.theme)) {
                Surface(modifier = Modifier.fillMaxSize()) {
                    PanicPalNavGraph(
                        navController = navController,
                        viewModel = viewModel,
                        hapticManager = hapticManager,
                        startDestination = startDest
                    )
                }
            }
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        shakeDetector?.let { sensorManager.unregisterListener(it) }
    }
}
