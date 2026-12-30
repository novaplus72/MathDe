package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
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
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Schedule
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material.icons.rounded.TrendingUp
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.model.BadgeCatalog
import com.example.model.MistakeType
import com.example.model.PracticeSessionConfig
import com.example.ui.DashboardUiState
import com.example.ui.components.SectionHeader
import com.example.ui.components.StatMiniChip
import com.example.ui.components.badgeIconFor
import com.example.ui.theme.LocalStudyColors
import java.util.Locale

@Composable
fun ProgressScreen(
    state: DashboardUiState,
    onPracticeSubtopic: (PracticeSessionConfig) -> Unit,
    onOpenSummaryCards: () -> Unit,
    onStartTrialExam: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val studyColors = LocalStudyColors.current
    val bestNet = state.trialExams.maxOfOrNull { it.netScore }

    Box(
        modifier = modifier.fillMaxSize(),
        contentAlignment = Alignment.TopCenter,
    ) {
        LazyColumn(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 680.dp),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            item {
                Column {
                    Text("İstatistik & Gelişim", style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.onBackground)
                    Text("Adım adım gelişimini ve güçlü olduğun konuları burada takip et.", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }

            // Key stat chips
            item {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    StatMiniChip("Doğruluk", "%${state.overallAccuracyPercent}", Icons.Rounded.CheckCircle, studyColors.success, Modifier.weight(1f))
                    StatMiniChip("Çözülen", "${state.totalQuestionsSolved}", Icons.Rounded.TrendingUp, MaterialTheme.colorScheme.primary, Modifier.weight(1f))
                }
                Spacer(Modifier.height(8.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    StatMiniChip("Soru Başı", "${state.averageSecondsPerQuestion} sn", Icons.Rounded.Schedule, MaterialTheme.colorScheme.secondary, Modifier.weight(1f))
                    StatMiniChip(
                        "En İyi Net",
                        if (bestNet != null) String.format(Locale.getDefault(), "%.2f", bestNet) else "—",
                        Icons.Rounded.AutoAwesome,
                        studyColors.gold,
                        Modifier.weight(1f),
                    )
                }
            }

            // Net progression line chart
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.large,
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text("Genel Test Puan Grafiği", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        Text("30 soru üzerinden net ilerlemen", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        Spacer(Modifier.height(14.dp))
                        if (state.trialExams.isEmpty()) {
                            Column(
                                modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.spacedBy(8.dp),
                            ) {
                                Text("Henüz genel test kaydın yok. İlk 30 soruluk karma testle grafiğini başlatalım!", style = MaterialTheme.typography.bodyMedium, textAlign = TextAlign.Center, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                OutlinedButton(onClick = onStartTrialExam) {
                                    Text("İlk Genel Testi Çöz")
                                }
                            }
                        } else {
                            NetLineChart(nets = state.trialExams.map { it.netScore })
                        }
                    }
                }
            }

            // Weak subtopics
            item {
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.large,
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("Zayıf ve Gelişen Alt Konular", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        val solvedSubs = state.subtopicAccuracies.filter { it.total > 0 }.sortedBy { it.accuracyPercent }
                        if (solvedSubs.isEmpty()) {
                            Text("Soru çözdükçe burada hangi alt konuda daha çok desteğe ihtiyacın olduğunu net göreceksin.", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        } else {
                            solvedSubs.take(6).forEach { sub ->
                                val barColor = when {
                                    sub.accuracyPercent < 60 -> MaterialTheme.colorScheme.error
                                    sub.accuracyPercent < 75 -> studyColors.warning
                                    else -> studyColors.success
                                }
                                Surface(
                                    onClick = {
                                        onPracticeSubtopic(
                                            PracticeSessionConfig.SubtopicPractice(
                                                topicId = sub.topicId,
                                                subtopicId = sub.subtopicId,
                                                title = sub.title,
                                            )
                                        )
                                    },
                                    shape = MaterialTheme.shapes.medium,
                                    color = MaterialTheme.colorScheme.surfaceContainerLow,
                                    modifier = Modifier.fillMaxWidth(),
                                ) {
                                    Column(Modifier.padding(12.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                            Text(sub.title, style = MaterialTheme.typography.titleSmall, modifier = Modifier.weight(1f))
                                            Text("%${sub.accuracyPercent} (${sub.correct}/${sub.total})", style = MaterialTheme.typography.labelLarge, color = barColor)
                                        }
                                        LinearProgressIndicator(
                                            progress = { sub.accuracyPercent / 100f },
                                            modifier = Modifier.fillMaxWidth().height(7.dp).clip(RoundedCornerShape(50)),
                                            color = barColor,
                                            trackColor = MaterialTheme.colorScheme.surfaceVariant,
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Mistake type breakdown
            item {
                val breakdown = state.mistakeBreakdown
                val totalLabeled = breakdown.values.sum()
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = MaterialTheme.shapes.large,
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                ) {
                    Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text("Yanlış Türleri Analizi", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                        if (totalLabeled == 0) {
                            Text("Bir soruyu yanlış yapınca nedenini işaretlediğinde burada analiz oluşur.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                        } else {
                            MistakeType.entries.forEach { mt ->
                                val c = breakdown[mt] ?: 0
                                val frac = if (totalLabeled == 0) 0f else c.toFloat() / totalLabeled
                                Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
                                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                                        Text(mt.label, style = MaterialTheme.typography.bodyMedium)
                                        Text("$c", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                                    }
                                    LinearProgressIndicator(
                                        progress = { frac },
                                        modifier = Modifier.fillMaxWidth().height(6.dp).clip(RoundedCornerShape(50)),
                                        color = MaterialTheme.colorScheme.secondary,
                                        trackColor = MaterialTheme.colorScheme.surfaceVariant,
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Summary cards shortcut
            item {
                Button(
                    onClick = onOpenSummaryCards,
                    modifier = Modifier.fillMaxWidth().height(50.dp).testTag("progress_open_summaries"),
                    shape = MaterialTheme.shapes.medium,
                ) {
                    Icon(Icons.Rounded.Style, null)
                    Spacer(Modifier.width(8.dp))
                    Text("Formül ve Özet Kartlarını Aç")
                }
            }

            // Badges grid
            item {
                SectionHeader(
                    title = "Rozetlerim",
                    subtitle = "${state.unlockedBadgeIds.size} / ${BadgeCatalog.all.size} kazanıldı",
                )
            }
            item {
                val rows = BadgeCatalog.all.chunked(2)
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    rows.forEach { pair ->
                        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                            pair.forEach { badge ->
                                val unlocked = badge.id in state.unlockedBadgeIds
                                Card(
                                    modifier = Modifier.weight(1f),
                                    shape = MaterialTheme.shapes.medium,
                                    colors = CardDefaults.cardColors(
                                        containerColor = if (unlocked) MaterialTheme.colorScheme.surface else MaterialTheme.colorScheme.surfaceContainerLow,
                                    ),
                                    border = BorderStroke(
                                        1.dp,
                                        if (unlocked) studyColors.gold.copy(alpha = 0.7f) else MaterialTheme.colorScheme.outlineVariant,
                                    ),
                                ) {
                                    Column(
                                        modifier = Modifier.padding(14.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally,
                                        verticalArrangement = Arrangement.spacedBy(6.dp),
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(44.dp)
                                                .clip(CircleShape)
                                                .background(
                                                    if (unlocked) studyColors.gold.copy(alpha = 0.2f)
                                                    else MaterialTheme.colorScheme.surfaceVariant
                                                ),
                                            contentAlignment = Alignment.Center,
                                        ) {
                                            Icon(
                                                imageVector = if (unlocked) badgeIconFor(badge.iconName) else Icons.Rounded.Lock,
                                                contentDescription = badge.title,
                                                tint = if (unlocked) studyColors.gold else MaterialTheme.colorScheme.onSurfaceVariant,
                                                modifier = Modifier.size(22.dp),
                                            )
                                        }
                                        Text(badge.title, style = MaterialTheme.typography.titleSmall, textAlign = TextAlign.Center, maxLines = 1)
                                        Text(
                                            text = if (unlocked) badge.description else badge.requirementText,
                                            style = MaterialTheme.typography.labelSmall,
                                            textAlign = TextAlign.Center,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                                            maxLines = 2,
                                        )
                                    }
                                }
                            }
                            if (pair.size == 1) Spacer(Modifier.weight(1f))
                        }
                    }
                }
            }
            item { Spacer(Modifier.height(16.dp)) }
        }
    }
}

@Composable
private fun NetLineChart(nets: List<Float>) {
    val primary = MaterialTheme.colorScheme.primary
    val goalColor = LocalStudyColors.current.success
    val gridColor = MaterialTheme.colorScheme.outlineVariant

    Canvas(
        modifier = Modifier
            .fillMaxWidth()
            .height(150.dp),
    ) {
        val maxVal = 30f
        val minVal = -2f
        val padL = 12.dp.toPx()
        val padR = 12.dp.toPx()
        val padT = 12.dp.toPx()
        val padB = 16.dp.toPx()
        val w = size.width - padL - padR
        val h = size.height - padT - padB

        fun yFor(v: Float): Float = padT + h * (1f - ((v - minVal) / (maxVal - minVal)).coerceIn(0f, 1f))

        // Grid lines 0, 10, 20, 30
        listOf(0f, 10f, 20f, 30f).forEach { v ->
            val y = yFor(v)
            drawLine(
                color = if (v == 20f) goalColor.copy(alpha = 0.65f) else gridColor,
                start = Offset(padL, y),
                end = Offset(size.width - padR, y),
                strokeWidth = if (v == 20f) 3.5f else 1.5f,
            )
        }

        val points = nets.mapIndexed { idx, value ->
            val x = if (nets.size == 1) padL + w / 2f else padL + w * idx / (nets.size - 1)
            Offset(x, yFor(value))
        }

        if (points.size >= 2) {
            val path = Path().apply {
                moveTo(points.first().x, points.first().y)
                for (i in 1 until points.size) {
                    lineTo(points[i].x, points[i].y)
                }
            }
            drawPath(path, primary, style = Stroke(width = 6f, cap = StrokeCap.Round, join = StrokeJoin.Round))
        }

        points.forEach { p ->
            drawCircle(primary, radius = 8.dp.toPx(), center = p)
            drawCircle(goalColor, radius = 3.dp.toPx(), center = p)
        }
    }
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text("Son test: ${String.format(Locale.getDefault(), "%.2f", nets.last())} net", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.primary)
        Text("Yeşil çizgi = 20 puan seviyesi", style = MaterialTheme.typography.labelSmall, color = LocalStudyColors.current.success)
    }
}
