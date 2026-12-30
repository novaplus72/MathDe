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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.ui.theme.LocalStudyColors
import com.example.ui.theme.MathMonoFontFamily

@Composable
fun ParityRulesDiagram() {
    val studyColors = LocalStudyColors.current
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text(
            text = "Tek & Çift Hızlı Tablo",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary,
        )
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            MiniRuleTile("T + T = Ç", "3 + 5 = 8", studyColors.successContainer, studyColors.success, Modifier.weight(1f))
            MiniRuleTile("T + Ç = T", "3 + 4 = 7", MaterialTheme.colorScheme.secondaryContainer, MaterialTheme.colorScheme.onSecondaryContainer, Modifier.weight(1f))
        }
        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            MiniRuleTile("T × T = T", "3 × 5 = 15", studyColors.indigoContainer, studyColors.onIndigoContainer, Modifier.weight(1f))
            MiniRuleTile("Ç × Her = Ç", "2 × 9 = 18", MaterialTheme.colorScheme.primaryContainer, MaterialTheme.colorScheme.onPrimaryContainer, Modifier.weight(1f))
        }
        Text(
            text = "İpucu: Tek yerine 1, çift yerine 2 koyarak anında dene!",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
        )
    }
}

@Composable
private fun MiniRuleTile(
    title: String,
    example: String,
    bg: Color,
    fg: Color,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(bg)
            .padding(vertical = 10.dp, horizontal = 8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(title, style = MaterialTheme.typography.titleSmall.copy(fontFamily = MathMonoFontFamily), fontWeight = FontWeight.Bold, color = fg)
        Text(example, style = MaterialTheme.typography.labelSmall, color = fg.copy(alpha = 0.85f))
    }
}

@Composable
fun DivisibilityTricksDiagram() {
    val rules = listOf(
        "2" to "Son rakam çift",
        "3" to "Rakamlar toplamı 3'ün katı",
        "4" to "Son 2 rakam 4'ün katı",
        "5" to "Son rakam 0 veya 5",
        "9" to "Rakamlar toplamı 9'un katı",
        "10" to "Son rakam 0",
        "11" to "(+ − + −) toplamı 11'in katı",
    )
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Text(
            text = "Bölünebilme Kısayol Kartı",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.align(Alignment.CenterHorizontally),
        )
        Spacer(Modifier.height(2.dp))
        rules.forEach { (num, desc) ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(MaterialTheme.colorScheme.surface)
                    .padding(horizontal = 10.dp, vertical = 6.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp),
            ) {
                Box(
                    modifier = Modifier
                        .size(28.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primaryContainer),
                    contentAlignment = Alignment.Center,
                ) {
                    Text(
                        text = num,
                        style = MaterialTheme.typography.labelLarge.copy(fontFamily = MathMonoFontFamily),
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        fontWeight = FontWeight.Bold,
                    )
                }
                Text(desc, style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurface)
            }
        }
    }
}

@Composable
fun EbobEkokDiagram() {
    val studyColors = LocalStudyColors.current
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text(
            text = "12 ve 18 İçin EBOB – EKOK Merdiveni",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary,
        )
        Surface(
            shape = RoundedCornerShape(12.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
        ) {
            Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 10.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                LadderRow("12  18", "2 ★")
                LadderRow(" 6   9", "2")
                LadderRow(" 3   9", "3 ★")
                LadderRow(" 1   3", "3")
                LadderRow(" 1   1", "")
            }
        }
        Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            SoftPillBadge(
                text = "EBOB = 2×3 = 6",
                containerColor = studyColors.successContainer,
                contentColor = studyColors.success,
            )
            SoftPillBadge(
                text = "EKOK = 2²×3² = 36",
                containerColor = studyColors.indigoContainer,
                contentColor = studyColors.onIndigoContainer,
            )
        }
        Text(
            text = "★ İkisini birden bölenleri çarp → EBOB | Hepsini çarp → EKOK",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
        )
    }
}

