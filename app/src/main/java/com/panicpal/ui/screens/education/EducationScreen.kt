package com.panicpal.ui.screens.education

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.outlined.Circle
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.panicpal.data.model.EducationContent
import com.panicpal.ui.theme.DeepTeal
import com.panicpal.viewmodel.PanicPalViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EducationScreen(viewModel: PanicPalViewModel, onBack: () -> Unit) {
    val lessons = EducationContent.lessons
    val progress by viewModel.lessonProgress.collectAsState()
    val readIndices = progress.filter { it.read }.map { it.lessonIndex }.toSet()
    val pagerState = rememberPagerState(pageCount = { lessons.size })

    LaunchedEffect(pagerState.currentPage) {
        viewModel.markLessonRead(pagerState.currentPage)
    }

    Scaffold(topBar = {
        TopAppBar(title = { Text("📚 Understanding Panic") }, navigationIcon = {
            IconButton(onClick = onBack) { Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back") }
        })
    }) { padding ->
        Column(modifier = Modifier.fillMaxSize().padding(padding)) {
            HorizontalPager(state = pagerState, modifier = Modifier.weight(1f)) { page ->
                Column(
                    modifier = Modifier.fillMaxSize().padding(24.dp).verticalScroll(rememberScrollState())
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            if (readIndices.contains(page)) Icons.Filled.CheckCircle else Icons.Outlined.Circle,
                            "Read status",
                            tint = if (readIndices.contains(page)) DeepTeal else MaterialTheme.colorScheme.onBackground.copy(alpha = 0.3f),
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(Modifier.width(8.dp))
                        Text("Lesson ${page + 1} of ${lessons.size}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f))
                    }
                    Spacer(Modifier.height(16.dp))
                    Text(lessons[page].title, style = MaterialTheme.typography.headlineSmall, color = DeepTeal)
                    Spacer(Modifier.height(16.dp))
                    Text(lessons[page].content, style = MaterialTheme.typography.bodyLarge, lineHeight = MaterialTheme.typography.bodyLarge.lineHeight)
                }
            }

            // Progress dots
            Row(
                modifier = Modifier.fillMaxWidth().padding(16.dp).navigationBarsPadding(),
                horizontalArrangement = Arrangement.Center
            ) {
                Text(
                    "${pagerState.currentPage + 1} / ${lessons.size}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.5f)
                )
            }
        }
    }
}
