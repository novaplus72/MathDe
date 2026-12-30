package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Flip
import androidx.compose.material.icons.rounded.GridOn
import androidx.compose.material.icons.rounded.Lightbulb
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Style
import androidx.compose.material.icons.rounded.Whatshot
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.db.MultiplicationPairEntity
import com.example.ui.components.SoftPillBadge
import com.example.ui.components.TopBarHeader
import com.example.ui.theme.LocalStudyColors
import com.example.ui.theme.MathMonoFontFamily
import kotlin.random.Random

private enum class MultTab(val label: String) {
    GRID("Tablo"),
    CARDS("Kartlar"),
    QUIZ("Quiz"),
}

private fun trickForMultiplication(a: Int, b: Int): String {
    val lo = minOf(a, b)
    val hi = maxOf(a, b)
    return when {
        lo == 1 -> "1 etkisizdir: her sayı 1 ile çarpılınca kendisi olur."
        lo == 2 -> "2 ile çarpmak sayıyı kendisiyle toplamaktır: $hi + $hi = ${hi * 2}."
        lo == 10 || hi == 10 -> "10 ile çarparken diğer sayının sonuna bir sıfır ekle: ${a * b}."
        lo == 5 || hi == 5 -> {
            val other = if (lo == 5) hi else lo
            "5 ile pratik: $other × 10 = ${other * 10}, yarısını al → ${(other * 10) / 2}."
        }
        lo == 9 || hi == 9 -> {
            val other = if (lo == 9) hi else lo
            "9 ile pratik: $other × 10 = ${other * 10}, bir tane $other çıkar → ${other * 10 - other}."
        }
        lo == 4 -> "4 ile çarpmak iki kez ikiye katlamaktır: $hi → ${hi * 2} → ${hi * 4}."
        lo == 8 -> "8 ile çarpmak üç kez ikiye katlamaktır: $hi → ${hi * 2} → ${hi * 4} → ${hi * 8}."
        a == b -> "Kare sayı! ${a}×${a} = ${a * a} özel bir kare ızgara oluşturur."
        lo == 3 -> "3 ile çarpmak: önce 2 katını (${hi * 2}) bul, üstüne $hi ekle → ${hi * 3}."
        lo == 6 -> "6 ile çarpmak: 5 katını (${hi * 5}) bul, üstüne bir $hi daha ekle → ${hi * 6}."
        else -> "Parçala: $lo × $hi = ($lo × ${hi / 2}) + ($lo × ${hi - hi / 2}) = ${lo * (hi / 2)} + ${lo * (hi - hi / 2)} = ${lo * hi}."
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun MultiplicationTableScreen(
    masteryMap: Map<String, MultiplicationPairEntity>,
    bestQuizScore: Int,
    onRecordPairResult: (Int, Int, Boolean) -> Unit,
    onUpdateBest: (Int) -> Unit,
    onBack: () -> Unit,
) {
    BackHandler { onBack() }

    val studyColors = LocalStudyColors.current
    var activeTab by remember { mutableStateOf(MultTab.GRID) }
    var selectedA by remember { mutableIntStateOf(6) }
    var selectedB by remember { mutableIntStateOf(7) }
    var highlightFilter by remember { mutableIntStateOf(0) } // 0=all, 2..9=row, 11=squares, 12=weak
    var focusNumber by remember { mutableIntStateOf(0) } // 0=all, 2..9=specific table

    val masteredPairsCount = remember(masteryMap) {
        masteryMap.values.count { it.correctCount >= 2 && it.correctCount >= it.wrongCount }
    }
    val masteryFraction by animateFloatAsState(
        targetValue = (masteredPairsCount / 55f).coerceIn(0f, 1f),
        animationSpec = tween(450),
        label = "mult_mastery",
    )

    Scaffold(
        topBar = {
            TopBarHeader(
                title = "Çarpım Tablosu",
                subtitle = "Görsel ızgara, kartlar ve seri quiz",
                onBack = onBack,
            )
        },
        containerColor = MaterialTheme.colorScheme.background,
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 16.dp, vertical = 10.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(14.dp),
        ) {
            // Mastery Header Strip
            Surface(
                modifier = Modifier.fillMaxWidth().widthIn(max = 620.dp),
                shape = MaterialTheme.shapes.large,
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
            ) {
                Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically,
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            Icon(Icons.Rounded.AutoAwesome, null, tint = studyColors.gold, modifier = Modifier.size(20.dp))
                            Text("Ustalık: $masteredPairsCount / 55 benzersiz çift", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                        }
                        SoftPillBadge("Rekor: $bestQuizScore", studyColors.indigoContainer, studyColors.indigo)
                    }
                    LinearProgressIndicator(
                        progress = { masteryFraction },
                        modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(50)),
                        color = studyColors.success,
                        trackColor = MaterialTheme.colorScheme.surfaceVariant,
                    )
                }
            }

            // Segmented 3-mode selector
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .widthIn(max = 620.dp)
                    .clip(RoundedCornerShape(16.dp))
                    .background(MaterialTheme.colorScheme.surfaceVariant)
                    .padding(4.dp),
                horizontalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                MultTab.entries.forEach { tab ->
                    val selected = tab == activeTab
                    val icon = when (tab) {
                        MultTab.GRID -> Icons.Rounded.GridOn
                        MultTab.CARDS -> Icons.Rounded.Style
                        MultTab.QUIZ -> Icons.Rounded.Quiz
                    }
                    Surface(
                        onClick = { activeTab = tab },
                        shape = RoundedCornerShape(12.dp),
                        color = if (selected) MaterialTheme.colorScheme.surface else Color.Transparent,
                        shadowElevation = if (selected) 2.dp else 0.dp,
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("mult_tab_${tab.name.lowercase()}"),
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center,
                        ) {
                            Icon(
                                icon,
                                contentDescription = null,
                                tint = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.size(18.dp),
                            )
                            Spacer(Modifier.width(6.dp))
                            Text(
                                text = tab.label,
                                style = MaterialTheme.typography.labelLarge,
                                color = if (selected) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                                fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                            )
                        }
                    }
                }
            }

            AnimatedContent(
                targetState = activeTab,
                transitionSpec = { fadeIn(tween(200)) togetherWith fadeOut(tween(150)) },
                label = "mult_tab_content",
            ) { tab ->
                when (tab) {
                    MultTab.GRID -> GridExplorerView(
                        selectedA = selectedA,
                        selectedB = selectedB,
                        highlightFilter = highlightFilter,
                        masteryMap = masteryMap,
                        onSelectCell = { a, b ->
                            selectedA = a
                            selectedB = b
                        },
                        onChangeFilter = { highlightFilter = it },
                    )
                    MultTab.CARDS -> FlashcardModeView(
                        focusNumber = focusNumber,
                        masteryMap = masteryMap,
                        onChangeFocus = { focusNumber = it },
                        onRecordResult = onRecordPairResult,
                    )
                    MultTab.QUIZ -> MultiplicationQuizView(
                        focusNumber = focusNumber,
                        bestQuizScore = bestQuizScore,
                        masteryMap = masteryMap,
                        onChangeFocus = { focusNumber = it },
                        onRecordPairResult = onRecordPairResult,
                        onUpdateBest = onUpdateBest,
                    )
                }
            }

            Spacer(Modifier.height(16.dp))
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun GridExplorerView(
    selectedA: Int,
    selectedB: Int,
    highlightFilter: Int,
    masteryMap: Map<String, MultiplicationPairEntity>,
    onSelectCell: (Int, Int) -> Unit,
    onChangeFilter: (Int) -> Unit,
) {
    val studyColors = LocalStudyColors.current
    val product = selectedA * selectedB

    Column(
        modifier = Modifier.fillMaxWidth().widthIn(max = 620.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        // Gradient Hero Detail Card + Visual Dot Array
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.extraLarge,
            elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(studyColors.heroGradient)
                    .padding(18.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Column {
                        Text(
                            text = "$selectedA × $selectedB = $product",
                            style = MaterialTheme.typography.displaySmall.copy(fontFamily = MathMonoFontFamily),
                            color = Color.White,
                            fontWeight = FontWeight.ExtraBold,
                        )
                        Text(
                            text = if (selectedA == selectedB) "Tam kare sayı! ($selectedA satır × $selectedB sütun)"
                            else "Tersi de aynıdır: $selectedB × $selectedA = $product",
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White.copy(alpha = 0.88f),
                        )
                    }
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = Color.White.copy(alpha = 0.16f),
                    ) {
                        Column(
                            modifier = Modifier.padding(10.dp),
                            verticalArrangement = Arrangement.spacedBy(3.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                        ) {
                            val rows = minOf(selectedA, 6)
                            val cols = minOf(selectedB, 6)
                            repeat(rows) {
                                Row(horizontalArrangement = Arrangement.spacedBy(3.dp)) {
                                    repeat(cols) {
                                        Box(
                                            modifier = Modifier
                                                .size(6.dp)
                                                .clip(CircleShape)
                                                .background(Color(0xFFFFD089)),
                                        )
                                    }
                                }
                            }
                            if (selectedA > 6 || selectedB > 6) {
                                Text("$selectedA×$selectedB", style = MaterialTheme.typography.labelSmall, color = Color.White.copy(alpha = 0.9f))
                            }
                        }
                    }
                }

                // Trick Pill
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(14.dp),
                    color = Color.White.copy(alpha = 0.16f),
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.Top,
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                    ) {
                        Icon(Icons.Rounded.Lightbulb, null, tint = Color(0xFFFFD089), modifier = Modifier.size(18.dp).padding(top = 1.dp))
                        Text(
                            text = trickForMultiplication(selectedA, selectedB),
                            style = MaterialTheme.typography.bodySmall,
                            color = Color.White,
                        )
                    }
                }
            }
        }

        // Quick Highlight Filters
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
        ) {
            FilterChip(selected = highlightFilter == 0, onClick = { onChangeFilter(0) }, label = { Text("Tümü") })
            FilterChip(selected = highlightFilter == 11, onClick = { onChangeFilter(11) }, label = { Text("Kareler") })
            FilterChip(selected = highlightFilter == 12, onClick = { onChangeFilter(12) }, label = { Text("Zayıflar") })
            for (n in 2..9) {
                FilterChip(
                    selected = highlightFilter == n,
                    onClick = { onChangeFilter(if (highlightFilter == n) 0 else n) },
                    label = { Text("${n}'ler") },
                )
            }
        }

        // Upgraded Multiplication Grid with sticky-style headers & crosshair highlights
        Surface(
            shape = MaterialTheme.shapes.large,
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
            shadowElevation = 1.dp,
        ) {
            Column(
                modifier = Modifier
                    .horizontalScroll(rememberScrollState())
                    .padding(10.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                // Header Row
                Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                    Box(
                        modifier = Modifier
                            .size(34.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(MaterialTheme.colorScheme.primaryContainer),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text("×", style = MaterialTheme.typography.titleSmall, color = MaterialTheme.colorScheme.onPrimaryContainer, fontWeight = FontWeight.Bold)
                    }
                    for (b in 1..10) {
                        val isColActive = b == selectedB
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(if (isColActive) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.surfaceVariant),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(
                                text = "$b",
                                style = MaterialTheme.typography.labelMedium.copy(fontFamily = MathMonoFontFamily),
                                color = if (isColActive) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                                fontWeight = FontWeight.Bold,
                            )
                        }
                    }
                }

                // Body Rows
                for (a in 1..10) {
                    Row(horizontalArrangement = Arrangement.spacedBy(4.dp)) {
                        val isRowActive = a == selectedA
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .clip(RoundedCornerShape(8.dp))
                                .background(if (isRowActive) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.surfaceVariant),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(
                                text = "$a",
                                style = MaterialTheme.typography.labelMedium.copy(fontFamily = MathMonoFontFamily),
                                color = if (isRowActive) Color.White else MaterialTheme.colorScheme.onSurfaceVariant,
                                fontWeight = FontWeight.Bold,
                            )
                        }

                        for (b in 1..10) {
                            val key = "${minOf(a, b)}_x_${maxOf(a, b)}"
                            val pair = masteryMap[key]
                            val isSelected = a == selectedA && b == selectedB
                            val isMirror = a == selectedB && b == selectedA && !isSelected
                            val isCrosshair = (a == selectedA || b == selectedB) && !isSelected
                            val matchesFilter = when (highlightFilter) {
                                0 -> true
                                11 -> a == b
                                12 -> pair != null && pair.wrongCount > pair.correctCount
                                else -> a == highlightFilter || b == highlightFilter
                            }

                            val bg = when {
                                isSelected -> MaterialTheme.colorScheme.primary
                                isMirror -> studyColors.indigoContainer
                                isCrosshair -> MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f)
                                highlightFilter != 0 && !matchesFilter -> MaterialTheme.colorScheme.surfaceContainerLow.copy(alpha = 0.35f)
                                pair != null && pair.wrongCount > pair.correctCount -> MaterialTheme.colorScheme.errorContainer
                                pair != null && pair.correctCount >= 2 -> studyColors.successContainer
                                highlightFilter == 11 && a == b -> studyColors.indigoContainer
                                highlightFilter in 2..9 && matchesFilter -> MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f)
                                a == b -> MaterialTheme.colorScheme.surfaceContainerHigh
                                else -> MaterialTheme.colorScheme.surfaceContainerLow
                            }
                            val fg = when {
                                isSelected -> Color.White
                                isMirror -> studyColors.indigo
                                highlightFilter != 0 && !matchesFilter -> MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.35f)
                                pair != null && pair.wrongCount > pair.correctCount -> MaterialTheme.colorScheme.error
                                pair != null && pair.correctCount >= 2 -> studyColors.success
                                else -> MaterialTheme.colorScheme.onSurface
                            }
                            Box(
                                modifier = Modifier
                                    .size(34.dp)
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(bg)
                                    .then(
                                        if (isSelected) Modifier.border(2.dp, Color(0xFFFFC57A), RoundedCornerShape(8.dp))
                                        else Modifier
                                    )
                                    .clickable { onSelectCell(a, b) },
                                contentAlignment = Alignment.Center,
                            ) {
                                Text(
                                    text = "${a * b}",
                                    style = MaterialTheme.typography.labelSmall.copy(fontFamily = MathMonoFontFamily),
                                    color = fg,
                                    fontWeight = if (isSelected || isMirror || a == b) FontWeight.Bold else FontWeight.Medium,
                                )
                            }
                        }
                    }
                }
            }
        }

        // Legend row
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
        ) {
            LegendDot(studyColors.successContainer, "Biliyorum")
            LegendDot(MaterialTheme.colorScheme.errorContainer, "Tekrar Et")
            LegendDot(studyColors.indigoContainer, "Tersi (a×b)")
            LegendDot(MaterialTheme.colorScheme.secondaryContainer, "Satır/Sütun")
        }
    }
}

