package com.example.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowForward
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.GridOn
import androidx.compose.material.icons.rounded.HistoryEdu
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.LocalFireDepartment
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.RadioButtonUnchecked
import androidx.compose.material.icons.rounded.Rule
import androidx.compose.material.icons.rounded.Science
import androidx.compose.material.icons.rounded.Settings
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.StudyRepository
import com.example.data.content.CurriculumCatalog
import com.example.data.content.DailyTips
import com.example.ui.DashboardUiState
import com.example.ui.components.LocalArtworkImage
import com.example.ui.components.ProgressRing
import com.example.ui.components.QuickActionTile
import com.example.ui.components.SectionHeader
import com.example.ui.components.SoftPillBadge
import com.example.ui.theme.LocalStudyColors
import com.example.ui.theme.MathMonoFontFamily

@Composable
fun HomeScreen(
    state: DashboardUiState,
    onContinueLesson: (Int) -> Unit,
    onStartDueReview: () -> Unit,
    onStartMixedPractice: () -> Unit,
    onStartTrialExam: () -> Unit,
    onOpenSpeedGame: () -> Unit,
    onOpenMultiplication: () -> Unit,
    onOpenMistakeNotebook: () -> Unit,
    onOpenFavorites: () -> Unit,
    onOpenSummaryCards: () -> Unit,
    onOpenMathLab: () -> Unit,
    onOpenTrueFalse: () -> Unit,
    onOpenRoadmap: () -> Unit,
    onOpenSettings: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val studyColors = LocalStudyColors.current
    val todayQuestions = state.todayActivity?.questionsSolved ?: 0
    val todayMinutes = (state.todayActivity?.studySeconds ?: 0) / 60
    val dailyTarget = state.profile.dailyQuestionGoal.coerceAtLeast(1)
    val dailyProgress by animateFloatAsState(
        targetValue = (todayQuestions.toFloat() / dailyTarget).coerceIn(0f, 1f),
        animationSpec = tween(durationMillis = 550),
        label = "daily_progress",
    )
    val activeTopic = CurriculumCatalog.topicById(state.currentActiveTopicId) ?: CurriculumCatalog.allTopics.first()
    val activeTopicProgress = state.topicProgressMap[activeTopic.id]
    val readyTopicIds = CurriculumCatalog.readyTopics.map { it.id }
    val totalReadyTopics = readyTopicIds.size
    val completedTopicsCount = readyTopicIds.count { state.topicProgressMap[it]?.status == "COMPLETED" }
    val displayName = state.profile.userName.ifBlank { "Arkadaşım" }
    val dailyTip = DailyTips.tipForDay(StudyRepository.todayEpochDay())

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter,
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 680.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 12.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            // Header
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Merhaba, $displayName",
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onBackground,
                        )
                        Text(
                            text = if (state.daysSinceLastStudy >= 2L) {
                                "Kaldığın yerden devam etmek için harika bir gün."
                            } else {
                                "Her gün küçük bir adım, büyük özgüven."
                            },
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                    Surface(
                        shape = CircleShape,
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                    ) {
                        IconButton(
                            onClick = onOpenSettings,
                            modifier = Modifier.testTag("open_settings_button"),
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Settings,
                                contentDescription = "Ayarlar",
                                tint = MaterialTheme.colorScheme.onBackground,
                            )
                        }
                    }
                }
            }

            // Gentle comeback banner if user paused >= 2 days
            if (state.daysSinceLastStudy >= 2L) {
                item {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = MaterialTheme.shapes.large,
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                        ) {
                            LocalArtworkImage(
                                resId = R.drawable.img_tutor_mascot,
                                contentDescription = "Rehber",
                                modifier = Modifier.size(52.dp).clip(CircleShape),
                            )
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "Tekrar hoş geldin!",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                                )
                                Text(
                                    text = "Ara vermek çok normal. Hiç acelemiz yok; bugün birkaç kolay soruyla ısınalım mı?",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.9f),
                                )
                            }
                        }
                    }
                }
            }

            // Calm, Luminous Mastery Hero Card (no exam countdown!)
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.extraLarge,
                    elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(184.dp),
                    ) {
                        LocalArtworkImage(
                            resId = R.drawable.img_home_hero,
                            contentDescription = "Çalışma masası",
                            modifier = Modifier.matchParentSize(),
                        )
                        Box(
                            modifier = Modifier
                                .matchParentSize()
                                .background(
                                    Brush.horizontalGradient(
                                        colors = listOf(
                                            Color(0xEE043C43),
                                            Color(0xCC006D77),
                                            Color(0x880E9594),
                                        )
                                    )
                                ),
                        )
                        Row(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(20.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Column(
                                modifier = Modifier.weight(1f),
                                verticalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                SoftPillBadge(
                                    text = "Bugünkü İlerlemen",
                                    containerColor = Color.White.copy(alpha = 0.2f),
                                    contentColor = Color.White,
                                    icon = Icons.Rounded.AutoAwesome,
                                )
                                Text(
                                    text = "$completedTopicsCount / $totalReadyTopics Konu",
                                    style = MaterialTheme.typography.displaySmall,
                                    color = Color.White,
                                    fontWeight = FontWeight.ExtraBold,
                                )
                                Text(
                                    text = "Toplam ${state.totalQuestionsSolved} soru  •  %${state.overallAccuracyPercent} doğruluk",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color.White.copy(alpha = 0.92f),
                                )
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    SoftPillBadge(
                                        text = "${state.streakDays} günlük seri",
                                        containerColor = studyColors.streak,
                                        contentColor = Color.White,
                                        icon = Icons.Rounded.LocalFireDepartment,
                                    )
                                    SoftPillBadge(
                                        text = "${todayMinutes} dk",
                                        containerColor = Color.White.copy(alpha = 0.22f),
                                        contentColor = Color.White,
                                    )
                                }
                            }

                            ProgressRing(
                                progress = dailyProgress,
                                size = 88.dp,
                                strokeWidth = 9.dp,
                                color = Color(0xFFFFC57A),
                                trackColor = Color.White.copy(alpha = 0.22f),
                            ) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Text(
                                        text = "$todayQuestions/$dailyTarget",
                                        style = MaterialTheme.typography.titleMedium,
                                        color = Color.White,
                                        fontWeight = FontWeight.Bold,
                                    )
                                    Text(
                                        text = "soru",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Color.White.copy(alpha = 0.85f),
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Bugünün Görevi (Smart Mission Card)
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.large,
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.2f)),
                ) {
                    Column(modifier = Modifier.padding(18.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            SoftPillBadge(
                                text = "Bugünün Görevi",
                                containerColor = MaterialTheme.colorScheme.primaryContainer,
                                contentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                                icon = Icons.Rounded.CheckCircle,
                            )
                            Text(
                                text = "Konu ${activeTopic.id}",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.primary,
                            )
                        }
                        Spacer(Modifier.height(10.dp))
                        Text(
                            text = activeTopic.shortTitle,
                            style = MaterialTheme.typography.headlineSmall,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                        Spacer(Modifier.height(4.dp))
                        Text(
                            text = if (activeTopicProgress?.needsRemediation == true) {
                                "Son testte %70'in altında kaldık — hiç sorun değil! Kısa özete ve hatalara bakıp tekrar deneyelim."
                            } else {
                                activeTopic.description
                            },
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        Spacer(Modifier.height(14.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            Button(
                                onClick = { onContinueLesson(activeTopic.id) },
                                modifier = Modifier
                                    .weight(1f)
                                    .height(50.dp)
                                    .testTag("home_continue_lesson"),
                                shape = MaterialTheme.shapes.medium,
                            ) {
                                Icon(Icons.Rounded.MenuBook, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text("Derse Başla")
                            }
                            Surface(
                                onClick = onStartMixedPractice,
                                shape = MaterialTheme.shapes.medium,
                                color = MaterialTheme.colorScheme.secondaryContainer,
                                modifier = Modifier
                                    .height(50.dp)
                                    .testTag("home_quick_practice"),
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 16.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                ) {
                                    Text(
                                        text = "Soru Çöz",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                                    )
                                    Spacer(Modifier.width(4.dp))
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.onSecondaryContainer,
                                        modifier = Modifier.size(16.dp),
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Günlük Mini Görevler Checklist
            item {
                DailyMicroGoalsCard(state = state)
            }

            // Daily Math Tip Card (Enriched Content!)
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.large,
                    colors = CardDefaults.cardColors(containerColor = studyColors.indigoContainer.copy(alpha = 0.72f)),
                    border = BorderStroke(1.dp, studyColors.indigo.copy(alpha = 0.25f)),
                ) {
                    Row(
                        modifier = Modifier.padding(16.dp),
                        horizontalArrangement = Arrangement.spacedBy(12.dp),
                        verticalAlignment = Alignment.Top,
                    ) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(studyColors.indigo.copy(alpha = 0.16f)),
                            contentAlignment = Alignment.Center,
                        ) {
                            Icon(Icons.Rounded.Lightbulb, contentDescription = null, tint = studyColors.indigo, modifier = Modifier.size(22.dp))
                        }
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            Text(
                                text = "Günün Pratik İpucu: ${dailyTip.title}",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold,
                                color = studyColors.onIndigoContainer,
                            )
                            Text(
                                text = dailyTip.body,
                                style = MaterialTheme.typography.bodySmall,
                                color = studyColors.onIndigoContainer.copy(alpha = 0.9f),
                            )
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = MaterialTheme.colorScheme.surface.copy(alpha = 0.85f),
                            ) {
                                Text(
                                    text = dailyTip.example,
                                    style = MaterialTheme.typography.labelLarge.copy(fontFamily = MathMonoFontFamily),
                                    color = studyColors.indigo,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                )
                            }
                        }
                    }
                }
            }

            // Due Spaced Repetition Reminder Card
            if (state.dueReviewItems.isNotEmpty()) {
                item {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(MaterialTheme.shapes.large)
                            .clickable(onClick = onStartDueReview)
                            .testTag("home_due_review_card"),
                        shape = MaterialTheme.shapes.large,
                        colors = CardDefaults.cardColors(containerColor = studyColors.warningContainer),
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween,
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "${state.dueReviewItems.size} tekrar sorusu hazır",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    fontWeight = FontWeight.Bold,
                                )
                                Text(
                                    text = "1-3-7-30 gün kuralına göre pekiştirme zamanı.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )
                            }
                            Icon(
                                imageVector = Icons.AutoMirrored.Rounded.ArrowForward,
                                contentDescription = "Tekrara git",
                                tint = studyColors.warning,
                            )
                        }
                    }
                }
            }

            // Weekly Activity Strip
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.large,
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text("Haftalık Hedef", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.onSurface)
                            Text(
                                "${state.weeklyQuestionsSolved} / ${state.profile.weeklyQuestionGoal} soru",
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.primary,
                            )
                        }
                        Spacer(Modifier.height(8.dp))
                        LinearProgressIndicator(
                            progress = { (state.weeklyQuestionsSolved.toFloat() / state.profile.weeklyQuestionGoal.coerceAtLeast(1)).coerceIn(0f, 1f) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(9.dp)
                                .clip(RoundedCornerShape(50)),
                            color = MaterialTheme.colorScheme.primary,
                            trackColor = MaterialTheme.colorScheme.surfaceVariant,
                        )
                        Spacer(Modifier.height(14.dp))
                        WeeklyActivityBars(state)
                    }
                }
            }

            // Quick Access Grid
            item {
                SectionHeader(
                    title = "Hızlı Araçlar",
                    subtitle = "Kısa molalarda bile geliş",
                    actionText = "Harita",
                    onAction = onOpenRoadmap,
                )
            }
            item {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        QuickActionTile(
                            title = "Hızlı İşlem",
                            subtitle = "Rekor: ${state.profile.speedGameBestScore}",
                            icon = Icons.Rounded.Bolt,
                            tint = MaterialTheme.colorScheme.secondary,
                            containerTint = MaterialTheme.colorScheme.secondaryContainer,
                            onClick = onOpenSpeedGame,
                            modifier = Modifier.weight(1f),
                            testTag = "quick_speed_game",
                        )
                        QuickActionTile(
                            title = "Çarpım Tablosu",
                            subtitle = "Tablo • Kart • Quiz",
                            icon = Icons.Rounded.GridOn,
                            tint = MaterialTheme.colorScheme.primary,
                            containerTint = MaterialTheme.colorScheme.primaryContainer,
                            onClick = onOpenMultiplication,
                            modifier = Modifier.weight(1f),
                            testTag = "quick_multiplication",
                        )
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        QuickActionTile(
                            title = "Genel Test",
                            subtitle = "30 soru • Süreli karma",
                            icon = Icons.Rounded.Timer,
                            tint = studyColors.success,
                            containerTint = studyColors.successContainer,
                            onClick = onStartTrialExam,
                            modifier = Modifier.weight(1f),
                            testTag = "quick_trial_exam",
                        )
                        QuickActionTile(
                            title = "Özet Kartları",
                            subtitle = "Formül & kısayollar",
                            icon = Icons.Rounded.Style,
                            tint = studyColors.indigo,
                            containerTint = studyColors.indigoContainer,
                            onClick = onOpenSummaryCards,
                            modifier = Modifier.weight(1f),
                            testTag = "quick_summary_cards",
                        )
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        QuickActionTile(
                            title = "Atölye",
                            subtitle = "Canlı görsel deney",
                            icon = Icons.Rounded.Science,
                            tint = studyColors.indigo,
                            containerTint = studyColors.indigoContainer,
                            onClick = onOpenMathLab,
                            modifier = Modifier.weight(1f),
                            testTag = "quick_math_lab",
                        )
                        QuickActionTile(
                            title = "Doğru / Yanlış",
                            subtitle = "Hızlı kavram turu",
                            icon = Icons.Rounded.Rule,
                            tint = studyColors.success,
                            containerTint = studyColors.successContainer,
                            onClick = onOpenTrueFalse,
                            modifier = Modifier.weight(1f),
                            testTag = "quick_true_false",
                        )
                    }
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        QuickActionTile(
                            title = "Yanlış Defteri",
                            subtitle = "${state.spacedRepetition.size} soru kayıtlı",
                            icon = Icons.Rounded.HistoryEdu,
                            tint = MaterialTheme.colorScheme.error,
                            containerTint = MaterialTheme.colorScheme.errorContainer,
                            onClick = onOpenMistakeNotebook,
                            modifier = Modifier.weight(1f),
                            testTag = "quick_mistakes",
                        )
                        QuickActionTile(
                            title = "Favorilerim",
                            subtitle = "${state.favoriteIds.size} soru kayıtlı",
                            icon = Icons.Rounded.Favorite,
                            tint = MaterialTheme.colorScheme.secondary,
                            containerTint = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.72f),
                            onClick = onOpenFavorites,
                            modifier = Modifier.weight(1f),
                            testTag = "quick_favorites",
                        )
                    }
                }
            }
            item { Spacer(Modifier.height(12.dp)) }
        }
    }
}

