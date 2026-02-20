package com.panicpal.ui.screens.settings

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.panicpal.data.model.*
import com.panicpal.ui.theme.DeepTeal
import com.panicpal.util.CheckInWorker
import com.panicpal.viewmodel.PanicPalViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(viewModel: PanicPalViewModel, onBack: () -> Unit, onNavigateToEmergency: () -> Unit) {
    val settings by viewModel.settings.collectAsState()
    val context = LocalContext.current
    var showClearDialog by remember { mutableStateOf(false) }
    var clearText by remember { mutableStateOf("") }

    Scaffold(topBar = {
        TopAppBar(title = { Text("⚙️ Settings") }, navigationIcon = {
            IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back") }
        })
    }) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(16.dp)
        ) {
            // Breathing
            SectionHeader("Breathing")
            SettingRow("Default Pattern") {
                var expanded by remember { mutableStateOf(false) }
                TextButton(onClick = { expanded = true }) {
                    Text(BreathingPattern.valueOf(settings.defaultPattern).displayName)
                }
                DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                    BreathingPattern.entries.forEach { p ->
                        DropdownMenuItem(
                            text = { Text(p.displayName) },
                            onClick = { viewModel.updateSettings(settings.copy(defaultPattern = p.name)); expanded = false }
                        )
                    }
                }
            }
            SettingRow("Session Duration") {
                var expanded by remember { mutableStateOf(false) }
                TextButton(onClick = { expanded = true }) {
                    Text("${settings.sessionDurationSec / 60} min")
                }
                DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                    listOf(180, 300, 600).forEach { s ->
                        DropdownMenuItem(
                            text = { Text("${s / 60} min") },
                            onClick = { viewModel.updateSettings(settings.copy(sessionDurationSec = s)); expanded = false }
                        )
                    }
                }
            }
            SwitchSetting("Auto-start on launch", settings.autoStartBreathing) {
                viewModel.updateSettings(settings.copy(autoStartBreathing = it))
            }

            Spacer(Modifier.height(16.dp))

            // Haptics
            SectionHeader("Haptics")
            SwitchSetting("Enable haptics", settings.hapticEnabled) {
                viewModel.updateSettings(settings.copy(hapticEnabled = it))
            }
            if (settings.hapticEnabled) {
                SettingRow("Intensity") {
                    var expanded by remember { mutableStateOf(false) }
                    TextButton(onClick = { expanded = true }) {
                        Text(HapticLevel.valueOf(settings.hapticIntensity).name.lowercase().replaceFirstChar { it.uppercase() })
                    }
                    DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                        HapticLevel.entries.forEach { l ->
                            DropdownMenuItem(
                                text = { Text(l.name.lowercase().replaceFirstChar { it.uppercase() }) },
                                onClick = { viewModel.updateSettings(settings.copy(hapticIntensity = l.name)); expanded = false }
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            // Shake to SOS
            SectionHeader("Shake to SOS")
            SwitchSetting("Enable Shake SOS", settings.shakeSOSEnabled) {
                viewModel.updateSettings(settings.copy(shakeSOSEnabled = it))
            }
            if (settings.shakeSOSEnabled) {
                SettingRow("Sensitivity") {
                    var expanded by remember { mutableStateOf(false) }
                    TextButton(onClick = { expanded = true }) {
                        Text(ShakeSensitivity.valueOf(settings.shakeSensitivity).name.lowercase().replaceFirstChar { it.uppercase() })
                    }
                    DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                        ShakeSensitivity.entries.forEach { s ->
                            DropdownMenuItem(
                                text = { Text(s.name.lowercase().replaceFirstChar { it.uppercase() }) },
                                onClick = { viewModel.updateSettings(settings.copy(shakeSensitivity = s.name)); expanded = false }
                            )
                        }
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            // Companion
            SectionHeader("Companion")
            SwitchSetting("Show Pal mascot", settings.companionEnabled) {
                viewModel.updateSettings(settings.copy(companionEnabled = it))
            }

            Spacer(Modifier.height(16.dp))

            // Daily Check-In
            SectionHeader("Daily Check-In")
            SwitchSetting("Enable reminder", settings.dailyCheckInEnabled) {
                viewModel.updateSettings(settings.copy(dailyCheckInEnabled = it))
                if (it) CheckInWorker.schedule(context) else CheckInWorker.cancel(context)
            }

            Spacer(Modifier.height(16.dp))

            // Appearance
            SectionHeader("Appearance")
            SettingRow("Theme") {
                var expanded by remember { mutableStateOf(false) }
                TextButton(onClick = { expanded = true }) {
                    Text(AppTheme.valueOf(settings.theme).name.lowercase().replaceFirstChar { it.uppercase() })
                }
                DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                    AppTheme.entries.forEach { t ->
                        DropdownMenuItem(
                            text = { Text(t.name.lowercase().replaceFirstChar { it.uppercase() }) },
                            onClick = { viewModel.updateSettings(settings.copy(theme = t.name)); expanded = false }
                        )
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            // Emergency Contacts
            SectionHeader("Emergency Contacts")
            TextButton(onClick = onNavigateToEmergency) { Text("Manage contacts →") }

            Spacer(Modifier.height(16.dp))

            // Data Management
            SectionHeader("Data Management")
            OutlinedButton(onClick = { showClearDialog = true }) { Text("Clear All Data", color = MaterialTheme.colorScheme.error) }

            Spacer(Modifier.height(16.dp))

            // About
            SectionHeader("About")
            Text("PanicPal v1.0.0", style = MaterialTheme.typography.bodyMedium)
            TextButton(onClick = {
                val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://tuhin-014.github.io/app-policies/panicpal/privacy-policy.html"))
                context.startActivity(intent)
            }) { Text("Privacy Policy") }
            TextButton(onClick = {
                val intent = Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:tuhin014@gmail.com"))
                context.startActivity(intent)
            }) { Text("Contact: tuhin014@gmail.com") }

            Spacer(Modifier.height(8.dp))
            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)) {
                Text(
                    "PanicPal provides breathing exercises, grounding techniques, and educational content for general wellness. It is not a medical device and does not diagnose, treat, or cure any condition.",
                    modifier = Modifier.padding(12.dp),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f)
                )
            }

            Spacer(Modifier.height(32.dp))
        }
    }

    if (showClearDialog) {
        AlertDialog(
            onDismissRequest = { showClearDialog = false; clearText = "" },
            title = { Text("Clear All Data?") },
            text = {
                Column {
                    Text("This will permanently delete all journal entries, check-ins, and settings. Type DELETE to confirm.")
                    Spacer(Modifier.height(8.dp))
                    OutlinedTextField(value = clearText, onValueChange = { clearText = it }, label = { Text("Type DELETE") })
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        if (clearText == "DELETE") {
                            viewModel.clearAllData()
                            showClearDialog = false; clearText = ""
                        }
                    },
                    enabled = clearText == "DELETE"
                ) { Text("Confirm", color = MaterialTheme.colorScheme.error) }
            },
            dismissButton = { TextButton(onClick = { showClearDialog = false; clearText = "" }) { Text("Cancel") } }
        )
    }
}

@Composable
private fun SectionHeader(title: String) {
    Text(title, style = MaterialTheme.typography.titleMedium, color = DeepTeal, modifier = Modifier.padding(vertical = 8.dp))
}

@Composable
private fun SettingRow(label: String, content: @Composable () -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, style = MaterialTheme.typography.bodyLarge)
        content()
    }
}

@Composable
private fun SwitchSetting(label: String, checked: Boolean, onCheckedChange: (Boolean) -> Unit) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(label, style = MaterialTheme.typography.bodyLarge)
        Switch(checked = checked, onCheckedChange = onCheckedChange)
    }
}