@Composable
private fun LadderRow(left: String, right: String) {
    Row(
        modifier = Modifier.width(150.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Text(left, style = MaterialTheme.typography.bodyMedium.copy(fontFamily = MathMonoFontFamily), color = MaterialTheme.colorScheme.onSurface)
        Text("|  $right", style = MaterialTheme.typography.bodyMedium.copy(fontFamily = MathMonoFontFamily), color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun FractionBarsDiagram() {
    val studyColors = LocalStudyColors.current
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(10.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = "Denk Kesirler: Aynı Bütünün Eşit Parçaları",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary,
        )
        FractionStrip(label = "1/2", filled = 1, total = 2, color = MaterialTheme.colorScheme.primary)
        FractionStrip(label = "2/4", filled = 2, total = 4, color = studyColors.indigo)
        FractionStrip(label = "3/6", filled = 3, total = 6, color = studyColors.success)
        Text(
            text = "1/2 = 2/4 = 3/6  (Pay ve payda aynı sayıyla çarpılırsa değer değişmez!)",
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
        )
    }
}

@Composable
private fun FractionStrip(label: String, filled: Int, total: Int, color: Color) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge.copy(fontFamily = MathMonoFontFamily),
            fontWeight = FontWeight.Bold,
            modifier = Modifier.width(38.dp),
            color = MaterialTheme.colorScheme.onSurface,
        )
        Row(
            modifier = Modifier
                .weight(1f)
                .height(26.dp)
                .clip(RoundedCornerShape(8.dp)),
            horizontalArrangement = Arrangement.spacedBy(2.dp),
        ) {
            repeat(total) { i ->
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(26.dp)
                        .background(if (i < filled) color else MaterialTheme.colorScheme.surfaceVariant),
                )
            }
        }
    }
}

@Composable
fun FractionOperationsDiagram() {
    val studyColors = LocalStudyColors.current
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = "Kesir İşlemlerinde Altın Özet",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary,
        )
        MiniRuleWide("Toplama / Çıkarma", "Paydaları eşitle → sadece payları topla/çıkar", "1/2 + 1/3 = 3/6 + 2/6 = 5/6", MaterialTheme.colorScheme.primaryContainer, MaterialTheme.colorScheme.onPrimaryContainer)
        MiniRuleWide("Çarpma", "Pay×Pay , Payda×Payda (önce sadeleştir!)", "2/3 × 3/5 = 2/5", studyColors.successContainer, studyColors.success)
        MiniRuleWide("Bölme", "İlkini aynen yaz, ikinciyi ters çevirip çarp", "2/3 ÷ 4/5 = 2/3 × 5/4 = 5/6", studyColors.indigoContainer, studyColors.onIndigoContainer)
    }
}

@Composable
private fun MiniRuleWide(title: String, desc: String, eq: String, bg: Color, fg: Color) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(bg)
            .padding(horizontal = 12.dp, vertical = 9.dp),
    ) {
        Text(title, style = MaterialTheme.typography.titleSmall, fontWeight = FontWeight.Bold, color = fg)
        Text(desc, style = MaterialTheme.typography.bodySmall, color = fg.copy(alpha = 0.88f))
        Text(eq, style = MaterialTheme.typography.labelLarge.copy(fontFamily = MathMonoFontFamily), color = fg, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun DecimalShiftDiagram() {
    val studyColors = LocalStudyColors.current
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text(
            text = "Virgül Kaydırma Tekniği",
            style = MaterialTheme.typography.labelLarge,
            color = MaterialTheme.colorScheme.primary,
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(12.dp))
                    .background(MaterialTheme.colorScheme.surface)
                    .padding(10.dp),
                contentAlignment = Alignment.Center,
            ) {
                Text("0,6 ÷ 0,2", style = MaterialTheme.typography.titleMedium.copy(fontFamily = MathMonoFontFamily), fontWeight = FontWeight.Bold)
            }
            Text("→ ×10 →", style = MaterialTheme.typography.labelMedium, color = studyColors.indigo, fontWeight = FontWeight.Bold)
            Box(
                modifier = Modifier
                    .weight(1f)
                    .clip(RoundedCornerShape(12.dp))
                    .background(studyColors.successContainer)
                    .padding(10.dp),
                contentAlignment = Alignment.Center,
            ) {
                Text("6 ÷ 2 = 3", style = MaterialTheme.typography.titleMedium.copy(fontFamily = MathMonoFontFamily), fontWeight = FontWeight.Bold, color = studyColors.success)
            }
        }
        Text(
            text = "Pay ve paydayı aynı sayıda basamak kaydırırsan sonuç değişmez!",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center,
        )
    }
}

