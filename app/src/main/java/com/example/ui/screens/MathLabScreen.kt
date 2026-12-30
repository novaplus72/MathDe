package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.ui.components.TopBarHeader
import com.example.ui.theme.LocalStudyColors
import com.example.ui.theme.MathMonoFontFamily
import kotlin.math.abs

private enum class LabMode(val label: String) {
    REMAINDER("Kalanlı Bölme"),
    PLACE_VALUE("Basamaklar"),
    NEGATIVES("İşaret Pusulası"),
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun MathLabScreen(onBack: () -> Unit) {
    BackHandler { onBack() }
    var mode by remember { mutableStateOf(LabMode.REMAINDER) }

    Scaffold(
        topBar = {
            TopBarHeader(
                title = "Matematik Atölyesi",
                subtitle = "Dokun, kaydır ve mantığını canlı gör!",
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
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp, Alignment.CenterHorizontally),
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                LabMode.entries.forEach { m ->
                    FilterChip(
                        selected = mode == m,
                        onClick = { mode = m },
                        label = { Text(m.label) },
                    )
                }
            }

            AnimatedContent(
                targetState = mode,
                transitionSpec = { fadeIn() togetherWith fadeOut() },
                label = "lab_mode",
            ) { current ->
                when (current) {
                    LabMode.REMAINDER -> RemainderLab()
                    LabMode.PLACE_VALUE -> PlaceValueLab()
                    LabMode.NEGATIVES -> NegativesLab()
                }
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun RemainderLab() {
    val studyColors = LocalStudyColors.current
    var dividendF by remember { mutableFloatStateOf(23f) }
    var divisorF by remember { mutableFloatStateOf(5f) }
    val dividend = dividendF.toInt()
    val divisor = divisorF.toInt().coerceAtLeast(2)
    val quotient = dividend / divisor
    val remainder = dividend % divisor

    Column(
        modifier = Modifier.fillMaxWidth().widthIn(max = 580.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.extraLarge,
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(studyColors.heroGradient)
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Text(
                    text = "$dividend ÷ $divisor  =  $quotient  (kalan $remainder)",
                    style = MaterialTheme.typography.headlineSmall.copy(fontFamily = MathMonoFontFamily),
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                )
                Text(
                    text = "Sağlama: $divisor × $quotient + $remainder = $dividend   •   $remainder < $divisor ✓",
                    style = MaterialTheme.typography.bodySmall.copy(fontFamily = MathMonoFontFamily),
                    color = Color.White.copy(alpha = 0.9f),
                )
            }
        }

        // Visual groups
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.large,
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        ) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text("Görsel Gruplama", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    repeat(quotient.coerceAtMost(12)) { gIdx ->
                        Column(
                            modifier = Modifier
                                .clip(RoundedCornerShape(12.dp))
                                .background(MaterialTheme.colorScheme.primaryContainer)
                                .padding(8.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                        ) {
                            Text("G${gIdx + 1}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onPrimaryContainer)
                            Spacer(Modifier.height(4.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(3.dp)) {
                                repeat(divisor.coerceAtMost(9)) {
                                    Box(Modifier.size(8.dp).clip(CircleShape).background(MaterialTheme.colorScheme.primary))
                                }
                            }
                        }
                    }
                    if (remainder > 0) {
                        Column(
                            modifier = Modifier
                                .clip(RoundedCornerShape(12.dp))
                                .background(MaterialTheme.colorScheme.secondaryContainer)
                                .padding(8.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                        ) {
                            Text("Kalan", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSecondaryContainer)
                            Spacer(Modifier.height(4.dp))
                            Row(horizontalArrangement = Arrangement.spacedBy(3.dp)) {
                                repeat(remainder) {
                                    Box(Modifier.size(8.dp).clip(CircleShape).background(MaterialTheme.colorScheme.secondary))
                                }
                            }
                        }
                    }
                }
                if (quotient > 12) {
                    Text("(İlk 12 grup gösterildi; toplam $quotient tam grup var.)", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                }
            }
        }

        SliderCard("Bölünen (A): $dividend", dividendF, 6f..45f) { dividendF = it }
        SliderCard("Bölen (B): $divisor", divisorF, 2f..9f) { divisorF = it }
    }
}

@Composable
private fun PlaceValueLab() {
    val studyColors = LocalStudyColors.current
    var numberF by remember { mutableFloatStateOf(2475f) }
    val n = numberF.toInt()
    val thousands = n / 1000
    val hundreds = (n % 1000) / 100
    val tens = (n % 100) / 10
    val ones = n % 10

    Column(
        modifier = Modifier.fillMaxWidth().widthIn(max = 580.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        Card(modifier = Modifier.fillMaxWidth(), shape = MaterialTheme.shapes.extraLarge) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(studyColors.indigoGradient)
                    .padding(22.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text(
                    text = "$n",
                    style = MaterialTheme.typography.displaySmall.copy(fontFamily = MathMonoFontFamily),
                    color = Color.White,
                    fontWeight = FontWeight.ExtraBold,
                )
                Text(
                    text = "${thousands * 1000} + ${hundreds * 100} + ${tens * 10} + $ones",
                    style = MaterialTheme.typography.titleMedium.copy(fontFamily = MathMonoFontFamily),
                    color = Color.White.copy(alpha = 0.9f),
                )
            }
        }

        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            PVTile("Binler", thousands, thousands * 1000, studyColors.indigoContainer, studyColors.indigo, Modifier.weight(1f))
            PVTile("Yüzler", hundreds, hundreds * 100, MaterialTheme.colorScheme.primaryContainer, MaterialTheme.colorScheme.primary, Modifier.weight(1f))
            PVTile("Onlar", tens, tens * 10, MaterialTheme.colorScheme.secondaryContainer, MaterialTheme.colorScheme.secondary, Modifier.weight(1f))
            PVTile("Birler", ones, ones, studyColors.successContainer, studyColors.success, Modifier.weight(1f))
        }

        val lastTwo = tens * 10 + ones
        val swappedTwo = ones * 10 + tens
        Surface(
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.large,
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        ) {
            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                Text("Son İki Basamak Testi (ab & ba)", style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
                Text(
                    text = "$lastTwo + $swappedTwo = ${lastTwo + swappedTwo}   (11 × ${tens + ones})",
                    style = MaterialTheme.typography.bodyMedium.copy(fontFamily = MathMonoFontFamily),
                    color = MaterialTheme.colorScheme.primary,
                )
                Text(
                    text = "|$lastTwo − $swappedTwo| = ${abs(lastTwo - swappedTwo)}   (9 × ${abs(tens - ones)})",
                    style = MaterialTheme.typography.bodyMedium.copy(fontFamily = MathMonoFontFamily),
                    color = MaterialTheme.colorScheme.secondary,
                )
            }
        }

        SliderCard("Sayıyı Değiştir: $n", numberF, 100f..9999f) { numberF = it }
    }
}

@Composable
private fun PVTile(label: String, digit: Int, value: Int, bg: Color, fg: Color, modifier: Modifier) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(bg)
            .padding(vertical = 12.dp, horizontal = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(label, style = MaterialTheme.typography.labelSmall, color = fg)
        Text("$digit", style = MaterialTheme.typography.headlineMedium.copy(fontFamily = MathMonoFontFamily), color = fg, fontWeight = FontWeight.ExtraBold)
        Text("$value", style = MaterialTheme.typography.labelMedium.copy(fontFamily = MathMonoFontFamily), color = fg.copy(alpha = 0.85f))
    }
}

@Composable
private fun NegativesLab() {
    val studyColors = LocalStudyColors.current
    var aF by remember { mutableFloatStateOf(-4f) }
    var bF by remember { mutableFloatStateOf(7f) }
    val a = aF.toInt()
    val b = bF.toInt()
    fun fmt(x: Int) = if (x < 0) "−${abs(x)}" else "$x"
    fun wrap(x: Int) = if (x < 0) "(${fmt(x)})" else "$x"

    Column(
        modifier = Modifier.fillMaxWidth().widthIn(max = 580.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        Card(modifier = Modifier.fillMaxWidth(), shape = MaterialTheme.shapes.extraLarge) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(studyColors.accentGradient)
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(6.dp),
            ) {
                Text("A = ${fmt(a)}   •   B = ${fmt(b)}", style = MaterialTheme.typography.headlineSmall.copy(fontFamily = MathMonoFontFamily), color = Color.White, fontWeight = FontWeight.Bold)
                Text(
                    text = if (a < 0) "${abs(a)} TL borç ile başla" else "$a TL artı bakiye ile başla",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White.copy(alpha = 0.92f),
                )
            }
        }

        OpResultCard("Toplama", "${wrap(a)} + ${wrap(b)}", fmt(a + b), studyColors.successContainer, studyColors.success)
        OpResultCard("Çıkarma", "${wrap(a)} − ${wrap(b)}", fmt(a - b), studyColors.indigoContainer, studyColors.indigo)
        OpResultCard(
            "Çarpma",
            "${wrap(a)} × ${wrap(b)}",
            fmt(a * b),
            if (a * b >= 0) studyColors.successContainer else MaterialTheme.colorScheme.errorContainer,
            if (a * b >= 0) studyColors.success else MaterialTheme.colorScheme.error,
        )

        SliderCard("A Sayısı: ${fmt(a)}", aF, -10f..10f) { aF = it }
        SliderCard("B Sayısı: ${fmt(b)}", bF, -10f..10f) { bF = it }
    }
}

@Composable
private fun OpResultCard(title: String, expr: String, result: String, bg: Color, fg: Color) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        color = bg,
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column {
                Text(title, style = MaterialTheme.typography.labelMedium, color = fg)
                Text(expr, style = MaterialTheme.typography.titleMedium.copy(fontFamily = MathMonoFontFamily), color = fg)
            }
            Text("= $result", style = MaterialTheme.typography.headlineSmall.copy(fontFamily = MathMonoFontFamily), fontWeight = FontWeight.ExtraBold, color = fg)
        }
    }
}

@Composable
private fun SliderCard(label: String, value: Float, range: ClosedFloatingPointRange<Float>, onChange: (Float) -> Unit) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
    ) {
        Column(Modifier.padding(horizontal = 16.dp, vertical = 10.dp)) {
            Text(label, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold)
            Slider(value = value, onValueChange = onChange, valueRange = range)
        }
    }
}
