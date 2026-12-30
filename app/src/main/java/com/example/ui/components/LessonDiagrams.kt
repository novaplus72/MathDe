package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.model.VisualDiagramType
import com.example.ui.theme.LocalStudyColors
import com.example.ui.theme.MathMonoFontFamily

@Composable
fun LessonVisualDiagram(
    type: VisualDiagramType,
    modifier: Modifier = Modifier,
) {
    Surface(
        modifier = modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surfaceContainerLow,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
    ) {
        Box(modifier = Modifier.padding(16.dp)) {
            when (type) {
                VisualDiagramType.PLACE_VALUE_BLOCKS -> PlaceValueDiagram()
                VisualDiagramType.ADDITION_MAKE_TEN -> AdditionMakeTenDiagram()
                VisualDiagramType.MULTIPLICATION_GROUPS -> MultiplicationGroupsDiagram()
                VisualDiagramType.DIVISION_REMAINDER -> DivisionRemainderDiagram()
                VisualDiagramType.ORDER_OF_OPERATIONS_LADDER -> OrderLadderDiagram()
                VisualDiagramType.NESTED_PARENTHESES -> NestedParenthesesDiagram()
                VisualDiagramType.NUMBER_LINE_NEGATIVE -> NumberLineDiagram()
                VisualDiagramType.SIGN_RULES_GRID -> SignRulesDiagram()
                VisualDiagramType.MENTAL_MATH_BRIDGES -> MentalMathBridgesDiagram()
                VisualDiagramType.BALANCE_CHECK_SCALE -> BalanceCheckDiagram()
                VisualDiagramType.PARITY_RULES_VISUAL -> ParityRulesDiagram()
                VisualDiagramType.DIVISIBILITY_TRICKS_CHART -> DivisibilityTricksDiagram()
                VisualDiagramType.EBOB_EKOK_LADDER -> EbobEkokDiagram()
                VisualDiagramType.FRACTION_BARS -> FractionBarsDiagram()
                VisualDiagramType.FRACTION_OPERATIONS -> FractionOperationsDiagram()
                VisualDiagramType.DECIMAL_SHIFT_ARROW -> DecimalShiftDiagram()
                VisualDiagramType.INEQUALITY_RANGE -> InequalityRangeDiagram()
                VisualDiagramType.ABSOLUTE_VALUE_DISTANCE -> AbsoluteValueDistanceDiagram()
            }
        }
    }
}

@Composable
private fun PlaceValueDiagram() {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "347 Sayısının Açılımı",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary,
        )
        Spacer(Modifier.height(12.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            PlaceBox("3", "Yüzler", "3 × 100\n= 300", MaterialTheme.colorScheme.primaryContainer, MaterialTheme.colorScheme.onPrimaryContainer, Modifier.weight(1f))
            PlaceBox("4", "Onlar", "4 × 10\n= 40", MaterialTheme.colorScheme.secondaryContainer, MaterialTheme.colorScheme.onSecondaryContainer, Modifier.weight(1f))
            PlaceBox("7", "Birler", "7 × 1\n= 7", MaterialTheme.colorScheme.tertiaryContainer, MaterialTheme.colorScheme.onTertiaryContainer, Modifier.weight(1f))
        }
        Spacer(Modifier.height(10.dp))
        Text(
            text = "300 + 40 + 7 = 347",
            style = MaterialTheme.typography.titleMedium.copy(fontFamily = MathMonoFontFamily),
            color = MaterialTheme.colorScheme.onSurface,
        )
    }
}

@Composable
private fun PlaceBox(
    digit: String,
    label: String,
    valueText: String,
    bg: androidx.compose.ui.graphics.Color,
    fg: androidx.compose.ui.graphics.Color,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(14.dp))
            .background(bg)
            .padding(vertical = 10.dp, horizontal = 6.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(text = digit, style = MaterialTheme.typography.headlineMedium, color = fg, fontWeight = FontWeight.Bold)
        Text(text = label, style = MaterialTheme.typography.labelMedium, color = fg.copy(alpha = 0.85f))
        Spacer(Modifier.height(4.dp))
        Text(text = valueText, style = MaterialTheme.typography.bodySmall, color = fg, textAlign = TextAlign.Center)
    }
}

