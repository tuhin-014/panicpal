package com.panicpal.ui.screens.journal

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.panicpal.data.db.entity.PanicEntry
import com.panicpal.ui.theme.DeepTeal
import com.panicpal.viewmodel.PanicPalViewModel

private val triggerOptions = listOf("Work", "Social", "Health worry", "Caffeine", "Poor sleep", "Driving", "Public place", "Night/bedtime", "News/media", "Unknown")
private val techniqueOptions = listOf("Breathing", "Grounding", "Cold exposure", "Reassurance cards", "Body scan", "Calling someone", "Situation guide", "Other")
private val durationOptions = listOf(5, 10, 15, 20, 30, 60)
private val intensityEmojis = listOf("😌", "🙂", "😐", "😕", "😟", "😰", "😨", "😱", "🤯", "💀")

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun LogEntryScreen(viewModel: PanicPalViewModel, onSaved: () -> Unit, onBack: () -> Unit) {
    var intensity by remember { mutableFloatStateOf(5f) }
    var durationIndex by remember { mutableIntStateOf(1) }
    var selectedTriggers by remember { mutableStateOf(setOf<String>()) }
    var selectedTechniques by remember { mutableStateOf(setOf<String>()) }
    var notes by remember { mutableStateOf("") }

    Scaffold(topBar = {
        TopAppBar(
            title = { Text("Log Entry") },
            navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back") } }
        )
    }) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(16.dp)
        ) {
            // Intensity
            Text("Intensity", style = MaterialTheme.typography.titleMedium)
            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(intensityEmojis[intensity.toInt() - 1], style = MaterialTheme.typography.headlineMedium)
                Spacer(Modifier.width(8.dp))
                Text("${intensity.toInt()}/10", style = MaterialTheme.typography.titleLarge)
            }
            Slider(
                value = intensity, onValueChange = { intensity = it },
                valueRange = 1f..10f, steps = 8,
                colors = SliderDefaults.colors(thumbColor = DeepTeal, activeTrackColor = DeepTeal)
            )

            Spacer(Modifier.height(16.dp))

            // Duration
            Text("Duration", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                durationOptions.forEachIndexed { i, d ->
                    FilterChip(
                        selected = durationIndex == i,
                        onClick = { durationIndex = i },
                        label = { Text(if (d >= 60) "60+ min" else "$d min") }
                    )
                }
            }

            Spacer(Modifier.height(16.dp))

            // Triggers
            Text("Triggers", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(8.dp))
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                triggerOptions.forEach { t ->
                    FilterChip(
                        selected = selectedTriggers.contains(t),
                        onClick = { selectedTriggers = if (selectedTriggers.contains(t)) selectedTriggers - t else selectedTriggers + t },
                        label = { Text(t) }
                    )
                }
            }

            Spacer(Modifier.height(16.dp))

            // What helped
            Text("What Helped", style = MaterialTheme.typography.titleMedium)
            Spacer(Modifier.height(8.dp))
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                techniqueOptions.forEach { t ->
                    FilterChip(
                        selected = selectedTechniques.contains(t),
                        onClick = { selectedTechniques = if (selectedTechniques.contains(t)) selectedTechniques - t else selectedTechniques + t },
                        label = { Text(t) }
                    )
                }
            }

            Spacer(Modifier.height(16.dp))

            // Notes
            OutlinedTextField(
                value = notes, onValueChange = { if (it.length <= 500) notes = it },
                label = { Text("Notes (optional)") },
                modifier = Modifier.fillMaxWidth().height(120.dp),
                supportingText = { Text("${notes.length}/500") }
            )

            Spacer(Modifier.height(24.dp))

            Button(
                onClick = {
                    viewModel.savePanicEntry(
                        PanicEntry(
                            intensity = intensity.toInt(),
                            durationMinutes = durationOptions[durationIndex],
                            triggerTags = selectedTriggers.joinToString(","),
                            techniquesUsed = selectedTechniques.joinToString(","),
                            notes = notes
                        )
                    )
                    onSaved()
                },
                modifier = Modifier.fillMaxWidth().height(56.dp),
                colors = ButtonDefaults.buttonColors(containerColor = DeepTeal),
                shape = RoundedCornerShape(12.dp)
            ) { Text("Save Entry", style = MaterialTheme.typography.titleMedium) }
        }
    }
}
