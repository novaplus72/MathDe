package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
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
import com.example.model.Topic
import com.example.ui.DashboardUiState
import com.example.ui.components.CheckRow
import com.example.ui.components.SoftPillBadge
import com.example.ui.theme.LocalStudyColors

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RoadmapScreen(
    state: DashboardUiState,
    onOpenLesson: (Int) -> Unit,
    onStartTopicQuiz: (Int) -> Unit,
    onUnlockTopic: (Int) -> Unit,
    modifier: Modifier = Modifier,
) {
    val studyColors = LocalStudyColors.current
    var selectedUpcomingTopic by remember { mutableStateOf<Topic?>(null) }
    var selectedLockedReadyTopic by remember { mutableStateOf<Topic?>(null) }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter,
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 680.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item {
                Column {
                    Text(
                        text = "Konu Yol Haritası",
                        style = MaterialTheme.typography.headlineMedium,
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = "18 temel matematik konusu sırayla açılır. İlk 4 konu tüm dersleri ve 378 doğrulanmış sorusuyla hazır!",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }

            itemsIndexed(CurriculumCatalog.allTopics) { index, topic ->
                val prog = state.topicProgressMap[topic.id]
                val status = prog?.status ?: if (topic.id == 1) "AVAILABLE" else "LOCKED"
                val isUnlocked = status != "LOCKED" && topic.isContentReady
                val isCompleted = status == "COMPLETED"
                val needsRemediation = prog?.needsRemediation == true
                val questionCount = if (topic.isContentReady) QuestionBank.getByTopic(topic.id).size else 0

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.Top,
                ) {
                    // Left timeline node & connector
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier.width(42.dp),
                    ) {
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .clip(CircleShape)
                                .background(
                                    when {
                                        isCompleted -> studyColors.success
                                        needsRemediation -> studyColors.warning
                                        isUnlocked -> MaterialTheme.colorScheme.primary
                                        topic.isContentReady -> MaterialTheme.colorScheme.surfaceContainerHigh
                                        else -> MaterialTheme.colorScheme.surfaceVariant
                                    }
                                ),
                            contentAlignment = Alignment.Center,
                        ) {
                            when {
                                isCompleted -> Icon(Icons.Rounded.CheckCircle, null, tint = MaterialTheme.colorScheme.surface, modifier = Modifier.size(20.dp))
                                !isUnlocked -> Icon(Icons.Rounded.Lock, null, tint = MaterialTheme.colorScheme.onSurfaceVariant, modifier = Modifier.size(16.dp))
                                else -> Text(
                                    "${topic.id}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onPrimary,
                                    fontWeight = FontWeight.Bold,
                                )
                            }
                        }
                        if (index < CurriculumCatalog.allTopics.lastIndex) {
                            Box(
                                modifier = Modifier
                                    .width(2.5.dp)
                                    .height(if (topic.isContentReady) 118.dp else 56.dp)
                                    .background(
                                        if (isCompleted) studyColors.success.copy(alpha = 0.55f)
                                        else MaterialTheme.colorScheme.outlineVariant
                                    ),
                            )
                        }
                    }

                    Spacer(Modifier.width(10.dp))

                    // Card content
                    Card(
                        modifier = Modifier
                            .weight(1f)
                            .clip(MaterialTheme.shapes.large)
                            .clickable {
                                when {
                                    isUnlocked -> onOpenLesson(topic.id)
                                    topic.isContentReady -> selectedLockedReadyTopic = topic
                                    else -> selectedUpcomingTopic = topic
                                }
                            }
                            .testTag("topic_card_${topic.id}"),
                        shape = MaterialTheme.shapes.large,
                        colors = CardDefaults.cardColors(
                            containerColor = when {
                                isUnlocked -> MaterialTheme.colorScheme.surface
                                topic.isContentReady -> MaterialTheme.colorScheme.surfaceContainerLow
                                else -> MaterialTheme.colorScheme.surfaceContainerLow.copy(alpha = 0.7f)
                            }
                        ),
                        border = BorderStroke(
                            width = if (isUnlocked && !isCompleted) 1.5.dp else 1.dp,
                            color = when {
                                needsRemediation -> studyColors.warning
                                isCompleted -> studyColors.success.copy(alpha = 0.45f)
                                isUnlocked -> MaterialTheme.colorScheme.primary.copy(alpha = 0.45f)
                                else -> MaterialTheme.colorScheme.outlineVariant
                            },
                        ),
                    ) {
                        Column(modifier = Modifier.padding(14.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Text(
                                    text = "KONU ${topic.id}",
                                    style = MaterialTheme.typography.labelMedium,
                                    color = if (isUnlocked) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                                when {
                                    isCompleted -> SoftPillBadge("Tamamlandı • %${prog?.bestQuizScorePercent ?: 0}", studyColors.successContainer, studyColors.success)
                                    needsRemediation -> SoftPillBadge("Tekrar Önerilir", studyColors.warningContainer, studyColors.warning, icon = Icons.Rounded.Warning)
                                    isUnlocked -> SoftPillBadge(if (status == "IN_PROGRESS") "Çalışılıyor" else "Hazır", MaterialTheme.colorScheme.primaryContainer, MaterialTheme.colorScheme.onPrimaryContainer)
                                    topic.isContentReady -> SoftPillBadge("Kilitli", MaterialTheme.colorScheme.surfaceVariant, MaterialTheme.colorScheme.onSurfaceVariant, icon = Icons.Rounded.Lock)
                                    else -> SoftPillBadge("Yakında", MaterialTheme.colorScheme.surfaceVariant, MaterialTheme.colorScheme.onSurfaceVariant, icon = Icons.Rounded.Schedule)
                                }
                            }
                            Spacer(Modifier.height(6.dp))
                            Text(
                                text = topic.shortTitle,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = if (topic.isContentReady) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                            Text(
                                text = topic.description,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 2,
                            )
                            if (topic.isContentReady) {
                                Spacer(Modifier.height(8.dp))
                                Text(
                                    text = "${topic.subtopics.size} alt konu • $questionCount soru • ~${topic.estimatedMinutes} dk",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                                if (isUnlocked) {
                                    Spacer(Modifier.height(10.dp))
                                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                        Button(
                                            onClick = { onOpenLesson(topic.id) },
                                            modifier = Modifier.weight(1f).height(44.dp),
                                            shape = MaterialTheme.shapes.small,
                                            contentPadding = PaddingValues(horizontal = 10.dp),
                                        ) {
                                            Icon(Icons.Rounded.MenuBook, null, modifier = Modifier.size(16.dp))
                                            Spacer(Modifier.width(6.dp))
                                            Text(if (prog?.lessonCompleted == true) "Dersi Tekrarla" else "Derse Gir", style = MaterialTheme.typography.labelMedium)
                                        }
                                        OutlinedButton(
                                            onClick = { onStartTopicQuiz(topic.id) },
                                            modifier = Modifier.weight(1f).height(44.dp),
                                            shape = MaterialTheme.shapes.small,
                                            contentPadding = PaddingValues(horizontal = 10.dp),
                                        ) {
                                            Icon(Icons.Rounded.Quiz, null, modifier = Modifier.size(16.dp))
                                            Spacer(Modifier.width(6.dp))
                                            Text("Konu Testi", style = MaterialTheme.typography.labelMedium)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            item { Spacer(Modifier.height(16.dp)) }
        }
    }

    // Bottom sheet for locked but ready topics (2-4)
    selectedLockedReadyTopic?.let { topic ->
        ModalBottomSheet(
            onDismissRequest = { selectedLockedReadyTopic = null },
            sheetState = rememberModalBottomSheetState(),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                Text("Konu ${topic.id}: ${topic.shortTitle}", style = MaterialTheme.typography.headlineSmall)
                Text(
                    "Bu konu bir önceki konunun testinde %70 ve üzeri alınca otomatik açılır. İstersen kilidi şimdi de açabilirsin.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Row(horizontalArrangement = Arrangement.spacedBy(10.dp), modifier = Modifier.fillMaxWidth()) {
                    OutlinedButton(
                        onClick = {
                            onUnlockTopic(topic.id)
                            selectedLockedReadyTopic = null
                            onOpenLesson(topic.id)
                        },
                        modifier = Modifier.weight(1f).height(48.dp),
                    ) {
                        Text("Yine de Aç")
                    }
                    Button(
                        onClick = { selectedLockedReadyTopic = null },
                        modifier = Modifier.weight(1f).height(48.dp),
                    ) {
                        Text("Tamam")
                    }
                }
                Spacer(Modifier.height(20.dp))
            }
        }
    }

    // Bottom sheet for upcoming topics (5-18)
    selectedUpcomingTopic?.let { topic ->
        ModalBottomSheet(
            onDismissRequest = { selectedUpcomingTopic = null },
            sheetState = rememberModalBottomSheetState(),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                SoftPillBadge(
                    text = "Sıradaki İçerik Paketinde",
                    containerColor = MaterialTheme.colorScheme.secondaryContainer,
                    contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                    icon = Icons.Rounded.Schedule,
                )
                Text("Konu ${topic.id}: ${topic.shortTitle}", style = MaterialTheme.typography.headlineSmall)
                Text(topic.title, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                Spacer(Modifier.height(4.dp))
                Text("Bu konuda seni bekleyen başlıklar:", style = MaterialTheme.typography.titleSmall)
                topic.plannedSubtopicTitles.forEach { sub ->
                    CheckRow(text = sub, tint = MaterialTheme.colorScheme.primary)
                }
                Spacer(Modifier.height(8.dp))
                Text(
                    "Sen ilk 4 konuyu bitirdikçe sıradaki konular aynı kalitede ve en az 40 özgün soruyla eklenecek.",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
                Spacer(Modifier.height(16.dp))
            }
        }
    }
}
