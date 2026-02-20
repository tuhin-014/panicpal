package com.panicpal.ui.screens.situations

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.panicpal.data.model.SituationGuides
import com.panicpal.ui.theme.DeepTeal

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SituationsScreen(
    onNavigateToBreathing: () -> Unit,
    onNavigateToGrounding: () -> Unit,
    onNavigateToColdExposure: () -> Unit,
    onBack: () -> Unit
) {
    var expandedIndex by remember { mutableIntStateOf(-1) }

    Scaffold(topBar = {
        TopAppBar(title = { Text("📖 Situation Guides") }, navigationIcon = {
            IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back") }
        })
    }) { padding ->
        LazyColumn(modifier = Modifier.fillMaxSize().padding(padding).padding(horizontal = 16.dp)) {
            items(SituationGuides.guides.indices.toList()) { index ->
                val guide = SituationGuides.guides[index]
                val expanded = expandedIndex == index

                Card(
                    onClick = { expandedIndex = if (expanded) -1 else index },
                    modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = if (expanded) DeepTeal.copy(alpha = 0.08f) else MaterialTheme.colorScheme.surface
                    )
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row {
                            Text(guide.emoji, fontSize = 28.sp)
                            Spacer(Modifier.width(12.dp))
                            Text(guide.title, style = MaterialTheme.typography.titleMedium, color = DeepTeal)
                        }

                        if (expanded) {
                            Spacer(Modifier.height(12.dp))
                            guide.steps.forEachIndexed { i, step ->
                                Text("${i + 1}. $step", style = MaterialTheme.typography.bodyLarge, modifier = Modifier.padding(vertical = 4.dp))
                            }
                            Spacer(Modifier.height(12.dp))
                            Text(
                                "\"${guide.affirmation}\"",
                                style = MaterialTheme.typography.bodyLarge,
                                fontStyle = FontStyle.Italic,
                                color = DeepTeal
                            )
                            Spacer(Modifier.height(12.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                AssistChip(onClick = onNavigateToBreathing, label = { Text("🫁 Breathe") })
                                AssistChip(onClick = onNavigateToGrounding, label = { Text("🖐️ Ground") })
                                AssistChip(onClick = onNavigateToColdExposure, label = { Text("🧊 Cool Down") })
                            }
                        }
                    }
                }
            }
            item { Spacer(Modifier.height(16.dp)) }
        }
    }
}
