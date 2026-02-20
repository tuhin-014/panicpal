package com.panicpal.ui.screens.checkin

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
import com.panicpal.data.db.entity.DailyCheckIn
import com.panicpal.ui.theme.DeepTeal
import com.panicpal.viewmodel.PanicPalViewModel

private val anxietyEmojis = listOf("😌", "😊", "😐", "😟", "😰")
private val anxietyLabels = listOf("Calm", "Good", "Okay", "Anxious", "High")

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CheckInScreen(viewModel: PanicPalViewModel, onBack: () -> Unit) {
    var selected by remember { mutableIntStateOf(-1) }
    var note by remember { mutableStateOf("") }
    var saved by remember { mutableStateOf(false) }

    Scaffold(topBar = {
        TopAppBar(title = { Text("Daily Check-In") }, navigationIcon = {
            IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back") }
        })
    }) { padding ->
        Column(
            modifier = Modifier.fillMaxSize().padding(padding).padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            if (saved) {
                Text("✅", fontSize = 64.sp)
                Spacer(Modifier.height(16.dp))
                Text("Check-in saved!", style = MaterialTheme.typography.headlineSmall, color = DeepTeal)
                Spacer(Modifier.height(24.dp))
                Button(onClick = onBack, colors = ButtonDefaults.buttonColors(containerColor = DeepTeal)) { Text("Done") }
            } else {
                Text("How's your anxiety today?", style = MaterialTheme.typography.headlineSmall, color = DeepTeal, textAlign = TextAlign.Center)
                Spacer(Modifier.height(32.dp))

                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                    anxietyEmojis.forEachIndexed { i, emoji ->
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            FilterChip(
                                selected = selected == i,
                                onClick = { selected = i },
                                label = { Text(emoji, fontSize = 28.sp) },
                                modifier = Modifier.size(64.dp)
                            )
                            Spacer(Modifier.height(4.dp))
                            Text(anxietyLabels[i], style = MaterialTheme.typography.bodySmall)
                        }
                    }
                }

                Spacer(Modifier.height(24.dp))

                OutlinedTextField(
                    value = note, onValueChange = { note = it },
                    label = { Text("Quick note (optional)") },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true
                )

                Spacer(Modifier.height(24.dp))

                Button(
                    onClick = {
                        if (selected >= 0) {
                            viewModel.saveCheckIn(DailyCheckIn(anxietyLevel = selected + 1, note = note))
                            saved = true
                        }
                    },
                    modifier = Modifier.fillMaxWidth().height(56.dp),
                    enabled = selected >= 0,
                    colors = ButtonDefaults.buttonColors(containerColor = DeepTeal),
                    shape = RoundedCornerShape(12.dp)
                ) { Text("Save Check-In") }
            }
        }
    }
}
