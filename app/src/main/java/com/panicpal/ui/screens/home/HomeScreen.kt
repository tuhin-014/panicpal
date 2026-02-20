package com.panicpal.ui.screens.home

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.panicpal.data.model.CompanionMessages
import com.panicpal.ui.components.CompanionMascot
import com.panicpal.ui.navigation.Routes
import com.panicpal.ui.theme.DeepTeal
import com.panicpal.ui.theme.WarmCoral
import com.panicpal.viewmodel.PanicPalViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(viewModel: PanicPalViewModel, onNavigate: (String) -> Unit) {
    val settings by viewModel.settings.collectAsState()
    val daysSince by viewModel.daysSinceLastAttack.collectAsState()
    val sessionCount by viewModel.completedSessionCount.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("PanicPal", color = DeepTeal) },
                actions = {
                    IconButton(onClick = { onNavigate(Routes.JOURNAL) }) {
                        Text("📓", fontSize = 22.sp)
                    }
                    IconButton(onClick = { onNavigate(Routes.SETTINGS) }) {
                        Icon(Icons.Default.Settings, "Settings")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Companion
            if (settings.companionEnabled) {
                CompanionMascot(daysSinceLastAttack = daysSince, sessionCount = sessionCount)
                Spacer(Modifier.height(16.dp))
            }

            // Main 4 buttons - big touch targets
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                QuickActionButton("🫁", "Breathe", Modifier.weight(1f)) { onNavigate(Routes.BREATHING) }
                QuickActionButton("🖐️", "Ground", Modifier.weight(1f)) { onNavigate(Routes.GROUNDING) }
            }
            Spacer(Modifier.height(12.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                QuickActionButton("🧊", "Cool Down", Modifier.weight(1f)) { onNavigate(Routes.COLD_EXPOSURE) }
                QuickActionButton("💬", "Reassure", Modifier.weight(1f)) { onNavigate(Routes.REASSURANCE) }
            }

            Spacer(Modifier.height(20.dp))

            // Secondary actions
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                SecondaryButton("🧘", "Body Scan", Modifier.weight(1f)) { onNavigate(Routes.BODY_SCAN) }
                SecondaryButton("📖", "Situations", Modifier.weight(1f)) { onNavigate(Routes.SITUATIONS) }
                SecondaryButton("📚", "Learn", Modifier.weight(1f)) { onNavigate(Routes.EDUCATION) }
            }

            Spacer(Modifier.height(24.dp))

            // Emergency bar
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                shape = RoundedCornerShape(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(8.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly
                ) {
                    TextButton(onClick = { onNavigate(Routes.EMERGENCY) }) {
                        Text("📞 Emergency Contact", style = MaterialTheme.typography.labelLarge)
                    }
                    Button(
                        onClick = { onNavigate(Routes.EMERGENCY) },
                        colors = ButtonDefaults.buttonColors(containerColor = WarmCoral)
                    ) {
                        Text("🚨 Call 911", style = MaterialTheme.typography.labelLarge)
                    }
                }
            }

            Spacer(Modifier.height(24.dp))
        }
    }
}

@Composable
private fun QuickActionButton(emoji: String, label: String, modifier: Modifier, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        modifier = modifier.height(100.dp),
        colors = CardDefaults.cardColors(containerColor = DeepTeal.copy(alpha = 0.1f)),
        shape = RoundedCornerShape(20.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(emoji, fontSize = 32.sp)
            Spacer(Modifier.height(4.dp))
            Text(label, style = MaterialTheme.typography.titleMedium, color = DeepTeal)
        }
    }
}

@Composable
private fun SecondaryButton(emoji: String, label: String, modifier: Modifier, onClick: () -> Unit) {
    Card(
        onClick = onClick,
        modifier = modifier.height(72.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
        shape = RoundedCornerShape(16.dp)
    ) {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(emoji, fontSize = 24.sp)
            Text(label, style = MaterialTheme.typography.bodySmall, textAlign = TextAlign.Center)
        }
    }
}
