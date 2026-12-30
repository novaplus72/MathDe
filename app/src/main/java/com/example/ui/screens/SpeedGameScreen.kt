package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Bolt
import androidx.compose.material.icons.rounded.Refresh
import androidx.compose.material.icons.rounded.Timer
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.ui.components.SoftPillBadge
import com.example.ui.components.TopBarHeader
import com.example.ui.theme.LocalStudyColors
import com.example.ui.theme.MathMonoFontFamily
import kotlinx.coroutines.delay
import kotlin.random.Random

private data class SpeedPrompt(
    val text: String,
    val answer: Int,
    val options: List<Int>,
)

private fun generateSpeedPrompt(round: Int): SpeedPrompt {
    val op = when (round % 4) {
        0 -> "+"
        1 -> "−"
        2 -> "×"
        else -> "÷"
    }
    val (a, b, ans) = when (op) {
        "+" -> {
            val x = Random.nextInt(12, 65)
            val y = Random.nextInt(8, 39)
            Triple(x, y, x + y)
        }
        "−" -> {
            val x = Random.nextInt(30, 95)
            val y = Random.nextInt(8, x - 5)
            Triple(x, y, x - y)
        }
        "×" -> {
            val x = Random.nextInt(2, 10)
            val y = Random.nextInt(3, 10)
            Triple(x, y, x * y)
        }
        else -> {
            val y = Random.nextInt(2, 10)
            val q = Random.nextInt(2, 11)
            Triple(y * q, y, q)
        }
    }
    val opts = mutableSetOf(ans)
    val deltas = listOf(-10, -2, -1, 1, 2, 3, 10)
    while (opts.size < 4) {
        val candidate = ans + deltas.random()
        if (candidate >= 0) opts.add(candidate)
    }
    return SpeedPrompt("$a $op $b = ?", ans, opts.shuffled())
}

@Composable
fun SpeedGameScreen(
    bestScore: Int,
    onGameFinished: (Int) -> Unit,
    onBack: () -> Unit,
) {
    BackHandler { onBack() }

    val studyColors = LocalStudyColors.current
    var started by remember { mutableStateOf(false) }
    var finished by remember { mutableStateOf(false) }
    var timeLeft by remember { mutableIntStateOf(60) }
    var score by remember { mutableIntStateOf(0) }
    var wrongCount by remember { mutableIntStateOf(0) }
    var combo by remember { mutableIntStateOf(0) }
    var round by remember { mutableIntStateOf(0) }
    var prompt by remember { mutableStateOf(generateSpeedPrompt(0)) }

    LaunchedEffect(started, finished) {
        if (started && !finished) {
            while (timeLeft > 0) {
                delay(1000)
                timeLeft--
            }
            finished = true
            onGameFinished(score)
        }
    }

    Scaffold(
        topBar = { TopBarHeader("Hızlı İşlem Oyunu", onBack = onBack) },
        containerColor = MaterialTheme.colorScheme.background,
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            contentAlignment = Alignment.Center,
        ) {
            Column(
                modifier = Modifier.fillMaxWidth().widthIn(max = 520.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                when {
                    !started -> {
                        Icon(Icons.Rounded.Bolt, null, tint = MaterialTheme.colorScheme.secondary, modifier = Modifier.padding(8.dp))
                        Text("60 Saniyede Kaç İşlem?", style = MaterialTheme.typography.headlineLarge, textAlign = TextAlign.Center)
                        Text(
                            "Toplama, çıkarma, çarpma ve bölme karışık gelir. Günde 2 dakika oynamak işlem hızını uçurur!",
                            style = MaterialTheme.typography.bodyLarge,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            textAlign = TextAlign.Center,
                        )
                        SoftPillBadge(
                            text = "En İyi Rekor: $bestScore",
                            containerColor = studyColors.gold.copy(alpha = 0.2f),
                            contentColor = MaterialTheme.colorScheme.onSurface,
                        )
                        Button(
                            onClick = {
                                started = true
                                finished = false
                                timeLeft = 60
                                score = 0
                                wrongCount = 0
                                combo = 0
                                round = 0
                                prompt = generateSpeedPrompt(0)
                            },
                            modifier = Modifier.fillMaxWidth().height(54.dp).testTag("speed_start_button"),
                        ) {
                            Text("Oyuna Başla")
                        }
                    }
                    finished -> {
                        Text("Süre Doldu!", style = MaterialTheme.typography.headlineLarge)
                        Text(
                            "$score Doğru",
                            style = MaterialTheme.typography.displaySmall,
                            color = studyColors.success,
                            fontWeight = FontWeight.ExtraBold,
                        )
                        Text("Yanlış: $wrongCount  •  Rekor: ${maxOf(bestScore, score)}", style = MaterialTheme.typography.bodyLarge)
                        if (score >= 12) {
                            SoftPillBadge("Hızlı Zihin Rozeti Açıldı!", studyColors.successContainer, studyColors.success)
                        }
                        Button(
                            onClick = {
                                finished = false
                                timeLeft = 60
                                score = 0
                                wrongCount = 0
                                combo = 0
                                round = 0
                                prompt = generateSpeedPrompt(0)
                            },
                            modifier = Modifier.fillMaxWidth().height(52.dp),
                        ) {
                            Icon(Icons.Rounded.Refresh, null)
                            Spacer(Modifier.padding(4.dp))
                            Text("Tekrar Oyna")
                        }
                    }
                    else -> {
                        Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            SoftPillBadge("${timeLeft} sn", MaterialTheme.colorScheme.secondaryContainer, MaterialTheme.colorScheme.onSecondaryContainer, icon = Icons.Rounded.Timer)
                            SoftPillBadge("Doğru: $score  •  Seri: $combo", studyColors.successContainer, studyColors.success)
                        }
                        LinearProgressIndicator(
                            progress = { timeLeft / 60f },
                            modifier = Modifier.fillMaxWidth().height(8.dp),
                            color = MaterialTheme.colorScheme.secondary,
                            trackColor = MaterialTheme.colorScheme.surfaceVariant,
                        )
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = MaterialTheme.shapes.extraLarge,
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
                        ) {
                            Text(
                                text = prompt.text,
                                style = MaterialTheme.typography.displaySmall.copy(fontFamily = MathMonoFontFamily),
                                textAlign = TextAlign.Center,
                                modifier = Modifier.fillMaxWidth().padding(vertical = 38.dp, horizontal = 16.dp),
                            )
                        }
                        val rows = prompt.options.chunked(2)
                        rows.forEach { pair ->
                            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                pair.forEach { opt ->
                                    Button(
                                        onClick = {
                                            if (opt == prompt.answer) {
                                                score++
                                                combo++
                                            } else {
                                                wrongCount++
                                                combo = 0
                                            }
                                            round++
                                            prompt = generateSpeedPrompt(round)
                                        },
                                        modifier = Modifier.weight(1f).height(64.dp),
                                        shape = MaterialTheme.shapes.large,
                                    ) {
                                        Text("$opt", style = MaterialTheme.typography.headlineSmall.copy(fontFamily = MathMonoFontFamily))
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}