@Composable
private fun AdditionMakeTenDiagram() {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "Yuvarla ve Dengele: 39 + 26",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary,
        )
        Spacer(Modifier.height(12.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center,
        ) {
            DiagramChip("39  (+1)", MaterialTheme.colorScheme.primaryContainer, MaterialTheme.colorScheme.onPrimaryContainer)
            Text("  +  ", style = MaterialTheme.typography.titleLarge)
            DiagramChip("26  (−1)", MaterialTheme.colorScheme.secondaryContainer, MaterialTheme.colorScheme.onSecondaryContainer)
        }
        Spacer(Modifier.height(8.dp))
        Text("↓  1 ödünç verince  ↓", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
        Spacer(Modifier.height(8.dp))
        Row(verticalAlignment = Alignment.CenterVertically) {
            DiagramChip("40", MaterialTheme.colorScheme.tertiaryContainer, MaterialTheme.colorScheme.onTertiaryContainer)
            Text("  +  ", style = MaterialTheme.typography.titleLarge)
            DiagramChip("25", MaterialTheme.colorScheme.tertiaryContainer, MaterialTheme.colorScheme.onTertiaryContainer)
            Text("  =  ", style = MaterialTheme.typography.titleLarge)
            DiagramChip("65", MaterialTheme.colorScheme.primary, MaterialTheme.colorScheme.onPrimary)
        }
    }
}

@Composable
private fun MultiplicationGroupsDiagram() {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "3 × 4 = 3 grup, her grupta 4 tane",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary,
        )
        Spacer(Modifier.height(12.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly,
        ) {
            repeat(3) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.4f)),
                ) {
                    Column(modifier = Modifier.padding(10.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        repeat(2) {
                            Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                                Box(Modifier.size(14.dp).clip(CircleShape).background(MaterialTheme.colorScheme.primary))
                                Box(Modifier.size(14.dp).clip(CircleShape).background(MaterialTheme.colorScheme.primary))
                            }
                        }
                    }
                }
            }
        }
        Spacer(Modifier.height(10.dp))
        Text(
            text = "4 + 4 + 4 = 12",
            style = MaterialTheme.typography.titleMedium.copy(fontFamily = MathMonoFontFamily),
            color = MaterialTheme.colorScheme.onSurface,
        )
    }
}

@Composable
private fun DivisionRemainderDiagram() {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "14 ÷ 4 = 3 grup + 2 kalan",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary,
        )
        Spacer(Modifier.height(12.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            repeat(3) { i ->
                Column(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(12.dp))
                        .background(MaterialTheme.colorScheme.primaryContainer)
                        .padding(8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text("Grup ${i + 1}", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onPrimaryContainer)
                    Spacer(Modifier.height(4.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(3.dp)) {
                        repeat(4) {
                            Box(Modifier.size(9.dp).clip(CircleShape).background(MaterialTheme.colorScheme.primary))
                        }
                    }
                }
            }
            Column(
                modifier = Modifier
                    .clip(RoundedCornerShape(12.dp))
                    .background(MaterialTheme.colorScheme.secondaryContainer)
                    .padding(horizontal = 10.dp, vertical = 8.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Text("Kalan", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSecondaryContainer)
                Spacer(Modifier.height(4.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(3.dp)) {
                    repeat(2) {
                        Box(Modifier.size(9.dp).clip(CircleShape).background(MaterialTheme.colorScheme.secondary))
                    }
                }
            }
        }
        Spacer(Modifier.height(8.dp))
        Text(
            text = "4 × 3 + 2 = 14  (Kalan 2 < Bölen 4 ✓)",
            style = MaterialTheme.typography.bodySmall.copy(fontFamily = MathMonoFontFamily),
            color = MaterialTheme.colorScheme.onSurface,
        )
    }
}

@Composable
private fun OrderLadderDiagram() {
    Column(modifier = Modifier.fillMaxWidth(), verticalArrangement = Arrangement.spacedBy(8.dp)) {
        Text(
            text = "Öncelik Merdiveni (Yukarıdan Aşağıya)",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary,
        )
        LadderStep("1", "Parantez İçi  ( )  [ ]", "Önce burası!", MaterialTheme.colorScheme.secondaryContainer, MaterialTheme.colorScheme.onSecondaryContainer)
        LadderStep("2", "Çarpma & Bölme  ×  ÷", "Soldan sağa", MaterialTheme.colorScheme.primaryContainer, MaterialTheme.colorScheme.onPrimaryContainer)
        LadderStep("3", "Toplama & Çıkarma  +  −", "Soldan sağa", MaterialTheme.colorScheme.tertiaryContainer, MaterialTheme.colorScheme.onTertiaryContainer)
    }
}

@Composable
private fun LadderStep(
    num: String,
    title: String,
    tag: String,
    bg: androidx.compose.ui.graphics.Color,
    fg: androidx.compose.ui.graphics.Color,
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(bg)
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(26.dp)
                    .clip(CircleShape)
                    .background(fg.copy(alpha = 0.16f)),
                contentAlignment = Alignment.Center,
            ) {
                Text(num, style = MaterialTheme.typography.labelLarge, color = fg)
            }
            Spacer(Modifier.width(10.dp))
            Text(title, style = MaterialTheme.typography.titleSmall, color = fg)
        }
        Text(tag, style = MaterialTheme.typography.labelSmall, color = fg.copy(alpha = 0.85f))
    }
}

