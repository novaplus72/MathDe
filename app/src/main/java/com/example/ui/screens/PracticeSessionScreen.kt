package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Draw
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.FavoriteBorder
import androidx.compose.material.icons.rounded.Flag
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Psychology
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material.icons.rounded.Warning
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableLongStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.model.MistakeType
import com.example.model.PracticeSessionConfig
import com.example.model.Question
import com.example.ui.components.ScratchpadPanel
import com.example.ui.components.SoftPillBadge
import com.example.ui.components.TopBarHeader
import com.example.ui.theme.LocalStudyColors
import kotlinx.coroutines.delay
import java.util.Locale

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun PracticeSessionScreen(
    config: PracticeSessionConfig,
    questions: List<Question>,
    favoriteIds: Set<String>,
    onToggleFavorite: (String) -> Unit,
    onReportQuestion: (String, String, String) -> Unit,
    onRecordAttempt: (Question, Int, Boolean, Int, (Long) -> Unit) -> Unit,
    onSetMistakeType: (Long, String, MistakeType) -> Unit,
    onFinishTopicQuiz: (Int, Int) -> Unit,
    onFinishTrialExam: (Int, Int, Int, Int) -> Unit,
    onFinishPlacementTest: (Int) -> Unit,
    onOpenLessonForRemediation: (Int) -> Unit,
    onBack: () -> Unit,
) {
    BackHandler { onBack() }

    val studyColors = LocalStudyColors.current
    val isTrialExam = config is PracticeSessionConfig.TrialExam
    val isPlacement = config is PracticeSessionConfig.PlacementTest
    val sessionTitle = when (config) {
        is PracticeSessionConfig.SubtopicPractice -> config.title
        is PracticeSessionConfig.TopicQuiz -> config.title
        is PracticeSessionConfig.MixedReview -> config.title
        is PracticeSessionConfig.SpacedRepetition -> config.title
        is PracticeSessionConfig.FavoritesPractice -> config.title
        is PracticeSessionConfig.PlacementTest -> config.title
        is PracticeSessionConfig.TrialExam -> config.title
        is PracticeSessionConfig.WeakAreasPractice -> config.title
    }

    var currentIndex by remember { mutableIntStateOf(0) }
    val selectedAnswers = remember { mutableStateMapOf<Int, Int>() }
    val attemptIds = remember { mutableStateMapOf<Int, Long>() }
    val chosenMistakeTypes = remember { mutableStateMapOf<Int, MistakeType>() }
    var hintLevel by remember { mutableIntStateOf(0) }
    var showSimplerExplanation by remember { mutableStateOf(false) }
    var showScratchpad by remember { mutableStateOf(false) }
    var showReportDialog by remember { mutableStateOf(false) }
    var reportSentToast by remember { mutableStateOf(false) }
    var isFinished by remember { mutableStateOf(false) }

    var questionStartMillis by remember { mutableLongStateOf(System.currentTimeMillis()) }
    var examSecondsLeft by remember {
        mutableIntStateOf((config as? PracticeSessionConfig.TrialExam)?.durationSeconds ?: 0)
    }
    val examStartMillis = remember { System.currentTimeMillis() }

    // Timer for Trial Exam
    LaunchedEffect(isTrialExam, isFinished) {
        if (isTrialExam && !isFinished) {
            while (examSecondsLeft > 0) {
                delay(1000)
                examSecondsLeft--
            }
            if (!isFinished) {
                isFinished = true
                val correct = questions.indices.count { selectedAnswers[it] == questions[it].correctIndex }
                val wrong = questions.indices.count { selectedAnswers[it] != null && selectedAnswers[it] != questions[it].correctIndex }
                val blank = questions.size - correct - wrong
                val elapsed = ((System.currentTimeMillis() - examStartMillis) / 1000L).toInt().coerceAtLeast(1)
                onFinishTrialExam(correct, wrong, blank, elapsed)
            }
        }
    }

    if (isFinished) {
        val correct = questions.indices.count { selectedAnswers[it] == questions[it].correctIndex }
        val wrong = questions.indices.count { selectedAnswers[it] != null && selectedAnswers[it] != questions[it].correctIndex }
        val blank = questions.size - correct - wrong
        val percent = if (questions.isEmpty()) 0 else (correct * 100) / questions.size
        val net = correct - (wrong / 4f)

        SessionSummaryView(
            title = sessionTitle,
            isTrialExam = isTrialExam,
            isPlacement = isPlacement,
            topicQuizTopicId = (config as? PracticeSessionConfig.TopicQuiz)?.topicId,
            correct = correct,
            wrong = wrong,
            blank = blank,
            percent = percent,
            net = net,
            onOpenLesson = onOpenLessonForRemediation,
            onFinishPlacement = { onFinishPlacementTest(percent) },
            onDone = onBack,
        )
        return
    }

    val currentQ = questions.getOrNull(currentIndex) ?: run {
        onBack()
        return
    }
    val selectedOption = selectedAnswers[currentIndex]
    val isAnswered = selectedOption != null
    val isCorrect = selectedOption == currentQ.correctIndex
    val isFav = currentQ.id in favoriteIds

    Scaffold(
        topBar = {
            TopBarHeader(
                title = sessionTitle,
                subtitle = "Soru ${currentIndex + 1} / ${questions.size}",
                onBack = onBack,
                actions = {
                    if (isTrialExam) {
                        val mm = examSecondsLeft / 60
                        val ss = examSecondsLeft % 60
                        SoftPillBadge(
                            text = String.format(Locale.getDefault(), "%02d:%02d", mm, ss),
                            containerColor = if (examSecondsLeft < 180) MaterialTheme.colorScheme.errorContainer else MaterialTheme.colorScheme.primaryContainer,
                            contentColor = if (examSecondsLeft < 180) MaterialTheme.colorScheme.error else MaterialTheme.colorScheme.onPrimaryContainer,
                            icon = Icons.Rounded.Timer,
                        )
                    }
                    IconButton(
                        onClick = { showScratchpad = !showScratchpad },
                        modifier = Modifier.testTag("toggle_scratchpad_button"),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Draw,
                            contentDescription = "Karalama alanı",
                            tint = if (showScratchpad) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onBackground,
                        )
                    }
                    if (!isPlacement) {
                        IconButton(
                            onClick = { onToggleFavorite(currentQ.id) },
                            modifier = Modifier.testTag("toggle_favorite_button"),
                        ) {
                            Icon(
                                imageVector = if (isFav) Icons.Rounded.Favorite else Icons.Rounded.FavoriteBorder,
                                contentDescription = "Favorilere ekle",
                                tint = if (isFav) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                        IconButton(
                            onClick = { showReportDialog = true },
                            modifier = Modifier.testTag("report_question_button"),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Flag,
                                contentDescription = "Hatalı soru bildir",
                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                            )
                        }
                    }
                },
            )
        },
        containerColor = MaterialTheme.colorScheme.background,
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .widthIn(max = 680.dp)
                    .align(Alignment.TopCenter),
            ) {
                LinearProgressIndicator(
                    progress = { (currentIndex + 1).toFloat() / questions.size.coerceAtLeast(1) },
                    modifier = Modifier.fillMaxWidth().height(4.dp),
                    color = MaterialTheme.colorScheme.primary,
                    trackColor = MaterialTheme.colorScheme.surfaceVariant,
                )

                Column(
                    modifier = Modifier
                        .weight(1f)
                        .verticalScroll(rememberScrollState())
                        .padding(horizontal = 16.dp, vertical = 14.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    // Metadata row
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        SoftPillBadge(
                            text = currentQ.difficulty.label,
                            containerColor = MaterialTheme.colorScheme.primaryContainer,
                            contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                        )
                        if (reportSentToast) {
                            Text("Bildirimin kaydedildi, teşekkürler!", style = MaterialTheme.typography.labelSmall, color = studyColors.success)
                        }
                    }

                    // Question prompt card
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = MaterialTheme.shapes.large,
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    ) {
                        Text(
                            text = currentQ.prompt,
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.padding(20.dp),
                        )
                    }

                    // Progressive Hint bar (hidden in Trial Exam)
                    if (!isTrialExam && !isAnswered) {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedButton(
                                onClick = { hintLevel = (hintLevel + 1).coerceAtMost(2) },
                                shape = MaterialTheme.shapes.small,
                                modifier = Modifier.height(48.dp).testTag("hint_button"),
                            ) {
                                Icon(Icons.Rounded.Lightbulb, null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text(if (hintLevel == 0) "İpucu 1" else if (hintLevel == 1) "İpucu 2" else "Tüm İpuçları Açık")
                            }
                            OutlinedButton(
                                onClick = { showScratchpad = true },
                                shape = MaterialTheme.shapes.small,
                                modifier = Modifier.height(48.dp),
                            ) {
                                Icon(Icons.Rounded.Draw, null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text("Karala")
                            }
                        }
                        AnimatedVisibility(visible = hintLevel >= 1) {
                            Surface(
                                shape = MaterialTheme.shapes.medium,
                                color = studyColors.warningContainer,
                                modifier = Modifier.fillMaxWidth(),
                            ) {
                                Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Text("İpucu 1: ${currentQ.hint1}", style = MaterialTheme.typography.bodyMedium)
                                    if (hintLevel >= 2) {
                                        Text("İpucu 2: ${currentQ.hint2}", style = MaterialTheme.typography.bodyMedium, fontWeight = FontWeight.SemiBold)
                                    }
                                }
                            }
                        }
                    }

                    // 5 Options (A-E)
                    currentQ.options.forEachIndexed { idx, optText ->
                        val isChosen = selectedOption == idx
                        val isAnswerKey = idx == currentQ.correctIndex
                        val bgColor = when {
                            isTrialExam && isChosen -> MaterialTheme.colorScheme.primaryContainer
                            isTrialExam -> MaterialTheme.colorScheme.surface
                            !isAnswered -> MaterialTheme.colorScheme.surface
                            isAnswerKey -> studyColors.successContainer
                            isChosen -> MaterialTheme.colorScheme.errorContainer
                            else -> MaterialTheme.colorScheme.surface
                        }
                        val borderColor = when {
                            isTrialExam && isChosen -> MaterialTheme.colorScheme.primary
                            !isAnswered -> MaterialTheme.colorScheme.outlineVariant
                            isAnswerKey -> studyColors.success
                            isChosen -> MaterialTheme.colorScheme.error
                            else -> MaterialTheme.colorScheme.outlineVariant
                        }
                        Surface(
                            onClick = {
                                if (isTrialExam) {
                                    selectedAnswers[currentIndex] = idx
                                } else if (!isAnswered) {
                                    selectedAnswers[currentIndex] = idx
                                    val elapsed = ((System.currentTimeMillis() - questionStartMillis) / 1000L).toInt().coerceAtLeast(1)
                                    onRecordAttempt(currentQ, idx, idx == currentQ.correctIndex, elapsed) { attemptId ->
                                        attemptIds[currentIndex] = attemptId
                                    }
                                }
                            },
                            shape = MaterialTheme.shapes.medium,
                            color = bgColor,
                            border = BorderStroke(if (isChosen || (!isTrialExam && isAnswered && isAnswerKey)) 2.dp else 1.dp, borderColor),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("option_${'a' + idx}"),
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(30.dp)
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(MaterialTheme.colorScheme.surfaceContainerHigh),
                                    contentAlignment = Alignment.Center,
                                ) {
                                    Text(
                                        text = "${'A' + idx}",
                                        style = MaterialTheme.typography.titleSmall,
                                        color = MaterialTheme.colorScheme.primary,
                                        fontWeight = FontWeight.Bold,
                                    )
                                }
                                Spacer(Modifier.width(12.dp))
                                Text(
                                    text = optText,
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    fontWeight = if (isChosen) FontWeight.Bold else FontWeight.Normal,
                                )
                            }
                        }
                    }

                    // Feedback + Mistake type + Solution + "Anlamadım" button
                    if (!isTrialExam && isAnswered) {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = MaterialTheme.shapes.large,
                            colors = CardDefaults.cardColors(
                                containerColor = if (isCorrect) studyColors.successContainer.copy(alpha = 0.65f) else MaterialTheme.colorScheme.errorContainer.copy(alpha = 0.55f),
                            ),
                        ) {
                            Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                                Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    Icon(
                                        imageVector = if (isCorrect) Icons.Rounded.CheckCircle else Icons.Rounded.Warning,
                                        contentDescription = null,
                                        tint = if (isCorrect) studyColors.success else MaterialTheme.colorScheme.error,
                                    )
                                    Text(
                                        text = if (isCorrect) "Tebrikler, doğru!" else "Sorun değil, birlikte bakalım (Doğru: ${'A' + currentQ.correctIndex})",
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold,
                                        color = MaterialTheme.colorScheme.onSurface,
                                    )
                                }

                                // Ask mistake type when wrong (smart learning!)
                                if (!isCorrect && !isPlacement) {
                                    Text(
                                        text = "Sence neden yanlış oldu? (Tekrar planına ekledim: 1, 3, 7, 30 gün)",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    )
                                    FlowRow(
                                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                                        verticalArrangement = Arrangement.spacedBy(4.dp),
                                    ) {
                                        MistakeType.entries.forEach { mt ->
                                            FilterChip(
                                                selected = chosenMistakeTypes[currentIndex] == mt,
                                                onClick = {
                                                    chosenMistakeTypes[currentIndex] = mt
                                                    attemptIds[currentIndex]?.let { aId ->
                                                        onSetMistakeType(aId, currentQ.id, mt)
                                                    }
                                                },
                                                label = { Text(mt.label, style = MaterialTheme.typography.labelMedium) },
                                            )
                                        }
                                    }
                                    chosenMistakeTypes[currentIndex]?.let { picked ->
                                        Text(picked.tip, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.primary)
                                    }
                                }

                                HorizontalDivider(color = MaterialTheme.colorScheme.outlineVariant)

                                Text(
                                    text = if (showSimplerExplanation) "Daha Basit Anlatım" else "Adım Adım Çözüm",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.primary,
                                )

                                if (showSimplerExplanation) {
                                    Surface(
                                        shape = MaterialTheme.shapes.medium,
                                        color = MaterialTheme.colorScheme.surface,
                                        modifier = Modifier.fillMaxWidth(),
                                    ) {
                                        Text(
                                            text = currentQ.simplerExplanation,
                                            style = MaterialTheme.typography.bodyLarge,
                                            color = MaterialTheme.colorScheme.onSurface,
                                            modifier = Modifier.padding(14.dp),
                                        )
                                    }
                                } else {
                                    currentQ.solutionSteps.forEachIndexed { sIdx, step ->
                                        Text(
                                            text = "${sIdx + 1}. $step",
                                            style = MaterialTheme.typography.bodyMedium,
                                            color = MaterialTheme.colorScheme.onSurface,
                                        )
                                    }
                                }

                                OutlinedButton(
                                    onClick = { showSimplerExplanation = !showSimplerExplanation },
                                    modifier = Modifier.fillMaxWidth().height(48.dp).testTag("did_not_understand_button"),
                                    shape = MaterialTheme.shapes.small,
                                ) {
                                    Icon(Icons.Rounded.Psychology, null, modifier = Modifier.size(18.dp))
                                    Spacer(Modifier.width(6.dp))
                                    Text(if (showSimplerExplanation) "Adım Adım Çözüme Dön" else "Anlamadım — Daha Basit Anlat")
                                }
                            }
                        }
                    }

                    Spacer(Modifier.height(12.dp))
                }

                // Bottom Action Bar
                Surface(
                    modifier = Modifier.fillMaxWidth().navigationBarsPadding(),
                    color = MaterialTheme.colorScheme.surface,
                    tonalElevation = 3.dp,
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 12.dp),
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                    ) {
                        if (isTrialExam && currentIndex > 0) {
                            OutlinedButton(
                                onClick = {
                                    currentIndex--
                                    questionStartMillis = System.currentTimeMillis()
                                },
                                modifier = Modifier.height(52.dp),
                                shape = MaterialTheme.shapes.medium,
                            ) {
                                Text("Önceki")
                            }
                        }
                        Button(
                            onClick = {
                                if (currentIndex < questions.lastIndex) {
                                    currentIndex++
                                    hintLevel = 0
                                    showSimplerExplanation = false
                                    reportSentToast = false
                                    questionStartMillis = System.currentTimeMillis()
                                } else {
                                    isFinished = true
                                    val correct = questions.indices.count { selectedAnswers[it] == questions[it].correctIndex }
                                    val wrong = questions.indices.count { selectedAnswers[it] != null && selectedAnswers[it] != questions[it].correctIndex }
                                    val blank = questions.size - correct - wrong
                                    val percent = if (questions.isEmpty()) 0 else (correct * 100) / questions.size
                                    when (config) {
                                        is PracticeSessionConfig.TopicQuiz -> onFinishTopicQuiz(config.topicId, percent)
                                        is PracticeSessionConfig.TrialExam -> {
                                            val elapsed = ((System.currentTimeMillis() - examStartMillis) / 1000L).toInt().coerceAtLeast(1)
                                            onFinishTrialExam(correct, wrong, blank, elapsed)
                                        }
                                        else -> {}
                                    }
                                }
                            },
                            enabled = isTrialExam || isAnswered,
                            modifier = Modifier
                                .weight(1f)
                                .height(52.dp)
                                .testTag("next_question_button"),
                            shape = MaterialTheme.shapes.medium,
                        ) {
                            Text(
                                text = when {
                                    currentIndex < questions.lastIndex -> "Sonraki Soru"
                                    isTrialExam -> "Denemeyi Bitir"
                                    else -> "Sonucu Gör"
                                },
                                style = MaterialTheme.typography.labelLarge,
                            )
                            Spacer(Modifier.width(6.dp))
                            Icon(Icons.AutoMirrored.Rounded.ArrowForward, null, modifier = Modifier.size(18.dp))
                        }
                    }
                }
            }

            // Sliding Scratchpad Panel
            AnimatedVisibility(
                visible = showScratchpad,
                modifier = Modifier.align(Alignment.BottomCenter).navigationBarsPadding(),
            ) {
                ScratchpadPanel(onClose = { showScratchpad = false })
            }
        }
    }

    if (showReportDialog) {
        ReportQuestionDialog(
            onDismiss = { showReportDialog = false },
            onSubmit = { reason, note ->
                onReportQuestion(currentQ.id, reason, note)
                showReportDialog = false
                reportSentToast = true
            },
        )
    }
}

