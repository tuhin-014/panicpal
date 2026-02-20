package com.panicpal.ui.screens.coldexposure

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.panicpal.data.model.HapticLevel
import com.panicpal.ui.theme.DeepTeal
import com.panicpal.ui.theme.SoftBlue
import com.panicpal.util.HapticManager
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ColdExposureScreen(hapticManager: HapticManager, onBack: () -> Unit) {
    var showInfo by remember { mutableStateOf(true) }
    var selectedDuration by remember { mutableIntStateOf(30) }
    var timeRemaining by remember { mutableIntStateOf(0) }
    var isRunning by remember { mutableStateOf(false) }
    var completed by remember { mutableStateOf(false) }

    val pulseAnim = rememberInfiniteTransition(label = "pulse")
    val pulseAlpha by pulseAnim.animateFloat(
        initialValue = 0.3f, targetValue = 0.8f,
        animationSpec = infiniteRepeatable(tween(2000), RepeatMode.Reverse), label = "alpha"
    )

    LaunchedEffect(isRunning) {
        if (!isRunning) return@LaunchedEffect
        while (timeRemaining > 0) {
            delay(1000)
            timeRemaining--
            if (timeRemaining % 5 == 0 && timeRemaining > 0) hapticManager.tick(HapticLevel.MEDIUM)
        }
        isRunning = false
        completed = true
    }

    Scaffold(topBar = {
        TopAppBar(title = { Text("🧊 Cold Exposure") }, navigationIcon = {
            IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back") }
        })
    }) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            if (completed) {
                Text("❄️", fontSize = 64.sp)
                Spacer(Modifier.height(16.dp))
                Text("Your body is calming down.\nThe dive reflex is working.", style = MaterialTheme.typography.headlineSmall, textAlign = TextAlign.Center, color = DeepTeal)
                Spacer(Modifier.height(24.dp))
                Button(onClick = onBack, colors = ButtonDefaults.buttonColors(containerColor = DeepTeal)) { Text("Done") }
            } else if (showInfo) {
                Text("🧊", fontSize = 64.sp)
                Spacer(Modifier.height(16.dp))
                Text("Cold Exposure", style = MaterialTheme.typography.headlineMedium, color = DeepTeal)
                Spacer(Modifier.height(16.dp))
                Card(
                    colors = CardDefaults.cardColors(containerColor = SoftBlue.copy(alpha = 0.2f)),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Text(
                        "Hold ice, cold water, or splash cold water on your face. This triggers your dive reflex and physically slows your heart rate.",
                        modifier = Modifier.padding(16.dp),
                        style = MaterialTheme.typography.bodyLarge,
                        textAlign = TextAlign.Center
                    )
                }
                Spacer(Modifier.height(12.dp))
                Text(
                    "Mammalian dive reflex — vagal nerve activation\n(Porges, 2011; Kox et al., 2014)",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f),
                    textAlign = TextAlign.Center
                )
                Spacer(Modifier.height(24.dp))
                Text("Duration:", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                    listOf(15, 30, 60).forEach { d ->
                        FilterChip(
                            selected = selectedDuration == d,
                            onClick = { selectedDuration = d },
                            label = { Text("${d}s") }
                        )
                    }
                }
                Spacer(Modifier.height(24.dp))
                Button(
                    onClick = { showInfo = false; timeRemaining = selectedDuration; isRunning = true },
                    colors = ButtonDefaults.buttonColors(containerColor = DeepTeal)
                ) { Text("Start Timer") }
            } else {
                // Timer running
                Box(
                    modifier = Modifier.size(200.dp).alpha(pulseAlpha).background(SoftBlue.copy(alpha = 0.3f), RoundedCornerShape(100.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Text("$timeRemaining", fontSize = 64.sp, color = DeepTeal)
                }
                Spacer(Modifier.height(16.dp))
                Text("Hold the cold...", style = MaterialTheme.typography.titleMedium, color = DeepTeal)
            }
        }
    }
}
