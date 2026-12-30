package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.School
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.content.CurriculumCatalog
import com.example.data.content.LessonContent
import com.example.data.content.QuestionBank
import com.example.data.db.SpacedRepetitionEntity
import com.example.model.MistakeType
import com.example.ui.components.CheckRow
import com.example.ui.components.EmptyStatePanel
import com.example.ui.components.SoftPillBadge
import com.example.ui.components.TopBarHeader
import com.example.ui.theme.LocalStudyColors
import com.example.ui.theme.MathMonoFontFamily

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun MistakeNotebookScreen(
    items: List<SpacedRepetitionEntity>,
    onStartReview: () -> Unit,
    onBack: () -> Unit,
) {
    BackHandler { onBack() }
    var filter by remember { mutableStateOf<MistakeType?>(null) }
    val filtered = items.filter { filter == null || it.mistakeType == filter?.name }
    val stageLabels = listOf("1. gün", "3. gün", "7. gün", "30. gün")

    Scaffold(
        topBar = { TopBarHeader("Yanlış Defteri", subtitle = "1-3-7-30 gün aralıklı tekrar", onBack = onBack) },
        containerColor = MaterialTheme.colorScheme.background,
    ) { innerPadding ->
        Box(Modifier.fillMaxSize().padding(innerPadding), contentAlignment = Alignment.TopCenter) {
            LazyColumn(
                modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                if (items.isNotEmpty()) {
                    item {
                        Button(
                            onClick = onStartReview,
                            modifier = Modifier.fillMaxWidth().height(50.dp),
                            shape = MaterialTheme.shapes.medium,
                        ) {
                            Icon(Icons.Rounded.PlayArrow, null)
                            Spacer(Modifier.width(6.dp))
                            Text("Tüm Kayıtlı Yanlışları Tekrar Çöz (${items.size})")
                        }
                    }
                    item {
                        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            FilterChip(selected = filter == null, onClick = { filter = null }, label = { Text("Tümü") })
                            MistakeType.entries.forEach { mt ->
                                FilterChip(selected = filter == mt, onClick = { filter = mt }, label = { Text(mt.label) })
                            }
                        }
                    }
                }

                if (filtered.isEmpty()) {
                    item {
                        EmptyStatePanel(
                            resId = R.drawable.img_empty_notebook,
                            title = "Tertemiz Defter!",
                            description = "Şimdilik tekrar bekleyen yanlış sorun yok. Soru çözdükçe yanlışların buraya otomatik kaydedilecek.",
                        )
                    }
                } else {
                    items(filtered, key = { it.questionId }) { item ->
                        val q = QuestionBank.getById(item.questionId)
                        if (q != null) {
                            val stageLabel = stageLabels.getOrElse(item.stage) { "Tekrar" }
                            val mtLabel = runCatching { MistakeType.valueOf(item.mistakeType).label }.getOrDefault("Tekrar")
                            Card(
                                modifier = Modifier.fillMaxWidth(),
                                shape = MaterialTheme.shapes.large,
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                            ) {
                                Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                        SoftPillBadge(mtLabel, MaterialTheme.colorScheme.errorContainer, MaterialTheme.colorScheme.error)
                                        SoftPillBadge("Aşama: $stageLabel", MaterialTheme.colorScheme.primaryContainer, MaterialTheme.colorScheme.onPrimaryContainer)
                                    }
                                    Text(q.prompt, style = MaterialTheme.typography.titleMedium)
                                    Text("Doğru cevap: ${q.verifiedAnswerText}", style = MaterialTheme.typography.bodySmall, color = LocalStudyColors.current.success, fontWeight = FontWeight.Bold)
                                    Text(q.simplerExplanation, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun FavoritesScreen(
    favoriteIds: Set<String>,
    onToggleFavorite: (String) -> Unit,
    onPracticeFavorites: () -> Unit,
    onBack: () -> Unit,
) {
    BackHandler { onBack() }
    val questions = favoriteIds.mapNotNull { QuestionBank.getById(it) }

    Scaffold(
        topBar = { TopBarHeader("Favori Sorularım", onBack = onBack) },
        containerColor = MaterialTheme.colorScheme.background,
    ) { innerPadding ->
        Box(Modifier.fillMaxSize().padding(innerPadding), contentAlignment = Alignment.TopCenter) {
            LazyColumn(
                modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                if (questions.isNotEmpty()) {
                    item {
                        Button(
                            onClick = onPracticeFavorites,
                            modifier = Modifier.fillMaxWidth().height(50.dp),
                            shape = MaterialTheme.shapes.medium,
                        ) {
                            Icon(Icons.Rounded.PlayArrow, null)
                            Spacer(Modifier.width(6.dp))
                            Text("Favorileri Tekrar Çöz (${questions.size})")
                        }
                    }
                }
                if (questions.isEmpty()) {
                    item {
                        EmptyStatePanel(
                            resId = R.drawable.img_empty_notebook,
                            title = "Henüz Favori Yok",
                            description = "Soru çözerken kalp simgesine dokunarak beğendiğin veya daha sonra tekrar bakmak istediğin soruları buraya kaydedebilirsin.",
                        )
                    }
                } else {
                    items(questions, key = { it.id }) { q ->
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = MaterialTheme.shapes.large,
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        ) {
                            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.SpaceBetween) {
                                    SoftPillBadge("Konu ${q.topicId} • ${q.difficulty.label}", MaterialTheme.colorScheme.primaryContainer, MaterialTheme.colorScheme.onPrimaryContainer)
                                    IconButton(onClick = { onToggleFavorite(q.id) }) {
                                        Icon(Icons.Rounded.Favorite, contentDescription = "Favoriden çıkar", tint = MaterialTheme.colorScheme.secondary)
                                    }
                                }
                                Text(q.prompt, style = MaterialTheme.typography.titleMedium)
                                Text("Doğru cevap: ${q.verifiedAnswerText}", style = MaterialTheme.typography.bodySmall, color = LocalStudyColors.current.success, fontWeight = FontWeight.Bold)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SummaryCardsScreen(
    onBack: () -> Unit,
) {
    BackHandler { onBack() }
    val readyTopics = CurriculumCatalog.readyTopics

    Scaffold(
        topBar = { TopBarHeader("Formül ve Özet Kartları", subtitle = "Konu 1–${readyTopics.size} tek bakışta", onBack = onBack) },
        containerColor = MaterialTheme.colorScheme.background,
    ) { innerPadding ->
        Box(Modifier.fillMaxSize().padding(innerPadding), contentAlignment = Alignment.TopCenter) {
            LazyColumn(
                modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                items(readyTopics, key = { it.id }) { topic ->
                    val card = LessonContent.lessonFor(topic.id)?.summaryCard ?: return@items
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = MaterialTheme.shapes.extraLarge,
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)),
                    ) {
                        Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Icon(Icons.Rounded.School, null, tint = MaterialTheme.colorScheme.primary)
                                Column {
                                    Text("Konu ${topic.id}: ${card.title}", style = MaterialTheme.typography.titleLarge)
                                    Text(card.subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                            HorizontalDivider()
                            card.goldenRules.forEach { rule -> CheckRow(rule, MaterialTheme.colorScheme.primary) }
                            card.formulas.forEach { (lhs, rhs) ->
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(MaterialTheme.colorScheme.surfaceContainerLow)
                                        .padding(horizontal = 12.dp, vertical = 9.dp),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                ) {
                                    Text(lhs, style = MaterialTheme.typography.titleSmall.copy(fontFamily = MathMonoFontFamily), color = MaterialTheme.colorScheme.primary)
                                    Text(rhs, style = MaterialTheme.typography.titleSmall.copy(fontFamily = MathMonoFontFamily), color = MaterialTheme.colorScheme.onSurface)
                                }
                            }
                            Text("İpucu: ${card.quickTip}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.secondary, fontWeight = FontWeight.SemiBold)
                        }
                    }
                }
                item {
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = "Pratik Zihin Kısayolları",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                }
                items(com.example.data.content.DailyTips.all) { tip ->
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = MaterialTheme.shapes.large,
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerLow),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    ) {
                        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(tip.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                            Text(tip.body, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface)
                            Text(
                                text = tip.example,
                                style = MaterialTheme.typography.labelLarge.copy(fontFamily = MathMonoFontFamily),
                                color = MaterialTheme.colorScheme.secondary,
                            )
                        }
                    }
                }
            }
        }
    }
}
