package com.panicpal.ui.screens.grounding

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.*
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

private val steps = listOf(
    "👀" to "Name 5 things you can SEE",
    "✋" to "Name 4 things you can TOUCH",
    "👂" to "Name 3 things you can HEAR",
    "👃" to "Name 2 things you can SMELL",
    "👅" to "Name 1 thing you can TASTE"
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GroundingScreen(hapticManager: HapticManager, onComplete: (showLog: Boolean) -> Unit, onBack: () -> Unit) {
    var step by remember { mutableIntStateOf(0) }
    var completed by remember { mutableStateOf(false) }

    if (completed) {
        Column(
            modifier = Modifier.fillMaxSize().background(SoftLavender.copy(alpha = 0.3f)).padding(32.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text("🌿", fontSize = 64.sp)
            Spacer(Modifier.height(24.dp))
            Text("You're grounded.\nYou're here.\nYou're safe.", style = MaterialTheme.typography.headlineMedium, textAlign = TextAlign.Center, color = DeepTeal)
            Spacer(Modifier.height(32.dp))
            Button(onClick = { onComplete(true) }, colors = ButtonDefaults.buttonColors(containerColor = DeepTeal)) { Text("Log in Journal") }
            Spacer(Modifier.height(12.dp))
            TextButton(onClick = { onComplete(false) }) { Text("Done") }
        }
        return
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(SoftLavender.copy(alpha = 0.2f))
            .clickable(interactionSource = remember { MutableInteractionSource() }, indication = null) {
                hapticManager.tick(HapticLevel.MEDIUM)
                if (step < steps.size - 1) step++ else completed = true
            }
    ) {
        IconButton(onClick = onBack, modifier = Modifier.statusBarsPadding().padding(8.dp)) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
        }

        AnimatedContent(
            targetState = step,
            modifier = Modifier.align(Alignment.Center).padding(32.dp),
            transitionSpec = { fadeIn() + slideInHorizontally { it } togetherWith fadeOut() + slideOutHorizontally { -it } },
            label = "grounding"
        ) { s ->
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(steps[s].first, fontSize = 80.sp)
                Spacer(Modifier.height(32.dp))
                Text(steps[s].second, style = MaterialTheme.typography.headlineMedium, textAlign = TextAlign.Center, color = DeepTeal)
                Spacer(Modifier.height(16.dp))
                Text("Tap anywhere to continue", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.4f))
            }
        }

        // Progress
        Text(
            "${step + 1} / ${steps.size}",
            modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 48.dp).navigationBarsPadding(),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.4f)
        )
    }
}
