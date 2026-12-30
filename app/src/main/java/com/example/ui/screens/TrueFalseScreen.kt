package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Cancel
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.ui.components.SoftPillBadge
import com.example.ui.components.TopBarHeader
import com.example.ui.theme.LocalStudyColors

private data class TFStatement(
    val text: String,
    val isTrue: Boolean,
    val explanation: String,
)

private val tfStatements = listOf(
    TFStatement("742 sayısındaki 7 rakamının basamak değeri 7'dir.", false, "Sayı değeri 7'dir ama yüzler basamağında olduğu için basamak değeri 700'dür!"),
    TFStatement("Bir sayıyı 6'ya böldüğümüzde kalan en fazla 5 olabilir.", true, "Harika! Kalan her zaman bölenden küçük olduğu için 0, 1, 2, 3, 4 veya 5 olabilir."),
    TFStatement("5 + 3 × 2 işleminin sonucu 16'dır.", false, "Önce çarpma yapılır: 3 × 2 = 6, sonra 5 + 6 = 11!"),
    TFStatement("Yan yana iki eksi (−(−a)) her zaman +a'ya dönüşür.", true, "Borç silmek kazanç gibidir: −(−4) = +4."),
    TFStatement("(−5) + (−3) işleminin sonucu +8'dir.", false, "Toplamada iki eksi daha fazla borç yapar: (−5) + (−3) = −8!"),
    TFStatement("İki basamaklı ab ve ba sayılarının toplamı her zaman 11'in katıdır.", true, "10a + b + 10b + a = 11(a + b), daima 11'e tam bölünür."),
    TFStatement("24 ÷ 6 × 2 işleminin sonucu 2'dir.", false, "Bölme ve çarpma eşit önceliklidir, soldan sağa yapılır: (24 ÷ 6) × 2 = 8!"),
    TFStatement("Üç tane negatif sayının çarpımı negatiftir.", true, "Tek adet eksi (−) sonucu her zaman negatif yapar."),
    TFStatement("408 ÷ 4 işleminin sonucu 12'dir.", false, "Ortadaki sıfırı unutmayalım: 102 × 4 = 408!"),
    TFStatement("İki basamaklı ab − ba farkı daima 9'un katıdır.", true, "(10a + b) − (10b + a) = 9(a − b), her zaman 9'un katı!"),
    TFStatement("10 − 3 + 2 işleminin sonucu 5'tir.", false, "Çıkarma ve toplama eşit güçte: soldan sağa (10 − 3) + 2 = 9!"),
    TFStatement("Bir sayıyı 5 ile çarpmak, 10 ile çarpıp yarıya bölmekle aynıdır.", true, "Örnek: 18 × 5 = 180 ÷ 2 = 90. Süper pratik!"),
    TFStatement("En baştaki basamak 0 olabilir (örneğin 07 iki basamaklıdır).", false, "Başta sıfır yazılmaz; 07 aslında tek basamaklı 7'dir."),
    TFStatement("(−6) × (−4) işleminin sonucu +24'tür.", true, "Aynı işaretli iki sayının çarpımı pozitiftir."),
)

