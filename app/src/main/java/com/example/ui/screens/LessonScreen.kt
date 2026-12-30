package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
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
import com.example.data.content.LessonContent
import com.example.model.CheckQuestion
import com.example.model.WorkedExample
import com.example.ui.components.CheckRow
import com.example.ui.components.LessonVisualDiagram
import com.example.ui.components.SoftPillBadge
import com.example.ui.components.TopBarHeader
import com.example.ui.theme.LocalStudyColors
import com.example.ui.theme.MathMonoFontFamily

@Composable
fun LessonScreen(
    topicId: Int,
    completedChunkIds: Set<String>,
    onMarkChunkDone: (String) -> Unit,
    onLessonFinished: () -> Unit,
    onStartTopicQuiz: () -> Unit,
    onBack: () -> Unit,
) {
    BackHandler { onBack() }

    val topic = CurriculumCatalog.topicById(topicId)
    val lesson = LessonContent.lessonFor(topicId)
    val studyColors = LocalStudyColors.current

    if (topic == null || lesson == null) {
        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Text("Bu ders henüz hazırlanıyor.")
        }
        return
    }

    var dailyAnswerRevealed by remember { mutableStateOf(false) }
    val revealedExampleSteps = remember { mutableStateMapOf<Int, Int>() }
    var currentSection by remember { mutableIntStateOf(0) } // 0: All vertical scroll with clean section nav

    Scaffold(
        topBar = {
            TopBarHeader(
                title = "Konu $topicId: ${topic.shortTitle}",
                subtitle = "Sabırlı Ders Anlatımı",
                onBack = onBack,
            )
        },
        containerColor = MaterialTheme.colorScheme.background,
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            contentAlignment = Alignment.TopCenter,
        ) {
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 680.dp),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(18.dp),
            ) {
                // 1. Daily Life Hook
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = MaterialTheme.shapes.extraLarge,
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                    ) {
                        Column(modifier = Modifier.padding(18.dp)) {
                            SoftPillBadge(
                                text = "Günlük Hayattan Soru",
                                containerColor = MaterialTheme.colorScheme.primary,
                                contentColor = MaterialTheme.colorScheme.onPrimary,
                                icon = Icons.Rounded.Lightbulb,
                            )
                            Spacer(Modifier.height(10.dp))
                            Text(lesson.dailyLifeTitle, style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.onPrimaryContainer)
                            Spacer(Modifier.height(6.dp))
                            Text(lesson.dailyLifeQuestion, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onPrimaryContainer)
                            Spacer(Modifier.height(8.dp))
                            Text(lesson.dailyLifeHook, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.85f))
                            Spacer(Modifier.height(12.dp))
                            OutlinedButton(
                                onClick = { dailyAnswerRevealed = !dailyAnswerRevealed },
                                shape = MaterialTheme.shapes.small,
                                modifier = Modifier.testTag("daily_life_reveal_button"),
                            ) {
                                Icon(Icons.Rounded.Visibility, null, modifier = Modifier.size(16.dp))
                                Spacer(Modifier.width(6.dp))
                                Text(if (dailyAnswerRevealed) "Cevabı Gizle" else "Mantığını Gör")
                            }
                            AnimatedVisibility(visible = dailyAnswerRevealed) {
                                Surface(
                                    modifier = Modifier.padding(top = 12.dp).fillMaxWidth(),
                                    shape = MaterialTheme.shapes.medium,
                                    color = MaterialTheme.colorScheme.surface,
                                ) {
                                    Text(
                                        text = lesson.dailyLifeAnswer,
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = MaterialTheme.colorScheme.onSurface,
                                        modifier = Modifier.padding(14.dp),
                                    )
                                }
                            }
                        }
                    }
                }

                // 2. Bite-Sized Chunks + Diagrams + Immediate Check Questions
                lesson.chunks.forEachIndexed { idx, chunk ->
                    item(key = chunk.id) {
                        val isDone = chunk.id in completedChunkIds
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = MaterialTheme.shapes.large,
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(
                                1.dp,
                                if (isDone) studyColors.success.copy(alpha = 0.5f) else MaterialTheme.colorScheme.outlineVariant,
                            ),
                        ) {
                            Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    SoftPillBadge(
                                        text = "Parça ${idx + 1}/${lesson.chunks.size}",
                                        containerColor = MaterialTheme.colorScheme.secondaryContainer,
                                        contentColor = MaterialTheme.colorScheme.onSecondaryContainer,
                                    )
                                    if (isDone) {
                                        SoftPillBadge(
                                            text = "Tamamlandı",
                                            containerColor = studyColors.successContainer,
                                            contentColor = studyColors.success,
                                            icon = Icons.Rounded.CheckCircle,
                                        )
                                    }
                                }
                                Text(chunk.title, style = MaterialTheme.typography.headlineSmall, color = MaterialTheme.colorScheme.onSurface)
                                Text(chunk.explanation, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurface)

                                LessonVisualDiagram(type = chunk.visualType)

                                Surface(
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = MaterialTheme.shapes.medium,
                                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.45f),
                                ) {
                                    Row(
                                        modifier = Modifier.padding(12.dp),
                                        verticalAlignment = Alignment.CenterVertically,
                                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                                    ) {
                                        Icon(Icons.Rounded.AutoAwesome, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(18.dp))
                                        Text(
                                            text = chunk.keyPoint,
                                            style = MaterialTheme.typography.bodyMedium.copy(fontFamily = MathMonoFontFamily, fontWeight = FontWeight.SemiBold),
                                            color = MaterialTheme.colorScheme.onSurface,
                                        )
                                    }
                                }

                                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)
                                Text(
                                    text = "Hemen Kontrol Edelim",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.primary,
                                )
                                chunk.checkQuestions.forEachIndexed { qIdx, cq ->
                                    CheckQuestionCard(
                                        question = cq,
                                        onAnsweredCorrectly = {
                                            if (qIdx == chunk.checkQuestions.lastIndex) {
                                                onMarkChunkDone(chunk.id)
                                            }
                                        },
                                    )
                                }
                                if (!isDone) {
                                    OutlinedButton(
                                        onClick = { onMarkChunkDone(chunk.id) },
                                        modifier = Modifier.fillMaxWidth().height(48.dp),
                                        shape = MaterialTheme.shapes.small,
                                    ) {
                                        Icon(Icons.Rounded.CheckCircle, null, modifier = Modifier.size(18.dp))
                                        Spacer(Modifier.width(6.dp))
                                        Text("Bu Parçayı Anladım")
                                    }
                                }
                            }
                        }
                    }
                }

                // 3. 8 Worked Examples (Easy -> Advanced)
                item {
                    Text(
                        text = "Çözümlü Örnekler (Kolaydan İleriye)",
                        style = MaterialTheme.typography.headlineSmall,
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                }
                lesson.workedExamples.forEachIndexed { idx, ex ->
                    item(key = "ex_$idx") {
                        val shownSteps = revealedExampleSteps[idx] ?: 0
                        WorkedExampleCard(
                            example = ex,
                            shownSteps = shownSteps,
                            onShowNextStep = {
                                revealedExampleSteps[idx] = (shownSteps + 1).coerceAtMost(ex.steps.size)
                            },
                            onShowAll = {
                                revealedExampleSteps[idx] = ex.steps.size
                            },
                        )
                    }
                }

                // 4. Common Mistakes
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = MaterialTheme.shapes.large,
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.error.copy(alpha = 0.35f)),
                    ) {
                        Column(modifier = Modifier.padding(18.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Icon(Icons.Rounded.Warning, null, tint = MaterialTheme.colorScheme.error)
                                Text("Sık Yapılan Hatalar", style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.onSurface)
                            }
                            lesson.commonMistakes.forEach { m ->
                                Surface(
                                    modifier = Modifier.fillMaxWidth(),
                                    shape = MaterialTheme.shapes.medium,
                                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                                ) {
                                    Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                        Text(m.title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                                        Row(verticalAlignment = Alignment.Top, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                            Icon(Icons.Rounded.Cancel, null, tint = MaterialTheme.colorScheme.error, modifier = Modifier.size(16.dp).padding(top = 2.dp))
                                            Text("Yanlış: ${m.wrongWay}", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.error)
                                        }
                                        Row(verticalAlignment = Alignment.Top, horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                            Icon(Icons.Rounded.CheckCircle, null, tint = studyColors.success, modifier = Modifier.size(16.dp).padding(top = 2.dp))
                                            Text("Doğru: ${m.rightWay}", style = MaterialTheme.typography.bodySmall, color = studyColors.success)
                                        }
                                        Text(m.why, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                }
                            }
                        }
                    }
                }

                // 5. One-Page Summary Card
                item {
                    val card = lesson.summaryCard
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = MaterialTheme.shapes.extraLarge,
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceContainerHigh),
                        border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.4f)),
                    ) {
                        Column(modifier = Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                Icon(Icons.Rounded.School, null, tint = MaterialTheme.colorScheme.primary)
                                Column {
                                    Text(card.title, style = MaterialTheme.typography.titleLarge, color = MaterialTheme.colorScheme.onSurface)
                                    Text(card.subtitle, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                            HorizontalDivider()
                            card.goldenRules.forEach { rule ->
                                CheckRow(text = rule, tint = MaterialTheme.colorScheme.primary)
                            }
                            if (card.formulas.isNotEmpty()) {
                                Spacer(Modifier.height(4.dp))
                                card.formulas.forEach { (lhs, rhs) ->
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clip(RoundedCornerShape(10.dp))
                                            .background(MaterialTheme.colorScheme.surface)
                                            .padding(horizontal = 12.dp, vertical = 8.dp),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                    ) {
                                        Text(lhs, style = MaterialTheme.typography.titleSmall.copy(fontFamily = MathMonoFontFamily), color = MaterialTheme.colorScheme.primary)
                                        Text(rhs, style = MaterialTheme.typography.titleSmall.copy(fontFamily = MathMonoFontFamily), color = MaterialTheme.colorScheme.onSurface)
                                    }
                                }
                            }
                            Surface(
                                shape = MaterialTheme.shapes.medium,
                                color = MaterialTheme.colorScheme.secondaryContainer,
                                modifier = Modifier.fillMaxWidth(),
                            ) {
                                Text(
                                    text = "İpucu: ${card.quickTip}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                                    modifier = Modifier.padding(12.dp),
                                )
                            }
                        }
                    }
                }

                // 6. Finish Lesson & Start Quiz CTA
                item {
                    Button(
                        onClick = {
                            onLessonFinished()
                            onStartTopicQuiz()
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(54.dp)
                            .testTag("lesson_start_quiz_button"),
                        shape = MaterialTheme.shapes.medium,
                    ) {
                        Icon(Icons.Rounded.Quiz, null)
                        Spacer(Modifier.width(8.dp))
                        Text("Dersi Bitir ve Konu Testine Geç", style = MaterialTheme.typography.labelLarge)
                    }
                    Spacer(Modifier.height(24.dp))
                }
            }
        }
    }
}

