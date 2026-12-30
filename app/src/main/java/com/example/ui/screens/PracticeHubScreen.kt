package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.GridOn
import androidx.compose.material.icons.rounded.HistoryEdu
import androidx.compose.material.icons.rounded.Rule
import androidx.compose.material.icons.rounded.Science
import androidx.compose.material.icons.rounded.Shuffle
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material.icons.rounded.TrendingDown
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.content.CurriculumCatalog
import com.example.data.content.QuestionBank
import com.example.model.Difficulty
import com.example.model.PracticeSessionConfig
import com.example.ui.DashboardUiState
import com.example.ui.components.QuickActionTile
import com.example.ui.components.SectionHeader
import com.example.ui.components.SoftPillBadge
import com.example.ui.theme.LocalStudyColors

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PracticeHubScreen(
    state: DashboardUiState,
    onStartPractice: (PracticeSessionConfig) -> Unit,
    onOpenSpeedGame: () -> Unit,
    onOpenMultiplication: () -> Unit,
    onOpenMistakeNotebook: () -> Unit,
    onOpenFavorites: () -> Unit,
    onOpenMathLab: () -> Unit,
    onOpenTrueFalse: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val studyColors = LocalStudyColors.current
    var selectedDifficulty by remember { mutableStateOf<Difficulty?>(null) }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter,
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 680.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            item {
                Column {
                    Text("Pratik & Testler", style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.onBackground)
                    Text("Konu seç, karışık tekrar yap veya süreli karma test çöz.", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }

            // Difficulty filter chips
            item {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp),
                ) {
                    FilterChip(
                        selected = selectedDifficulty == null,
                        onClick = { selectedDifficulty = null },
                        label = { Text("Tümü") },
                    )
                    Difficulty.entries.forEach { diff ->
                        FilterChip(
                            selected = selectedDifficulty == diff,
                            onClick = { selectedDifficulty = diff },
                            label = { Text(diff.label) },
                        )
                    }
                }
            }

            // Mixed Review & Trial Exam Hero Row
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(MaterialTheme.shapes.large)
                            .clickable {
                                onStartPractice(
                                    PracticeSessionConfig.MixedReview(
                                        title = "Akıllı Karışık Tekrar",
                                        difficulty = selectedDifficulty,
                                        count = 15,
                                    )
                                )
                            }
                            .testTag("practice_mixed_card"),
                        shape = MaterialTheme.shapes.large,
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                    ) {
                        Row(
                            modifier = Modifier.padding(18.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(14.dp),
                        ) {
                            Icon(Icons.Rounded.Shuffle, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(34.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text("Akıllı Karışık Tekrar", style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.onPrimaryContainer)
                                Text("Zayıf olduğun konulardan daha sık soru getirir (15 soru).", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f))
                            }
                            Icon(Icons.AutoMirrored.Rounded.ArrowForward, null, tint = MaterialTheme.colorScheme.onPrimaryContainer)
                        }
                    }

                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        QuickActionTile(
                            title = "Genel Test",
                            subtitle = "30 soru • Süreli karma",
                            icon = Icons.Rounded.Timer,
                            tint = studyColors.success,
                            containerTint = studyColors.successContainer,
                            onClick = { onStartPractice(PracticeSessionConfig.TrialExam()) },
                            modifier = Modifier.weight(1f),
                            testTag = "practice_trial_exam",
                        )
                        QuickActionTile(
                            title = "Zayıf Konular",
                            subtitle = if (state.weakSubtopics.isEmpty()) "Karışık pekiştirme" else "${state.weakSubtopics.size} zayıf başlık",
                            icon = Icons.Rounded.TrendingDown,
                            tint = studyColors.warning,
                            containerTint = studyColors.warningContainer,
                            onClick = { onStartPractice(PracticeSessionConfig.WeakAreasPractice()) },
                            modifier = Modifier.weight(1f),
                            testTag = "practice_weak_areas",
                        )
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        QuickActionTile(
                            title = "Hızlı İşlem Oyunu",
                            subtitle = "60 sn tempo • Rekor: ${state.profile.speedGameBestScore}",
                            icon = Icons.Rounded.Bolt,
                            tint = MaterialTheme.colorScheme.secondary,
                            containerTint = MaterialTheme.colorScheme.secondaryContainer,
                            onClick = onOpenSpeedGame,
                            modifier = Modifier.weight(1f),
                            testTag = "practice_speed_game",
                        )
                        QuickActionTile(
                            title = "Çarpım Tablosu",
                            subtitle = "Tablo • Kart • Quiz",
                            icon = Icons.Rounded.GridOn,
                            tint = MaterialTheme.colorScheme.primary,
                            containerTint = MaterialTheme.colorScheme.primaryContainer,
                            onClick = onOpenMultiplication,
                            modifier = Modifier.weight(1f),
                            testTag = "practice_multiplication",
                        )
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        QuickActionTile(
                            title = "Matematik Atölyesi",
                            subtitle = "Canlı görsel deneyler",
                            icon = Icons.Rounded.Science,
                            tint = studyColors.indigo,
                            containerTint = studyColors.indigoContainer,
                            onClick = onOpenMathLab,
                            modifier = Modifier.weight(1f),
                            testTag = "practice_math_lab",
                        )
                        QuickActionTile(
                            title = "Doğru / Yanlış",
                            subtitle = "Hızlı kavram kontrolü",
                            icon = Icons.Rounded.Rule,
                            tint = studyColors.success,
                            containerTint = studyColors.successContainer,
                            onClick = onOpenTrueFalse,
                            modifier = Modifier.weight(1f),
                            testTag = "practice_true_false",
                        )
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        QuickActionTile(
                            title = "Yanlış Defteri",
                            subtitle = "${state.spacedRepetition.size} soru bekliyor",
                            icon = Icons.Rounded.HistoryEdu,
                            tint = MaterialTheme.colorScheme.error,
                            containerTint = MaterialTheme.colorScheme.errorContainer,
                            onClick = onOpenMistakeNotebook,
                            modifier = Modifier.weight(1f),
                        )
                        QuickActionTile(
                            title = "Favori Sorular",
                            subtitle = "${state.favoriteIds.size} soru kayıtlı",
                            icon = Icons.Rounded.Favorite,
                            tint = MaterialTheme.colorScheme.secondary,
                            containerTint = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f),
                            onClick = onOpenFavorites,
                            modifier = Modifier.weight(1f),
                        )
                    }
                }
            }

            // Subtopic picker for Topics 1-4
            item {
                Spacer(Modifier.height(4.dp))
                SectionHeader(
                    title = "Alt Konu Bazlı Soru Çöz",
                    subtitle = "Her alt konuda 42 özgün soru (${selectedDifficulty?.label ?: "Tüm seviyeler"})",
                )
            }

            items(CurriculumCatalog.readyTopics) { topic ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.large,
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text("Konu ${topic.id}: ${topic.shortTitle}", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            SoftPillBadge(
                                text = "${QuestionBank.getByTopic(topic.id).size} soru",
                                containerColor = MaterialTheme.colorScheme.surfaceContainerHigh,
                                contentColor = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                        topic.subtopics.forEach { sub ->
                            val count = QuestionBank.getBySubtopic(sub.id, selectedDifficulty).size
                            val acc = state.subtopicAccuracies.find { it.subtopicId == sub.id }
                            Surface(
                                onClick = {
                                    onStartPractice(
                                        PracticeSessionConfig.SubtopicPractice(
                                            topicId = topic.id,
                                            subtopicId = sub.id,
                                            title = sub.title,
                                            difficulty = selectedDifficulty,
                                        )
                                    )
                                },
                                shape = MaterialTheme.shapes.medium,
                                color = MaterialTheme.colorScheme.surfaceContainerLow,
                                modifier = Modifier.fillMaxWidth(),
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(sub.title, style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onSurface)
                                        Text(
                                            text = if (acc != null && acc.total > 0) "$count soru • Başarı: %${acc.accuracyPercent}" else "$count soru hazır",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                        )
                                    }
                                    Spacer(Modifier.width(8.dp))
                                    Icon(Icons.AutoMirrored.Rounded.ArrowForward, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp))
                                }
                            }
                        }
                    }
                }
            }
            item { Spacer(Modifier.height(16.dp)) }
        }
    }
}