@Composable
private fun LegendDot(color: Color, label: String) {
    Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp)) {
        Box(Modifier.size(12.dp).clip(RoundedCornerShape(4.dp)).background(color))
        Text(label, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}

@Composable
private fun FlashcardModeView(
    focusNumber: Int,
    masteryMap: Map<String, MultiplicationPairEntity>,
    onChangeFocus: (Int) -> Unit,
    onRecordResult: (Int, Int, Boolean) -> Unit,
) {
    val studyColors = LocalStudyColors.current
    var cardA by remember(focusNumber) { mutableIntStateOf(if (focusNumber in 2..9) focusNumber else Random.nextInt(2, 10)) }
    var cardB by remember(focusNumber) { mutableIntStateOf(Random.nextInt(2, 10)) }
    var flipped by remember { mutableStateOf(false) }

    val scaleX by animateFloatAsState(
        targetValue = if (flipped) 1f else 0.999f,
        animationSpec = tween(250),
        label = "card_pop",
    )

    fun nextCard() {
        flipped = false
        val weakList = masteryMap.values.filter { it.wrongCount > it.correctCount }
        if (focusNumber == 12 && weakList.isNotEmpty()) {
            val pick = weakList.random()
            cardA = pick.a
            cardB = pick.b
        } else {
            cardA = if (focusNumber in 2..9) focusNumber else Random.nextInt(2, 10)
            cardB = Random.nextInt(2, 10)
        }
    }

    Column(
        modifier = Modifier.fillMaxWidth().widthIn(max = 520.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        FocusTableSelector(focusNumber = focusNumber, onChangeFocus = onChangeFocus)

        Card(
            onClick = { flipped = !flipped },
            shape = MaterialTheme.shapes.extraLarge,
            elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp)
                .graphicsLayer { this.scaleX = scaleX }
                .testTag("mult_flashcard"),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(if (flipped) studyColors.indigoGradient else studyColors.heroGradient)
                    .padding(24.dp),
                contentAlignment = Alignment.Center,
            ) {
                if (!flipped) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        SoftPillBadge("Cevabı görmek için dokun", Color.White.copy(alpha = 0.2f), Color.White, icon = Icons.Rounded.Flip)
                        Text(
                            text = "$cardA × $cardB",
                            style = MaterialTheme.typography.displaySmall.copy(fontFamily = MathMonoFontFamily),
                            color = Color.White,
                            fontWeight = FontWeight.ExtraBold,
                        )
                    }
                } else {
                    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        Text(
                            text = "$cardA × $cardB = ${cardA * cardB}",
                            style = MaterialTheme.typography.displaySmall.copy(fontFamily = MathMonoFontFamily),
                            color = Color.White,
                            fontWeight = FontWeight.ExtraBold,
                        )
                        Text(
                            text = trickForMultiplication(cardA, cardB),
                            style = MaterialTheme.typography.bodyMedium,
                            color = Color.White.copy(alpha = 0.92f),
                            textAlign = TextAlign.Center,
                        )
                    }
                }
            }
        }

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            OutlinedButton(
                onClick = {
                    onRecordResult(cardA, cardB, false)
                    nextCard()
                },
                modifier = Modifier.weight(1f).height(54.dp),
                shape = MaterialTheme.shapes.medium,
                border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.error.copy(alpha = 0.6f)),
                colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.error),
            ) {
                Icon(Icons.Rounded.Refresh, null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(6.dp))
                Text("Tekrar Et")
            }
            Button(
                onClick = {
                    onRecordResult(cardA, cardB, true)
                    nextCard()
                },
                modifier = Modifier.weight(1f).height(54.dp),
                shape = MaterialTheme.shapes.medium,
                colors = ButtonDefaults.buttonColors(containerColor = studyColors.success),
            ) {
                Icon(Icons.Rounded.CheckCircle, null, modifier = Modifier.size(18.dp))
                Spacer(Modifier.width(6.dp))
                Text("Biliyorum!")
            }
        }
    }
}