@Composable
private fun NestedParenthesesDiagram() {
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "En İçten Dışa Doğru Çöz",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary,
        )
        Spacer(Modifier.height(10.dp))
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .clip(RoundedCornerShape(14.dp))
                .background(MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f))
                .padding(12.dp),
            contentAlignment = Alignment.Center,
        ) {
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text("3. Adım: 2 × 5 = 10", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onPrimaryContainer)
                Spacer(Modifier.height(6.dp))
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(12.dp))
                        .background(MaterialTheme.colorScheme.tertiaryContainer)
                        .padding(horizontal = 18.dp, vertical = 8.dp),
                    contentAlignment = Alignment.Center,
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text("2. Adım: [10 − 5 = 5]", style = MaterialTheme.typography.labelMedium, color = MaterialTheme.colorScheme.onTertiaryContainer)
                        Spacer(Modifier.height(6.dp))
                        Box(
                            modifier = Modifier
                                .clip(RoundedCornerShape(10.dp))
                                .background(MaterialTheme.colorScheme.secondaryContainer)
                                .padding(horizontal = 14.dp, vertical = 6.dp),
                        ) {
                            Text("1. Adım: (3 + 2 = 5)", style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.onSecondaryContainer)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun NumberLineDiagram() {
    val axisColor = MaterialTheme.colorScheme.onSurfaceVariant
    val primary = MaterialTheme.colorScheme.primary
    val accent = MaterialTheme.colorScheme.secondary
    val studyColors = LocalStudyColors.current

    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "Sayı Doğrusu: (−4) + 7 = +3",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary,
        )
        Spacer(Modifier.height(10.dp))
        Canvas(
            modifier = Modifier
                .fillMaxWidth()
                .height(68.dp),
        ) {
            val y = size.height * 0.65f
            val pad = 20.dp.toPx()
            val span = size.width - 2 * pad
            // Axis
            drawLine(axisColor, Offset(pad, y), Offset(size.width - pad, y), strokeWidth = 4f, cap = StrokeCap.Round)
            // Ticks -5 to +5
            val steps = 10
            for (i in 0..steps) {
                val tx = pad + (span * i / steps)
                val isZero = i == 5
                drawLine(
                    color = if (isZero) primary else axisColor,
                    start = Offset(tx, y - if (isZero) 12.dp.toPx() else 6.dp.toPx()),
                    end = Offset(tx, y + if (isZero) 12.dp.toPx() else 6.dp.toPx()),
                    strokeWidth = if (isZero) 5f else 3f,
                )
            }
            // Jump arc from -4 (i=1) to +3 (i=8)
            val startX = pad + span * 1f / steps
            val endX = pad + span * 8f / steps
            val midX = (startX + endX) / 2f
            val path = Path().apply {
                moveTo(startX, y - 6.dp.toPx())
                quadraticTo(midX, 2.dp.toPx(), endX, y - 6.dp.toPx())
            }
            drawPath(path, accent, style = androidx.compose.ui.graphics.drawscope.Stroke(width = 5f, cap = StrokeCap.Round))
            drawCircle(accent, radius = 7.dp.toPx(), center = Offset(startX, y))
            drawCircle(studyColors.success, radius = 8.dp.toPx(), center = Offset(endX, y))
        }
        Row(modifier = Modifier.fillMaxWidth().padding(horizontal = 8.dp), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("−5", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text("−4", style = MaterialTheme.typography.labelMedium, color = accent, fontWeight = FontWeight.Bold)
            Text("0", style = MaterialTheme.typography.labelMedium, color = primary, fontWeight = FontWeight.Bold)
            Text("+3", style = MaterialTheme.typography.labelMedium, color = studyColors.success, fontWeight = FontWeight.Bold)
            Text("+5", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
private fun SignRulesDiagram() {
    val studyColors = LocalStudyColors.current
    Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = "Çarpma & Bölmede İşaret Kuralları",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary,
        )
        Spacer(Modifier.height(10.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            SignCard("(+) ile (+)", "Sonuç: +", studyColors.successContainer, studyColors.success, Modifier.weight(1f))
            SignCard("(−) ile (−)", "Sonuç: +", studyColors.successContainer, studyColors.success, Modifier.weight(1f))
        }
        Spacer(Modifier.height(8.dp))
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            SignCard("(+) ile (−)", "Sonuç: −", MaterialTheme.colorScheme.errorContainer, MaterialTheme.colorScheme.error, Modifier.weight(1f))
            SignCard("(−) ile (+)", "Sonuç: −", MaterialTheme.colorScheme.errorContainer, MaterialTheme.colorScheme.error, Modifier.weight(1f))
        }
    }
}

@Composable
private fun SignCard(
    expr: String,
    result: String,
    bg: androidx.compose.ui.graphics.Color,
    fg: androidx.compose.ui.graphics.Color,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(bg)
            .padding(vertical = 10.dp, horizontal = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(expr, style = MaterialTheme.typography.titleSmall.copy(fontFamily = MathMonoFontFamily), color = fg)
        Text(result, style = MaterialTheme.typography.labelMedium, color = fg, fontWeight = FontWeight.Bold)
    }
}

@Composable
private fun DiagramChip(
    text: String,
    bg: androidx.compose.ui.graphics.Color,
    fg: androidx.compose.ui.graphics.Color,
) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(10.dp))
            .background(bg)
            .padding(horizontal = 12.dp, vertical = 8.dp),
    ) {
        Text(text, style = MaterialTheme.typography.titleSmall.copy(fontFamily = MathMonoFontFamily), color = fg)
    }
}

