package com.panicpal.ui.screens.breathing

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectHorizontalDragGestures
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.panicpal.data.db.entity.BreathingSession
import com.panicpal.data.model.BreathingPattern
import com.panicpal.data.model.BreathingPhase
import com.panicpal.data.model.HapticLevel
import com.panicpal.ui.theme.DeepTeal
import com.panicpal.ui.theme.SoftLavender
import com.panicpal.util.HapticManager
import com.panicpal.viewmodel.PanicPalViewModel
import kotlinx.coroutines.delay

@Composable
fun BreathingScreen(
    viewModel: PanicPalViewModel,
    hapticManager: HapticManager,
    onEnd: (showLog: Boolean) -> Unit,
    onBack: () -> Unit
) {
    val settings by viewModel.settings.collectAsState()
    var currentPattern by remember { mutableStateOf(BreathingPattern.valueOf(settings.defaultPattern)) }
    var phase by remember { mutableStateOf(BreathingPhase.IDLE) }
    var secondsInPhase by remember { mutableIntStateOf(0) }
    var totalElapsed by remember { mutableIntStateOf(0) }
    var isRunning by remember { mutableStateOf(true) }
    var showCompletion by remember { mutableStateOf(false) }
    val sessionDuration = settings.sessionDurationSec
    val hapticLevel = HapticLevel.valueOf(settings.hapticIntensity)

    // Breathing loop
    LaunchedEffect(isRunning, currentPattern) {
        if (!isRunning) return@LaunchedEffect
        phase = BreathingPhase.INHALE
        secondsInPhase = currentPattern.inhaleSeconds

        while (isRunning && totalElapsed < sessionDuration) {
            // Inhale
            phase = BreathingPhase.INHALE
            if (settings.hapticEnabled) hapticManager.inhaleVibration(currentPattern.inhaleSeconds * 1000L, hapticLevel)
            repeat(currentPattern.inhaleSeconds) {
                secondsInPhase = currentPattern.inhaleSeconds - it
                delay(1000)
                totalElapsed++
                if (totalElapsed >= sessionDuration) { isRunning = false; return@LaunchedEffect }
            }
            // Hold
            if (currentPattern.holdSeconds > 0) {
                phase = BreathingPhase.HOLD
                hapticManager.cancel()
                repeat(currentPattern.holdSeconds) {
                    secondsInPhase = currentPattern.holdSeconds - it
                    delay(1000)
                    totalElapsed++
                    if (totalElapsed >= sessionDuration) { isRunning = false; return@LaunchedEffect }
                }
            }
            // Exhale
            phase = BreathingPhase.EXHALE
            if (settings.hapticEnabled) hapticManager.exhaleVibration(currentPattern.exhaleSeconds * 1000L, hapticLevel)
            repeat(currentPattern.exhaleSeconds) {
                secondsInPhase = currentPattern.exhaleSeconds - it
                delay(1000)
                totalElapsed++
                if (totalElapsed >= sessionDuration) { isRunning = false; return@LaunchedEffect }
            }
            // Hold after exhale
            if (currentPattern.holdAfterExhaleSeconds > 0) {
                phase = BreathingPhase.HOLD_AFTER_EXHALE
                hapticManager.cancel()
                repeat(currentPattern.holdAfterExhaleSeconds) {
                    secondsInPhase = currentPattern.holdAfterExhaleSeconds - it
                    delay(1000)
                    totalElapsed++
                    if (totalElapsed >= sessionDuration) { isRunning = false; return@LaunchedEffect }
                }
            }
        }
        isRunning = false
        showCompletion = true
        hapticManager.cancel()
        viewModel.saveBreathingSession(BreathingSession(pattern = currentPattern.name, durationSeconds = totalElapsed, completed = true))
    }

    DisposableEffect(Unit) { onDispose { hapticManager.cancel() } }

    if (showCompletion) {
        CompletionScreen(onLog = { onEnd(true) }, onDismiss = { onEnd(false) })
        return
    }

    // Animation
    val targetScale = when (phase) {
        BreathingPhase.INHALE -> 1.4f
        BreathingPhase.HOLD, BreathingPhase.HOLD_AFTER_EXHALE -> if (phase == BreathingPhase.HOLD) 1.4f else 0.8f
        BreathingPhase.EXHALE -> 0.8f
        BreathingPhase.IDLE -> 1f
    }
    val animScale by animateFloatAsState(
        targetValue = targetScale,
        animationSpec = tween(
            durationMillis = when (phase) {
                BreathingPhase.INHALE -> currentPattern.inhaleSeconds * 1000
                BreathingPhase.EXHALE -> currentPattern.exhaleSeconds * 1000
                else -> 300
            },
            easing = EaseInOutSine
        ),
        label = "breathScale"
    )
    val bgColor by animateColorAsState(
        targetValue = when (phase) {
            BreathingPhase.INHALE -> DeepTeal.copy(alpha = 0.1f)
            BreathingPhase.HOLD, BreathingPhase.HOLD_AFTER_EXHALE -> SoftLavender.copy(alpha = 0.3f)
            BreathingPhase.EXHALE -> SoftLavender.copy(alpha = 0.15f)
            BreathingPhase.IDLE -> MaterialTheme.colorScheme.background
        }, label = "bg"
    )
    val phaseText = when (phase) {
        BreathingPhase.INHALE -> "Inhale"
        BreathingPhase.HOLD -> "Hold"
        BreathingPhase.EXHALE -> "Exhale"
        BreathingPhase.HOLD_AFTER_EXHALE -> "Hold"
        BreathingPhase.IDLE -> ""
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(bgColor)
            .pointerInput(Unit) {
                detectHorizontalDragGestures { _, dragAmount ->
                    if (kotlin.math.abs(dragAmount) > 50) {
                        val patterns = BreathingPattern.entries
                        val idx = patterns.indexOf(currentPattern)
                        currentPattern = if (dragAmount > 0) patterns[(idx - 1 + patterns.size) % patterns.size]
                        else patterns[(idx + 1) % patterns.size]
                        totalElapsed = 0
                    }
                }
            }
    ) {
        // Pattern name
        Text(
            currentPattern.displayName,
            modifier = Modifier.align(Alignment.TopCenter).padding(top = 60.dp),
            style = MaterialTheme.typography.titleMedium,
            color = DeepTeal.copy(alpha = 0.7f)
        )

        // Breathing circle
        Box(modifier = Modifier.align(Alignment.Center)) {
            Box(
                modifier = Modifier
                    .size(200.dp)
                    .scale(animScale)
                    .clip(CircleShape)
                    .background(Brush.radialGradient(listOf(DeepTeal, DeepTeal.copy(alpha = 0.6f)))),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(phaseText, color = MaterialTheme.colorScheme.onPrimary, style = MaterialTheme.typography.headlineMedium)
                    Text("$secondsInPhase", color = MaterialTheme.colorScheme.onPrimary.copy(alpha = 0.8f), fontSize = 40.sp)
                }
            }
        }

        // Time remaining
        val remaining = sessionDuration - totalElapsed
        Text(
            "${remaining / 60}:${"%02d".format(remaining % 60)} remaining",
            modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 100.dp),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)
        )

        // End session
        TextButton(
            onClick = {
                isRunning = false
                hapticManager.cancel()
                viewModel.saveBreathingSession(BreathingSession(pattern = currentPattern.name, durationSeconds = totalElapsed, completed = false))
                showCompletion = true
            },
            modifier = Modifier.align(Alignment.BottomEnd).padding(16.dp).navigationBarsPadding()
        ) {
            Text("End Session", color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f))
        }

        // Swipe hint
        Text(
            "← swipe to change pattern →",
            modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 60.dp),
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.3f)
        )
    }
}

@Composable
private fun CompletionScreen(onLog: () -> Unit, onDismiss: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("✨", fontSize = 64.sp)
        Spacer(Modifier.height(24.dp))
        Text("Great job.\nYou did it.", style = MaterialTheme.typography.headlineMedium, textAlign = TextAlign.Center, color = DeepTeal)
        Spacer(Modifier.height(32.dp))
        Button(
            onClick = onLog,
            colors = ButtonDefaults.buttonColors(containerColor = DeepTeal)
        ) { Text("Log in Journal") }
        Spacer(Modifier.height(12.dp))
        TextButton(onClick = onDismiss) { Text("Done") }
    }
}