@Composable
private fun DailyMicroGoalsCard(state: DashboardUiState) {
    val studyColors = LocalStudyColors.current
    val today = state.todayActivity
    val solved = today?.questionsSolved ?: 0
    val chunksDone = today?.lessonChunksDone ?: 0
    val minutes = (today?.studySeconds ?: 0) / 60

    val goals = listOf(
        Triple("5 soru çöz", "$solved / 5", solved >= 5),
        Triple("1 ders parçası bitir", "$chunksDone / 1", chunksDone >= 1),
        Triple("En az 3 dk odaklan", "$minutes / 3 dk", (today?.studySeconds ?: 0) >= 180),
    )
    val completedCount = goals.count { it.third }
    val allDone = completedCount == goals.size

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("daily_micro_goals_card"),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(
            containerColor = if (allDone) {
                studyColors.successContainer.copy(alpha = 0.65f)
            } else {
                MaterialTheme.colorScheme.surface
            },
        ),
        border = BorderStroke(
            width = 1.dp,
            color = if (allDone) {
                studyColors.success.copy(alpha = 0.45f)
            } else {
                MaterialTheme.colorScheme.outlineVariant
            },
        ),
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (allDone) "Günlük Mini Görevler Tamam!" else "Günlük Mini Görevler",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                    )
                    Text(
                        text = if (allDone) {
                            "Harikasın! Bugünün tüm küçük hedeflerini başardın."
                        } else {
                            "Küçük adımlarla her gün biraz daha güçlen."
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
                SoftPillBadge(
                    text = "$completedCount / ${goals.size}",
                    containerColor = if (allDone) studyColors.success else MaterialTheme.colorScheme.primaryContainer,
                    contentColor = if (allDone) Color.White else MaterialTheme.colorScheme.onPrimaryContainer,
                    icon = if (allDone) Icons.Rounded.AutoAwesome else null,
                )
            }

            LinearProgressIndicator(
                progress = { completedCount.toFloat() / goals.size },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(7.dp)
                    .clip(RoundedCornerShape(50)),
                color = if (allDone) studyColors.success else MaterialTheme.colorScheme.primary,
                trackColor = MaterialTheme.colorScheme.surfaceVariant,
            )

            goals.forEach { (label, progressText, done) ->
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(12.dp))
                        .background(
                            if (done) {
                                studyColors.success.copy(alpha = 0.1f)
                            } else {
                                MaterialTheme.colorScheme.surfaceContainerLow
                            }
                        )
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween,
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.weight(1f),
                    ) {
                        Icon(
                            imageVector = if (done) Icons.Rounded.CheckCircle else Icons.Rounded.RadioButtonUnchecked,
                            contentDescription = if (done) "Tamamlandı" else "Tamamlanmadı",
                            tint = if (done) studyColors.success else MaterialTheme.colorScheme.onSurfaceVariant,
                            modifier = Modifier.size(20.dp),
                        )
                        Text(
                            text = label,
                            style = MaterialTheme.typography.bodyMedium,
                            fontWeight = if (done) FontWeight.SemiBold else FontWeight.Normal,
                            color = MaterialTheme.colorScheme.onSurface,
                        )
                    }
                    Text(
                        text = progressText,
                        style = MaterialTheme.typography.labelMedium.copy(fontFamily = MathMonoFontFamily),
                        color = if (done) studyColors.success else MaterialTheme.colorScheme.onSurfaceVariant,
                        fontWeight = FontWeight.Bold,
                    )
                }
            }
        }
    }
}