@Composable
private fun CheckQuestionCard(
    question: CheckQuestion,
    onAnsweredCorrectly: () -> Unit,
) {
    var selected by remember { mutableStateOf<Int?>(null) }
    val studyColors = LocalStudyColors.current

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
    ) {
        Column(modifier = Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(question.prompt, style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
            question.options.forEachIndexed { idx, opt ->
                val isSelected = selected == idx
                val isRight = idx == question.correctIndex
                val bg = when {
                    selected == null -> MaterialTheme.colorScheme.surface
                    isRight -> studyColors.successContainer
                    isSelected -> MaterialTheme.colorScheme.errorContainer
                    else -> MaterialTheme.colorScheme.surface
                }
                Surface(
                    onClick = {
                        selected = idx
                        if (idx == question.correctIndex) onAnsweredCorrectly()
                    },
                    shape = RoundedCornerShape(10.dp),
                    color = bg,
                    border = BorderStroke(1.dp, if (isSelected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outlineVariant),
                    modifier = Modifier.fillMaxWidth().height(48.dp),
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Text(
                            text = "${'A' + idx})",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.width(26.dp),
                        )
                        Text(opt, style = MaterialTheme.typography.bodyMedium)
                    }
                }
            }
            AnimatedVisibility(visible = selected != null) {
                val ok = selected == question.correctIndex
                Text(
                    text = if (ok) question.feedbackCorrect else question.feedbackWrong,
                    style = MaterialTheme.typography.bodySmall,
                    color = if (ok) studyColors.success else MaterialTheme.colorScheme.error,
                    fontWeight = FontWeight.SemiBold,
                )
            }
        }
    }
}

