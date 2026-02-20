package com.panicpal.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.panicpal.data.model.CompanionMessages
import com.panicpal.ui.theme.DeepTeal

@Composable
fun CompanionMascot(daysSinceLastAttack: Int, sessionCount: Int) {
    val breatheAnim = rememberInfiniteTransition(label = "breathe")
    val scale by breatheAnim.animateFloat(
        initialValue = 0.95f, targetValue = 1.05f,
        animationSpec = infiniteRepeatable(tween(3000, easing = EaseInOutSine), RepeatMode.Reverse),
        label = "scale"
    )

    val message = remember(daysSinceLastAttack, sessionCount) {
        val contextual = listOfNotNull(
            CompanionMessages.messageForDaysSinceAttack(daysSinceLastAttack),
            CompanionMessages.messageForSessionCount(sessionCount)
        )
        (contextual + CompanionMessages.defaultMessages).random()
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = DeepTeal.copy(alpha = 0.08f)),
        shape = RoundedCornerShape(20.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Pal mascot - teal circle with face
            Box(
                modifier = Modifier.size(48.dp).scale(scale).clip(CircleShape).background(DeepTeal),
                contentAlignment = Alignment.Center
            ) {
                Text("◕‿◕", color = MaterialTheme.colorScheme.onPrimary, fontSize = 14.sp)
            }
            Spacer(Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text("Pal", style = MaterialTheme.typography.labelLarge, color = DeepTeal)
                Text(message, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.8f))
            }
        }
    }
}