@Composable
private fun WeeklyActivityBars(state: DashboardUiState) {
    val today = StudyRepository.todayEpochDay()
    val dayNames = listOf("Pzt", "Sal", "Çar", "Per", "Cum", "Cmt", "Paz")
    val entries = (6 downTo 0).map { offset ->
        val day = today - offset
        val solved = state.dailyActivities.find { it.epochDay == day }?.questionsSolved ?: 0
        val idx = (((day + 3) % 7) + 7).toInt() % 7
        Triple(dayNames[idx], solved, offset == 0)
    }
    val maxSolved = maxOf(entries.maxOf { it.second }, state.profile.dailyQuestionGoal / 2, 5)

    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.Bottom,
    ) {
        entries.forEach { (label, count, isToday) ->
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier.weight(1f),
            ) {
                Box(
                    modifier = Modifier
                        .height(50.dp)
                        .width(20.dp),
                    contentAlignment = Alignment.BottomCenter,
                ) {
                    val frac = if (count == 0) 0.12f else (count.toFloat() / maxSolved).coerceIn(0.2f, 1f)
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height((50 * frac).dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(
                                when {
                                    count == 0 -> MaterialTheme.colorScheme.surfaceVariant
                                    isToday -> MaterialTheme.colorScheme.secondary
                                    else -> MaterialTheme.colorScheme.primary
                                }
                            ),
                    )
                }
                Spacer(Modifier.height(4.dp))
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelSmall,
                    color = if (isToday) MaterialTheme.colorScheme.onSurface else MaterialTheme.colorScheme.onSurfaceVariant,
                    fontWeight = if (isToday) FontWeight.Bold else FontWeight.Normal,
                )
            }
        }
    }
}