@Composable
private fun WorkedExampleCard(
    example: WorkedExample,
    shownSteps: Int,
    onShowNextStep: () -> Unit,
    onShowAll: () -> Unit,
) {
    val studyColors = LocalStudyColors.current
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
    ) {
        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(example.title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                SoftPillBadge(
                    text = example.level.label,
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                )
            }
            Text(example.problem, style = MaterialTheme.typography.bodyLarge)
            for (i in 0 until shownSteps) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(
                        text = "${i + 1}. ${example.steps[i]}",
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    )
                }
            }
            if (shownSteps == example.steps.size) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = studyColors.successContainer,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(
                        text = "Cevap: ${example.answer}",
                        style = MaterialTheme.typography.titleSmall,
                        color = studyColors.success,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                    )
                }
            } else {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(onClick = onShowNextStep, modifier = Modifier.weight(1f).height(48.dp)) {
                        Text(if (shownSteps == 0) "İlk Adımı Göster" else "Sonraki Adım")
                    }
                    Surface(
                        onClick = onShowAll,
                        shape = RoundedCornerShape(50),
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f),
                        modifier = Modifier.height(48.dp),
                    ) {
                        Box(Modifier.padding(horizontal = 14.dp), contentAlignment = Alignment.Center) {
                            Text("Tümü", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onPrimaryContainer)
                        }
                    }
                }
            }
        }
    }
}
