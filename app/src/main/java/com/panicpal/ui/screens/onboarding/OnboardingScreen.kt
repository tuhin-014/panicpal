package com.panicpal.ui.screens.onboarding

import androidx.compose.animation.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.panicpal.data.model.BreathingPattern
import com.panicpal.ui.theme.DeepTeal
import com.panicpal.ui.theme.SoftLavender
import com.panicpal.viewmodel.PanicPalViewModel
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OnboardingScreen(viewModel: PanicPalViewModel, onComplete: () -> Unit) {
    val pagerState = rememberPagerState(pageCount = { 3 })
    val scope = rememberCoroutineScope()
    var selectedPattern by remember { mutableStateOf(BreathingPattern.FOUR_SEVEN_EIGHT) }

    Column(
        modifier = Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background).statusBarsPadding()
    ) {
        HorizontalPager(state = pagerState, modifier = Modifier.weight(1f)) { page ->
            when (page) {
                0 -> OnboardingPage1()
                1 -> OnboardingPage2()
                2 -> OnboardingPage3(selectedPattern) { selectedPattern = it }
            }
        }

        // Dots
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            horizontalArrangement = Arrangement.Center
        ) {
            repeat(3) { i ->
                Box(
                    modifier = Modifier
                        .padding(4.dp)
                        .size(if (i == pagerState.currentPage) 10.dp else 8.dp)
                        .clip(CircleShape)
                        .background(if (i == pagerState.currentPage) DeepTeal else DeepTeal.copy(alpha = 0.3f))
                )
            }
        }

        // Buttons
        Row(
            modifier = Modifier.fillMaxWidth().padding(16.dp).navigationBarsPadding(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            if (pagerState.currentPage > 0) {
                TextButton(onClick = { scope.launch { pagerState.animateScrollToPage(pagerState.currentPage - 1) } }) {
                    Text("Back")
                }
            } else {
                Spacer(Modifier.width(1.dp))
            }

            if (pagerState.currentPage < 2) {
                Button(
                    onClick = { scope.launch { pagerState.animateScrollToPage(pagerState.currentPage + 1) } },
                    colors = ButtonDefaults.buttonColors(containerColor = DeepTeal)
                ) { Text("Next") }
            } else {
                Button(
                    onClick = {
                        viewModel.completeOnboarding(selectedPattern)
                        onComplete()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = DeepTeal)
                ) { Text("I Understand — Get Started") }
            }
        }
    }
}

@Composable
private fun OnboardingPage1() {
    Column(
        modifier = Modifier.fillMaxSize().padding(32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("🆘", style = MaterialTheme.typography.headlineLarge.copy(fontSize = MaterialTheme.typography.headlineLarge.fontSize * 2))
        Spacer(Modifier.height(24.dp))
        Text(
            "PanicPal is here\nwhen you need it most",
            style = MaterialTheme.typography.headlineMedium,
            textAlign = TextAlign.Center,
            color = DeepTeal
        )
        Spacer(Modifier.height(16.dp))
        Text(
            "Instant breathing exercises, grounding techniques, and reassurance — all in your pocket.",
            style = MaterialTheme.typography.bodyLarge,
            textAlign = TextAlign.Center,
            color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
        )
    }
}

@Composable
private fun OnboardingPage2() {
    Column(
        modifier = Modifier.fillMaxSize().padding(32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("📋", style = MaterialTheme.typography.headlineLarge.copy(fontSize = MaterialTheme.typography.headlineLarge.fontSize * 2))
        Spacer(Modifier.height(24.dp))
        Text("Important Notice", style = MaterialTheme.typography.headlineMedium, color = DeepTeal, textAlign = TextAlign.Center)
        Spacer(Modifier.height(16.dp))
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = SoftLavender.copy(alpha = 0.5f)),
            shape = RoundedCornerShape(16.dp)
        ) {
            Text(
                "PanicPal provides breathing exercises, grounding techniques, and educational content for general wellness. It is not a medical device and does not diagnose, treat, or cure any condition. If you are experiencing a medical emergency, call 911. Always consult a healthcare professional for mental health concerns.",
                modifier = Modifier.padding(20.dp),
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
        }
    }
}

@Composable
private fun OnboardingPage3(selected: BreathingPattern, onSelect: (BreathingPattern) -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize().padding(32.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("⚙️", style = MaterialTheme.typography.headlineLarge.copy(fontSize = MaterialTheme.typography.headlineLarge.fontSize * 2))
        Spacer(Modifier.height(24.dp))
        Text("Quick Setup", style = MaterialTheme.typography.headlineMedium, color = DeepTeal, textAlign = TextAlign.Center)
        Spacer(Modifier.height(8.dp))
        Text("All optional — you can change these anytime", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f))
        Spacer(Modifier.height(24.dp))

        Text("Default breathing pattern:", style = MaterialTheme.typography.titleMedium)
        Spacer(Modifier.height(12.dp))

        BreathingPattern.entries.forEach { pattern ->
            Card(
                onClick = { onSelect(pattern) },
                modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                colors = CardDefaults.cardColors(
                    containerColor = if (selected == pattern) DeepTeal.copy(alpha = 0.15f) else MaterialTheme.colorScheme.surface
                ),
                shape = RoundedCornerShape(12.dp)
            ) {
                Row(
                    modifier = Modifier.padding(16.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    RadioButton(selected = selected == pattern, onClick = { onSelect(pattern) })
                    Spacer(Modifier.width(12.dp))
                    Column {
                        Text(pattern.displayName, style = MaterialTheme.typography.titleMedium)
                        Text(pattern.description, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.6f))
                    }
                }
            }
        }
    }
}