@Composable
private fun MultiplicationQuizView(
    focusNumber: Int,
    bestQuizScore: Int,
    masteryMap: Map<String, MultiplicationPairEntity>,
    onChangeFocus: (Int) -> Unit,
    onRecordPairResult: (Int, Int, Boolean) -> Unit,
    onUpdateBest: (Int) -> Unit,
) {
    val studyColors = LocalStudyColors.current
    var quizA by remember(focusNumber) { mutableIntStateOf(if (focusNumber in 2..9) focusNumber else Random.nextInt(2, 10)) }
    var quizB by remember(focusNumber) { mutableIntStateOf(Random.nextInt(2, 10)) }
    var lastResult by remember { mutableStateOf<Boolean?>(null) }
    var lastTrick by remember { mutableStateOf("") }
    var streak by remember { mutableIntStateOf(0) }

    val options = remember(quizA, quizB) {
        val ans = quizA * quizB
        val set = mutableSetOf(ans)
        while (set.size < 4) {
            val cand = ans + listOf(-quizA, quizA, -quizB, quizB, -2, 2, 1, -1).random()
            if (cand > 0) set.add(cand)
        }
        set.shuffled()
    }

    Column(
        modifier = Modifier.fillMaxWidth().widthIn(max = 520.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        FocusTableSelector(focusNumber = focusNumber, onChangeFocus = onChangeFocus)

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            SoftPillBadge("Seri: $streak", studyColors.warningContainer, studyColors.warning, icon = Icons.Rounded.Whatshot)
            SoftPillBadge("En İyi: $bestQuizScore", studyColors.successContainer, studyColors.success)
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.extraLarge,
            elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(studyColors.heroGradient)
                    .padding(vertical = 36.dp, horizontal = 16.dp),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = "$quizA × $quizB = ?",
                    style = MaterialTheme.typography.displaySmall.copy(fontFamily = MathMonoFontFamily),
                    color = Color.White,
                    fontWeight = FontWeight.ExtraBold,
                )
            }
        }

        options.chunked(2).forEach { pair ->
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                pair.forEach { opt ->
                    Button(
                        onClick = {
                            val ok = opt == quizA * quizB
                            lastResult = ok
                            lastTrick = trickForMultiplication(quizA, quizB)
                            onRecordPairResult(quizA, quizB, ok)
                            if (ok) {
                                streak++
                                if (streak > bestQuizScore) onUpdateBest(streak)
                                val weakList = masteryMap.values.filter { it.wrongCount > it.correctCount }
                                if (focusNumber == 12 && weakList.isNotEmpty()) {
                                    val pick = weakList.random()
                                    quizA = pick.a
                                    quizB = pick.b
                                } else {
                                    quizA = if (focusNumber in 2..9) focusNumber else Random.nextInt(2, 10)
                                    quizB = Random.nextInt(2, 10)
                                }
                            } else {
                                streak = 0
                            }
                        },
                        modifier = Modifier.weight(1f).height(64.dp),
                        shape = MaterialTheme.shapes.large,
                    ) {
                        Text("$opt", style = MaterialTheme.typography.headlineSmall.copy(fontFamily = MathMonoFontFamily))
                    }
                }
            }
        }

        lastResult?.let { ok ->
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = MaterialTheme.shapes.medium,
                color = if (ok) studyColors.successContainer else MaterialTheme.colorScheme.errorContainer,
            ) {
                Text(
                    text = if (ok) "Harika, doğru! Devam edelim." else "Tekrar dene! İpucu: $lastTrick",
                    style = MaterialTheme.typography.bodyMedium,
                    color = if (ok) studyColors.success else MaterialTheme.colorScheme.error,
                    fontWeight = FontWeight.SemiBold,
                    modifier = Modifier.padding(14.dp),
                    textAlign = TextAlign.Center,
                )
            }
        }
    }
}

@Composable
private fun FocusTableSelector(
    focusNumber: Int,
    onChangeFocus: (Int) -> Unit,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .horizontalScroll(rememberScrollState()),
        horizontalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        FilterChip(selected = focusNumber == 0, onClick = { onChangeFocus(0) }, label = { Text("Karışık") })
        FilterChip(selected = focusNumber == 12, onClick = { onChangeFocus(12) }, label = { Text("Zayıflar") })
        for (n in 2..9) {
            FilterChip(
                selected = focusNumber == n,
                onClick = { onChangeFocus(n) },
                label = { Text("${n}'ler") },
            )
        }
    }
}