@Composable
private fun ReportQuestionDialog(
    onDismiss: () -> Unit,
    onSubmit: (String, String) -> Unit,
) {
    val reasons = listOf("Cevap anahtarı şüpheli", "Soru metni anlaşılmıyor", "Yazım hatası var")
    var selectedReason by remember { mutableStateOf(reasons.first()) }
    var note by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text("Hatalı Soru Bildir") },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                reasons.forEach { r ->
                    FilterChip(
                        selected = selectedReason == r,
                        onClick = { selectedReason = r },
                        label = { Text(r) },
                    )
                }
                OutlinedTextField(
                    value = note,
                    onValueChange = { note = it },
                    label = { Text("Kısa not (isteğe bağlı)") },
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        },
        confirmButton = {
            Button(onClick = { onSubmit(selectedReason, note) }) {
                Text("Kaydet")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("İptal") }
        },
    )
}

@Composable
private fun SessionSummaryView(
    title: String,
    isTrialExam: Boolean,
    isPlacement: Boolean,
    topicQuizTopicId: Int?,
    correct: Int,
    wrong: Int,
    blank: Int,
    percent: Int,
    net: Float,
    onOpenLesson: (Int) -> Unit,
    onFinishPlacement: () -> Unit,
    onDone: () -> Unit,
) {
    val studyColors = LocalStudyColors.current
    val passed = percent >= 70
    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 520.dp)
                    .padding(24.dp),
                shape = MaterialTheme.shapes.extraLarge,
                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
            ) {
                Column(
                    modifier = Modifier.padding(24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(14.dp),
                ) {
                    Icon(
                        imageVector = if (passed || isPlacement) Icons.Rounded.AutoAwesome else Icons.Rounded.Psychology,
                        contentDescription = null,
                        tint = if (passed) studyColors.success else MaterialTheme.colorScheme.secondary,
                        modifier = Modifier.size(48.dp),
                    )
                    Text(title, style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                    Text(
                        text = if (isTrialExam) String.format(Locale.getDefault(), "%.2f Net", net) else "%$percent Başarı",
                        style = MaterialTheme.typography.displaySmall,
                        fontWeight = FontWeight.ExtraBold,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceEvenly,
                    ) {
                        SummaryStat("Doğru", "$correct", studyColors.success)
                        SummaryStat("Yanlış", "$wrong", MaterialTheme.colorScheme.error)
                        SummaryStat("Boş", "$blank", MaterialTheme.colorScheme.onSurfaceVariant)
                    }
                    if (isTrialExam) {
                        Text(
                            text = "4 yanlış 1 doğruyu götürerek net puanın hesaplandı. Harika bir pratik!",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center,
                        )
                    }
                    if (topicQuizTopicId != null && !passed) {
                        Surface(
                            shape = MaterialTheme.shapes.medium,
                            color = studyColors.warningContainer,
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Text(
                                text = "%70 altında kaldık. Moral bozmak yok — dersin özet ve sık yapılan hatalar kısmına tekrar göz atıp yeniden deneyelim!",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurface,
                                modifier = Modifier.padding(12.dp),
                            )
                        }
                        OutlinedButton(
                            onClick = { onOpenLesson(topicQuizTopicId) },
                            modifier = Modifier.fillMaxWidth().height(48.dp),
                        ) {
                            Text("Konu Dersini Yeniden Aç")
                        }
                    } else if (topicQuizTopicId != null && passed) {
                        Surface(
                            shape = MaterialTheme.shapes.medium,
                            color = studyColors.successContainer,
                            modifier = Modifier.fillMaxWidth(),
                        ) {
                            Text(
                                text = "Harika iş! Bu konuda %70 barajını geçtin ve bir sonraki konu açıldı.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = studyColors.success,
                                modifier = Modifier.padding(12.dp),
                            )
                        }
                    }
                    if (isPlacement) {
                        val suggestion = when {
                            percent >= 85 -> "Çok iyi! 4. Konuya (Negatif Sayılar) kadar kilidi açtık."
                            percent >= 65 -> "Güzel temel! 3. Konudan (İşlem Önceliği) başlatıyoruz."
                            percent >= 40 -> "Harika başlangıç! 2. Konudan (Çarpma & Bölme) başlatıyoruz."
                            else -> "Sıfırdan, en rahat tempoda 1. Konudan (Sayı Hissi) başlıyoruz!"
                        }
                        Text(suggestion, style = MaterialTheme.typography.bodyMedium, textAlign = TextAlign.Center)
                    }

                    Button(
                        onClick = { if (isPlacement) onFinishPlacement() else onDone() },
                        modifier = Modifier.fillMaxWidth().height(52.dp).testTag("summary_done_button"),
                        shape = MaterialTheme.shapes.medium,
                    ) {
                        Text(if (isPlacement) "Öğrenmeye Başla" else "Tamam")
                    }
                }
            }
        }
    }
}

@Composable
private fun SummaryStat(label: String, value: String, color: androidx.compose.ui.graphics.Color) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(value, style = MaterialTheme.typography.headlineMedium, color = color, fontWeight = FontWeight.Bold)
        Text(label, style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}
