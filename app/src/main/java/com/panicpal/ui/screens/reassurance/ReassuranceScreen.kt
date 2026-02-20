package com.panicpal.ui.screens.reassurance

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.panicpal.data.model.ReassuranceMessages
import com.panicpal.ui.theme.DeepTeal
import com.panicpal.ui.theme.SoftLavender
import com.panicpal.ui.theme.SoftBlue
import com.panicpal.viewmodel.PanicPalViewModel

private val bgColors = listOf(
    DeepTeal.copy(alpha = 0.08f),
    SoftLavender.copy(alpha = 0.3f),
    SoftBlue.copy(alpha = 0.15f)
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReassuranceScreen(viewModel: PanicPalViewModel, onBack: () -> Unit) {
    val favorites by viewModel.favoriteIndices.collectAsState()
    val pagerState = rememberPagerState(pageCount = { ReassuranceMessages.messages.size })

    Scaffold(topBar = {
        TopAppBar(title = { Text("💬 Reassurance") }, navigationIcon = {
            IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back") }
        })
    }) { padding ->
        Box(modifier = Modifier.fillMaxSize().padding(padding)) {
            HorizontalPager(state = pagerState, modifier = Modifier.fillMaxSize()) { page ->
                Box(
                    modifier = Modifier.fillMaxSize().background(bgColors[page % bgColors.size]).padding(32.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            ReassuranceMessages.messages[page],
                            style = MaterialTheme.typography.headlineSmall,
                            textAlign = TextAlign.Center,
                            color = DeepTeal
                        )
                        Spacer(Modifier.height(32.dp))
                        IconButton(onClick = { viewModel.toggleFavorite(page) }) {
                            Icon(
                                if (favorites.contains(page)) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                                "Favorite",
                                tint = if (favorites.contains(page)) Color(0xFFE91E63) else MaterialTheme.colorScheme.onBackground.copy(alpha = 0.4f),
                                modifier = Modifier.size(32.dp)
                            )
                        }
                    }
                }
            }

            // Page indicator
            Row(
                modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 32.dp).navigationBarsPadding(),
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    "${pagerState.currentPage + 1} / ${ReassuranceMessages.messages.size}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.4f)
                )
            }
        }
    }
}
