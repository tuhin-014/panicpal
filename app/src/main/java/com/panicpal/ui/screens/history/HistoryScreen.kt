package com.panicpal.ui.screens.history

import androidx.compose.foundation.background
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.panicpal.ui.theme.DeepTeal
import com.panicpal.ui.theme.SoftLavender
import com.panicpal.viewmodel.PanicPalViewModel
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistoryScreen(viewModel: PanicPalViewModel, onBack: () -> Unit) {
    val entries by viewModel.panicEntries.collectAsState()
    val checkIns by viewModel.checkIns.collectAsState()
    val daysSince by viewModel.daysSinceLastAttack.collectAsState()

    val weekEntries = viewModel.getWeekEntries()
    val monthEntries = viewModel.getMonthEntries()
    val topTriggers = viewModel.getTopTriggers(entries)
    val techniques = viewModel.getTechniqueEffectiveness(entries)
    val avgIntensity = if (entries.isNotEmpty()) entries.map { it.intensity }.average() else 0.0
    val avgDuration = if (entries.isNotEmpty()) entries.map { it.durationMinutes }.average() else 0.0

    Scaffold(topBar = {
        TopAppBar(title = { Text("📊 Patterns & Stats") }, navigationIcon = {
            IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back") }
        })
    }) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).verticalScroll(rememberScrollState()).padding(16.dp)
        ) {
            // Days since last attack
            if (daysSince >= 0) {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    colors = CardDefaults.cardColors(containerColor = DeepTeal.copy(alpha = 0.1f)),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Column(modifier = Modifier.padding(20.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("$daysSince", style = MaterialTheme.typography.headlineLarge, color = DeepTeal)
                        Text("days since last attack", style = MaterialTheme.typography.bodyMedium, color = DeepTeal)
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            // Attack counts
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                StatCard("This Week", "${weekEntries.size}", Modifier.weight(1f))
                StatCard("This Month", "${monthEntries.size}", Modifier.weight(1f))
                StatCard("All Time", "${entries.size}", Modifier.weight(1f))
            }

            Spacer(Modifier.height(16.dp))

            // Averages
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                StatCard("Avg Intensity", "%.1f".format(avgIntensity), Modifier.weight(1f))
                StatCard("Avg Duration", "%.0f min".format(avgDuration), Modifier.weight(1f))
            }

            Spacer(Modifier.height(16.dp))

            // Top triggers
            if (topTriggers.isNotEmpty()) {
                Text("Top Triggers", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(8.dp))
                topTriggers.forEach { (trigger, count) ->
                    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text(trigger, modifier = Modifier.weight(1f), style = MaterialTheme.typography.bodyMedium)
                        Box(
                            modifier = Modifier
                                .width((count * 40).coerceAtMost(200).dp)
                                .height(20.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(DeepTeal.copy(alpha = 0.3f))
                        )
                        Spacer(Modifier.width(8.dp))
                        Text("$count", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            // Techniques effectiveness
            if (techniques.isNotEmpty()) {
                Text("What Helps Most", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(8.dp))
                techniques.forEach { (tech, count) ->
                    Row(modifier = Modifier.fillMaxWidth().padding(vertical = 2.dp), verticalAlignment = Alignment.CenterVertically) {
                        Text(tech, modifier = Modifier.weight(1f), style = MaterialTheme.typography.bodyMedium)
                        Box(
                            modifier = Modifier
                                .width((count * 40).coerceAtMost(200).dp)
                                .height(20.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(SoftLavender)
                        )
                        Spacer(Modifier.width(8.dp))
                        Text("$count", style = MaterialTheme.typography.bodySmall)
                    }
                }
            }

            Spacer(Modifier.height(16.dp))

            // Check-in trend
            if (checkIns.isNotEmpty()) {
                Text("Anxiety Check-In Trend", style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(8.dp))
                val recent = checkIns.takeLast(14)
                Row(modifier = Modifier.fillMaxWidth().height(60.dp), verticalAlignment = Alignment.Bottom, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    recent.forEach { ci ->
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .fillMaxHeight(ci.anxietyLevel / 5f)
                                .clip(RoundedCornerShape(topStart = 4.dp, topEnd = 4.dp))
                                .background(DeepTeal.copy(alpha = 0.2f + ci.anxietyLevel * 0.16f))
                        )
                    }
                }
            }

            Spacer(Modifier.height(32.dp))
        }
    }
}

@Composable
private fun StatCard(label: String, value: String, modifier: Modifier) {
    Card(modifier = modifier, shape = RoundedCornerShape(12.dp), colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)) {
        Column(modifier = Modifier.padding(12.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            Text(value, style = MaterialTheme.typography.titleLarge, color = DeepTeal)
            Text(label, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f))
        }
    }
}