@Composable
private fun MentalMathBridgesDiagram() {
    val studyColors = LocalStudyColors.current
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "100'e Tamamlayan Köprüler: 37 + 58 + 63",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary,
        )
        Spacer(Modifier.height(12.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(14.dp))
                    .background(studyColors.indigoContainer)
                    .padding(vertical = 10.dp),
                contentAlignment = Alignment.Center,
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("37 + 63", style = MaterialTheme.typography.titleSmall.copy(fontFamily = MathMonoFontFamily), color = studyColors.onIndigoContainer)
                    Text("= 100", style = MaterialTheme.typography.titleMedium.copy(fontFamily = MathMonoFontFamily), fontWeight = FontWeight.Bold, color = studyColors.indigo)
                }
            }
            Text("+", style = MaterialTheme.typography.headlineSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Box(
                modifier = Modifier
                    .weight(0.8f)
                    .clip(RoundedCornerShape(14.dp))
                    .background(MaterialTheme.colorScheme.secondaryContainer)
                    .padding(vertical = 10.dp),
                contentAlignment = Alignment.Center,
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("kalan", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSecondaryContainer)
                    Text("58", style = MaterialTheme.typography.titleMedium.copy(fontFamily = MathMonoFontFamily), fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.secondary)
                }
            }
        }
        Spacer(Modifier.height(10.dp))
        Box(
            modifier = Modifier
                .clip(RoundedCornerShape(50))
                .background(studyColors.successContainer)
                .padding(horizontal = 16.dp, vertical = 6.dp),
        ) {
            Text(
                text = "100 + 58 = 158  (Kalemsiz 2 saniye!)",
                style = MaterialTheme.typography.labelLarge.copy(fontFamily = MathMonoFontFamily),
                color = studyColors.success,
            )
        }
    }
}

@Composable
private fun BalanceCheckDiagram() {
    val studyColors = LocalStudyColors.current
    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
        Text(
            text = "Odalara Ayır ve Kontrol Et",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary,
        )
        Spacer(Modifier.height(12.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            RoomBox("Oda 1", "18 ÷ 3", "= 6", MaterialTheme.colorScheme.primaryContainer, MaterialTheme.colorScheme.onPrimaryContainer, Modifier.weight(1f))
            Text("+", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            RoomBox("Oda 2", "4 × 5", "= 20", studyColors.indigoContainer, studyColors.onIndigoContainer, Modifier.weight(1f))
            Text("−", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
            RoomBox("Oda 3", "2", "= 2", MaterialTheme.colorScheme.secondaryContainer, MaterialTheme.colorScheme.onSecondaryContainer, Modifier.weight(0.8f))
        }
        Spacer(Modifier.height(10.dp))
        Text(
            text = "6 + 20 − 2 = 24",
            style = MaterialTheme.typography.titleMedium.copy(fontFamily = MathMonoFontFamily),
            color = studyColors.success,
            fontWeight = FontWeight.Bold,
        )
    }
}

@Composable
private fun RoomBox(
    label: String,
    expr: String,
    result: String,
    bg: androidx.compose.ui.graphics.Color,
    fg: androidx.compose.ui.graphics.Color,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(bg)
            .padding(vertical = 8.dp, horizontal = 4.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(label, style = MaterialTheme.typography.labelSmall, color = fg.copy(alpha = 0.8f))
        Text(expr, style = MaterialTheme.typography.labelLarge.copy(fontFamily = MathMonoFontFamily), color = fg)
        Text(result, style = MaterialTheme.typography.titleSmall.copy(fontFamily = MathMonoFontFamily), fontWeight = FontWeight.Bold, color = fg)
    }
}