@Composable
fun TrueFalseScreen(onBack: () -> Unit) {
    BackHandler { onBack() }
    val studyColors = LocalStudyColors.current
    var deck by remember { mutableStateOf(tfStatements.shuffled()) }
    var idx by remember { mutableIntStateOf(0) }
    var score by remember { mutableIntStateOf(0) }
    var answeredChoice by remember { mutableStateOf<Boolean?>(null) }
    var finished by remember { mutableStateOf(false) }

    Scaffold(
        topBar = { TopBarHeader("Doğru mu, Yanlış mı?", subtitle = "Hızlı kavram kontrolü", onBack = onBack) },
        containerColor = MaterialTheme.colorScheme.background,
    ) { innerPadding ->
        Box(
            modifier = Modifier.fillMaxSize().padding(innerPadding).padding(16.dp),
            contentAlignment = Alignment.Center,
        ) {
            Column(
                modifier = Modifier.fillMaxWidth().widthIn(max = 520.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                if (finished) {
                    Icon(Icons.Rounded.AutoAwesome, null, tint = studyColors.gold, modifier = Modifier.size(56.dp))
                    Text("Harika Tur!", style = MaterialTheme.typography.headlineLarge)
                    Text("$score / ${deck.size} Doğru", style = MaterialTheme.typography.displaySmall, color = studyColors.success, fontWeight = FontWeight.ExtraBold)
                    Button(
                        onClick = {
                            deck = tfStatements.shuffled()
                            idx = 0
                            score = 0
                            answeredChoice = null
                            finished = false
                        },
                        modifier = Modifier.fillMaxWidth().height(54.dp),
                    ) {
                        Icon(Icons.Rounded.Refresh, null)
                        Spacer(Modifier.width(8.dp))
                        Text("Yeniden Oyna")
                    }
                } else {
                    val item = deck[idx]
                    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        SoftPillBadge("Soru ${idx + 1}/${deck.size}", MaterialTheme.colorScheme.primaryContainer, MaterialTheme.colorScheme.onPrimaryContainer)
                        SoftPillBadge("Puan: $score", studyColors.successContainer, studyColors.success)
                    }
                    LinearProgressIndicator(
                        progress = { (idx + 1).toFloat() / deck.size },
                        modifier = Modifier.fillMaxWidth().height(8.dp).clip(androidx.compose.foundation.shape.RoundedCornerShape(50)),
                        color = studyColors.indigo,
                    )

                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = MaterialTheme.shapes.extraLarge,
                        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp),
                    ) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(studyColors.indigoGradient)
                                .padding(horizontal = 24.dp, vertical = 40.dp),
                            contentAlignment = Alignment.Center,
                        ) {
                            Text(
                                text = item.text,
                                style = MaterialTheme.typography.headlineSmall,
                                color = Color.White,
                                textAlign = TextAlign.Center,
                            )
                        }
                    }

                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        Button(
                            onClick = {
                                if (answeredChoice == null) {
                                    answeredChoice = true
                                    if (item.isTrue) score++
                                }
                            },
                            enabled = answeredChoice == null,
                            colors = ButtonDefaults.buttonColors(containerColor = studyColors.success),
                            modifier = Modifier.weight(1f).height(60.dp),
                            shape = MaterialTheme.shapes.large,
                        ) {
                            Icon(Icons.Rounded.CheckCircle, null)
                            Spacer(Modifier.width(6.dp))
                            Text("Doğru", style = MaterialTheme.typography.titleMedium)
                        }
                        Button(
                            onClick = {
                                if (answeredChoice == null) {
                                    answeredChoice = false
                                    if (!item.isTrue) score++
                                }
                            },
                            enabled = answeredChoice == null,
                            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                            modifier = Modifier.weight(1f).height(60.dp),
                            shape = MaterialTheme.shapes.large,
                        ) {
                            Icon(Icons.Rounded.Cancel, null)
                            Spacer(Modifier.width(6.dp))
                            Text("Yanlış", style = MaterialTheme.typography.titleMedium)
                        }
                    }

                    AnimatedVisibility(visible = answeredChoice != null) {
                        val correct = answeredChoice == item.isTrue
                        Surface(
                            modifier = Modifier.fillMaxWidth(),
                            shape = MaterialTheme.shapes.large,
                            color = if (correct) studyColors.successContainer else MaterialTheme.colorScheme.errorContainer,
                            border = BorderStroke(1.dp, if (correct) studyColors.success else MaterialTheme.colorScheme.error),
                        ) {
                            Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                Text(
                                    text = if (correct) "Tam isabet!" else "Küçük bir tuzak vardı!",
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = if (correct) studyColors.success else MaterialTheme.colorScheme.error,
                                )
                                Text(item.explanation, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface)
                                Button(
                                    onClick = {
                                        if (idx < deck.lastIndex) {
                                            idx++
                                            answeredChoice = null
                                        } else {
                                            finished = true
                                        }
                                    },
                                    modifier = Modifier.fillMaxWidth().height(48.dp),
                                ) {
                                    Text(if (idx < deck.lastIndex) "Sıradaki" else "Sonucu Gör")
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
