package com.panicpal.ui.screens.journal

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.BarChart
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.panicpal.data.db.entity.PanicEntry
import com.panicpal.ui.theme.DeepTeal
import com.panicpal.viewmodel.PanicPalViewModel
import java.text.SimpleDateFormat
import java.util.*

private val sdf = SimpleDateFormat("MMM dd, yyyy 'at' h:mm a", Locale.getDefault())
private val intensityEmojis = mapOf(1 to "😌", 2 to "🙂", 3 to "😐", 4 to "😟", 5 to "😰", 6 to "😰", 7 to "😨", 8 to "😱", 9 to "😱", 10 to "🤯")

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun JournalScreen(
    viewModel: PanicPalViewModel,
    onNavigateToLog: () -> Unit,
    onNavigateToHistory: () -> Unit,
    onNavigateToCheckIn: () -> Unit,
    onBack: () -> Unit
) {
    val entries by viewModel.panicEntries.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("📓 Journal") },
                navigationIcon = { IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back") } },
                actions = {
                    IconButton(onClick = onNavigateToCheckIn) { Icon(Icons.Default.CheckCircle, "Check-In") }
                    IconButton(onClick = onNavigateToHistory) { Icon(Icons.Default.BarChart, "Stats") }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = onNavigateToLog, containerColor = DeepTeal) {
                Icon(Icons.Default.Add, "Add entry", tint = MaterialTheme.colorScheme.onPrimary)
            }
        }
    ) { padding ->
        if (entries.isEmpty()) {
            Box(modifier = Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("📓", style = MaterialTheme.typography.headlineLarge)
                    Spacer(Modifier.height(8.dp))
                    Text("No entries yet", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f))
                    Spacer(Modifier.height(4.dp))
                    Text("Entries are logged after breathing or grounding sessions", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.4f))
                }
            }
        } else {
            LazyColumn(modifier = Modifier.fillMaxSize().padding(padding).padding(horizontal = 16.dp)) {
                items(entries, key = { it.id }) { entry ->
                    EntryCard(entry, onDelete = { viewModel.deletePanicEntry(entry) })
                }
            }
        }
    }
}

@Composable
private fun EntryCard(entry: PanicEntry, onDelete: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.Top) {
            Column(modifier = Modifier.weight(1f)) {
                Text(sdf.format(Date(entry.timestamp)), style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f))
                Spacer(Modifier.height(4.dp))
                Text("${intensityEmojis[entry.intensity] ?: "😐"} Intensity: ${entry.intensity}/10  •  ${entry.durationMinutes} min", style = MaterialTheme.typography.titleMedium)
                if (entry.triggerTags.isNotBlank()) {
                    Spacer(Modifier.height(4.dp))
                    Text("Triggers: ${entry.triggerTags}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f))
                }
                if (entry.notes.isNotBlank()) {
                    Spacer(Modifier.height(4.dp))
                    Text(entry.notes, style = MaterialTheme.typography.bodyMedium, maxLines = 2)
                }
            }
            IconButton(onClick = onDelete) { Icon(Icons.Default.Delete, "Delete", tint = MaterialTheme.colorScheme.error.copy(alpha = 0.5f)) }
        }
    }
}