@Composable
fun InequalityRangeDiagram() {
    val primary = MaterialTheme.colorScheme.primary
    val surfaceVariant = MaterialTheme.colorScheme.outlineVariant
    val secondary = MaterialTheme.colorScheme.secondary
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text(
            text = "Sayı Doğrusunda Aralık:  −2 < x ≤ 3",
            style = MaterialTheme.typography.labelLarge.copy(fontFamily = MathMonoFontFamily),
            color = primary,
        )
        Canvas(modifier = Modifier.fillMaxWidth().height(46.dp)) {
            val y = size.height / 2f
            val left = 24f
            val right = size.width - 24f
            val step = (right - left) / 6f
            // Base line
            drawLine(surfaceVariant, Offset(left - 12f, y), Offset(right + 12f, y), strokeWidth = 5f, cap = StrokeCap.Round)
            // Highlight segment from -2 (idx 1) to 3 (idx 5)
            val xStart = left + step * 1f
            val xEnd = left + step * 5f
            drawLine(primary, Offset(xStart, y), Offset(xEnd, y), strokeWidth = 9f, cap = StrokeCap.Round)
            // Open circle at -2
            drawCircle(Color.White, radius = 11f, center = Offset(xStart, y))
            drawCircle(secondary, radius = 11f, center = Offset(xStart, y), style = Stroke(width = 5f))
            // Closed circle at 3
            drawCircle(primary, radius = 11f, center = Offset(xEnd, y))
        }
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Text("○  −2 dahil DEĞİL (<)", style = MaterialTheme.typography.labelSmall, color = secondary)
            Text("●  3 DAHİL (≤)", style = MaterialTheme.typography.labelSmall, color = primary, fontWeight = FontWeight.Bold)
        }
    }
}

@Composable
fun AbsoluteValueDistanceDiagram() {
    val studyColors = LocalStudyColors.current
    val primary = MaterialTheme.colorScheme.primary
    val secondary = MaterialTheme.colorScheme.secondary
    val outline = MaterialTheme.colorScheme.outlineVariant
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Text(
            text = "Mutlak Değer = Sıfıra Olan Uzaklık",
            style = MaterialTheme.typography.labelLarge,
            color = primary,
        )
        Canvas(modifier = Modifier.fillMaxWidth().height(50.dp)) {
            val y = size.height * 0.65f
            val left = 24f
            val right = size.width - 24f
            val mid = (left + right) / 2f
            drawLine(outline, Offset(left, y), Offset(right, y), strokeWidth = 5f, cap = StrokeCap.Round)
            // Left distance |-4|
            drawLine(secondary, Offset(left + 20f, y - 18f), Offset(mid, y - 18f), strokeWidth = 6f, cap = StrokeCap.Round)
            drawCircle(secondary, radius = 9f, center = Offset(left + 20f, y))
            // Right distance |+4|
            drawLine(studyColors.success, Offset(mid, y - 18f), Offset(right - 20f, y - 18f), strokeWidth = 6f, cap = StrokeCap.Round)
            drawCircle(studyColors.success, radius = 9f, center = Offset(right - 20f, y))
            // Zero point
            drawCircle(primary, radius = 10f, center = Offset(mid, y))
        }
        Row(
            modifier = Modifier.fillMaxWidth().padding(horizontal = 16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            Text("|−4| = 4 birim", style = MaterialTheme.typography.labelMedium.copy(fontFamily = MathMonoFontFamily), color = secondary, fontWeight = FontWeight.Bold)
            Text("0", style = MaterialTheme.typography.labelMedium.copy(fontFamily = MathMonoFontFamily), color = primary, fontWeight = FontWeight.Bold)
            Text("|+4| = 4 birim", style = MaterialTheme.typography.labelMedium.copy(fontFamily = MathMonoFontFamily), color = studyColors.success, fontWeight = FontWeight.Bold)
        }
    }
}
