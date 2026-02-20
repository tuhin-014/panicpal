package com.panicpal.ui.screens.bodyscan

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.panicpal.data.model.HapticLevel
import com.panicpal.ui.theme.DeepTeal
import com.panicpal.ui.theme.SoftLavender
import com.panicpal.util.HapticManager
import kotlinx.coroutines.delay

data class MuscleGroup(val name: String, val emoji: String)

private val quickGroups = listOf(
    MuscleGroup("Legs", "🦵"), MuscleGroup("Torso", "🫁"), MuscleGroup("Arms", "💪"), MuscleGroup("Face", "😊")
)
private val fullGroups = listOf(
    MuscleGroup("Feet", "🦶"), MuscleGroup("Calves", "🦵"), MuscleGroup("Thighs", "🦵"),
    MuscleGroup("Stomach", "🫁"), MuscleGroup("Chest", "🫁"), MuscleGroup("Hands", "✋"),
    MuscleGroup("Arms", "💪"), MuscleGroup("Shoulders & Face", "😊")
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BodyScanScreen(hapticManager: HapticManager, onComplete: (showLog: Boolean) -> Unit, onBack: () -> Unit) {
    var isQuick by remember { mutableStateOf<Boolean?>(null) }
    var currentGroup by remember { mutableIntStateOf(0) }
    var phase by remember { mutableStateOf("") } // "tense", "release", "pause"
    var countdown by remember { mutableIntStateOf(0) }
    var isRunning by remember { mutableStateOf(false) }
    var completed by remember { mutableStateOf(false) }

    val groups = if (isQuick == true) quickGroups else fullGroups

    LaunchedEffect(isRunning) {
        if (!isRunning) return@LaunchedEffect
        for (i in groups.indices) {
            currentGroup = i
            // Tense
            phase = "tense"
            countdown = 5
            hapticManager.inhaleVibration(1000, HapticLevel.MEDIUM)
            repeat(5) { countdown = 5 - it; delay(1000) }
            // Release
            phase = "release"
            countdown = 5
            hapticManager.tick(HapticLevel.LIGHT)
            repeat(5) { countdown = 5 - it; delay(1000) }
            // Pause
            phase = "pause"
            countdown = 3
            repeat(3) { countdown = 3 - it; delay(1000) }
        }
        completed = true
        isRunning = false
    }

    if (completed) {
        Column(
            modifier = Modifier.fillMaxSize().background(SoftLavender.copy(alpha = 0.2f)).padding(32.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("🧘", fontSize = 64.sp)
            Spacer(Modifier.height(16.dp))
            Text("Your body is relaxed.\nCarry this feeling with you.", style = MaterialTheme.typography.headlineSmall, textAlign = TextAlign.Center, color = DeepTeal)
            Spacer(Modifier.height(32.dp))
            Button(onClick = { onComplete(true) }, colors = ButtonDefaults.buttonColors(containerColor = DeepTeal)) { Text("Log in Journal") }
            Spacer(Modifier.height(12.dp))
            TextButton(onClick = { onComplete(false) }) { Text("Done") }
        }
        return
    }

    if (isQuick == null) {
        // Selection screen
        Scaffold(topBar = {
            TopAppBar(title = { Text("🧘 Body Scan") }, navigationIcon = {
                IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back") }
            })
        }) { padding ->
            Column(
                modifier = Modifier.fillMaxSize().padding(padding).padding(24.dp),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Progressive Muscle Relaxation", style = MaterialTheme.typography.headlineSmall, color = DeepTeal, textAlign = TextAlign.Center)
                Spacer(Modifier.height(8.dp))
                Text("Tense and release each muscle group to melt away tension.", style = MaterialTheme.typography.bodyMedium, textAlign = TextAlign.Center, color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f))
                Spacer(Modifier.height(32.dp))
                Button(
                    onClick = { isQuick = true; isRunning = true },
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = DeepTeal),
                    shape = RoundedCornerShape(12.dp)
                ) { Text("Quick (3 min) — 4 groups") }
                Spacer(Modifier.height(12.dp))
                OutlinedButton(
                    onClick = { isQuick = false; isRunning = true },
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    shape = RoundedCornerShape(12.dp)
                ) { Text("Full (7 min) — 8 groups") }
            }
        }
        return
    }

    // Active scan
    Box(
        modifier = Modifier.fillMaxSize().background(SoftLavender.copy(alpha = 0.15f)),
        contentAlignment = Alignment.Center
    ) {
        IconButton(onClick = { isRunning = false; onBack() }, modifier = Modifier.align(Alignment.TopStart).statusBarsPadding().padding(8.dp)) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
        }

        Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.padding(32.dp)) {
            Text(groups[currentGroup].emoji, fontSize = 64.sp)
            Spacer(Modifier.height(16.dp))
            Text(groups[currentGroup].name.uppercase(), style = MaterialTheme.typography.headlineMedium, color = DeepTeal)
            Spacer(Modifier.height(24.dp))
            Text(
                when (phase) {
                    "tense" -> "Tense your ${groups[currentGroup].name}.\nHold for $countdown seconds..."
                    "release" -> "Release.\nFeel the tension melt away...\n$countdown"
                    "pause" -> "Rest...\n$countdown"
                    else -> ""
                },
                style = MaterialTheme.typography.titleLarge,
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.8f)
            )
            Spacer(Modifier.height(32.dp))
            Text("${currentGroup + 1} / ${groups.size}", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.4f))
        }
    }
}
