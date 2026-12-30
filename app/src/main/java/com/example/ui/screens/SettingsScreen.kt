package com.example.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.BackHandler
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.R
import com.example.notifications.ReminderScheduler
import com.example.ui.DashboardUiState
import com.example.ui.components.TopBarHeader
import com.example.ui.theme.FontScaleOption
import com.example.ui.theme.ThemeMode
import java.util.Locale

@Composable
fun SettingsScreen(
    state: DashboardUiState,
    onSetThemeMode: (ThemeMode) -> Unit,
    onSetFontScale: (FontScaleOption) -> Unit,
    onSetReminder: (Boolean, Int, Int) -> Unit,
    onSetWeeklyGoal: (Int) -> Unit,
    onSetUserName: (String) -> Unit,
    onResetProgress: () -> Unit,
    onBack: () -> Unit,
) {
    BackHandler { onBack() }
    val context = LocalContext.current
    var nameText by remember(state.profile.userName) { mutableStateOf(state.profile.userName) }
    var goalSlider by remember(state.profile.weeklyQuestionGoal) { mutableFloatStateOf(state.profile.weeklyQuestionGoal.toFloat()) }
    var showResetDialog by remember { mutableStateOf(false) }

    val notificationPermissionLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.RequestPermission(),
    ) { granted ->
        if (granted) {
            onSetReminder(true, state.profile.reminderHour, state.profile.reminderMinute)
            ReminderScheduler.scheduleDaily(context, state.profile.reminderHour, state.profile.reminderMinute)
        } else {
            onSetReminder(false, state.profile.reminderHour, state.profile.reminderMinute)
        }
    }

    Scaffold(
        topBar = { TopBarHeader("Ayarlar", onBack = onBack) },
        containerColor = MaterialTheme.colorScheme.background,
    ) { innerPadding ->
        Box(Modifier.fillMaxSize().padding(innerPadding), contentAlignment = Alignment.TopCenter) {
            LazyColumn(
                modifier = Modifier.fillMaxWidth().widthIn(max = 680.dp),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                // Name
                item {
                    SettingsCard("Hitap Şekli") {
                        OutlinedTextField(
                            value = nameText,
                            onValueChange = { if (it.length <= 24) nameText = it },
                            label = { Text("İsmin") },
                            singleLine = true,
                            modifier = Modifier.fillMaxWidth(),
                        )
                        Spacer(Modifier.height(8.dp))
                        OutlinedButton(onClick = { onSetUserName(nameText) }) {
                            Text("Kaydet")
                        }
                    }
                }

                // Appearance
                item {
                    SettingsCard("Görünüm ve Karanlık Mod") {
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            ThemeMode.entries.forEach { mode ->
                                FilterChip(
                                    selected = state.themeModeEnum == mode,
                                    onClick = { onSetThemeMode(mode) },
                                    label = { Text(mode.label) },
                                )
                            }
                        }
                        Spacer(Modifier.height(10.dp))
                        Text("Yazı Boyutu", style = MaterialTheme.typography.titleSmall)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            FontScaleOption.entries.forEach { opt ->
                                FilterChip(
                                    selected = state.fontScaleEnum == opt,
                                    onClick = { onSetFontScale(opt) },
                                    label = { Text(opt.label) },
                                )
                            }
                        }
                    }
                }

                // Weekly goal
                item {
                    SettingsCard("Haftalık Soru Hedefi: ${goalSlider.toInt()} soru") {
                        Text(
                            "Günde yaklaşık ${(goalSlider.toInt() / 6).coerceAtLeast(10)} soru önerilir.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        Slider(
                            value = goalSlider,
                            onValueChange = { goalSlider = it },
                            onValueChangeFinished = { onSetWeeklyGoal(goalSlider.toInt()) },
                            valueRange = 60f..300f,
                            steps = 7,
                        )
                    }
                }

                // Daily reminder
                item {
                    SettingsCard("Günlük Nazik Hatırlatma") {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text("Her gün saat ${String.format(Locale.getDefault(), "%02d:%02d", state.profile.reminderHour, state.profile.reminderMinute)}", style = MaterialTheme.typography.titleSmall)
                                Text("Ara verirsen suçlamadan geri çağırır.", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                            Switch(
                                checked = state.profile.reminderEnabled,
                                onCheckedChange = { enable ->
                                    if (!enable) {
                                        onSetReminder(false, state.profile.reminderHour, state.profile.reminderMinute)
                                        ReminderScheduler.cancel(context)
                                    } else {
                                        val needsPerm = Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                                            ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED
                                        if (needsPerm) {
                                            notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                                        } else {
                                            onSetReminder(true, state.profile.reminderHour, state.profile.reminderMinute)
                                            ReminderScheduler.scheduleDaily(context, state.profile.reminderHour, state.profile.reminderMinute)
                                        }
                                    }
                                },
                            )
                        }
                        Spacer(Modifier.height(8.dp))
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            listOf(18 to 0, 20 to 0, 21 to 30).forEach { (h, m) ->
                                FilterChip(
                                    selected = state.profile.reminderHour == h && state.profile.reminderMinute == m,
                                    onClick = {
                                        onSetReminder(state.profile.reminderEnabled, h, m)
                                        if (state.profile.reminderEnabled) {
                                            ReminderScheduler.scheduleDaily(context, h, m)
                                        }
                                    },
                                    label = { Text(String.format(Locale.getDefault(), "%02d:%02d", h, m)) },
                                )
                            }
                        }
                    }
                }

                // Independent notice & stats summary
                item {
                    SettingsCard("Hakkında") {
                        Text(
                            stringResource(R.string.independent_notice),
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                        Spacer(Modifier.height(6.dp))
                        Text(
                            "Tüm verilerin internetsiz olarak cihazında saklanır. Kayıtlı hatalı soru bildirimi: ${state.reportedCount}",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                        )
                    }
                }

                // Reset
                item {
                    OutlinedButton(
                        onClick = { showResetDialog = true },
                        modifier = Modifier.fillMaxWidth().height(50.dp),
                        colors = ButtonDefaults.outlinedButtonColors(contentColor = MaterialTheme.colorScheme.error),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.error.copy(alpha = 0.5f)),
                    ) {
                        Text("Tüm İlerlemeyi Sıfırla")
                    }
                    Spacer(Modifier.height(20.dp))
                }
            }
        }
    }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            title = { Text("İlerlemeyi Sıfırla") },
            text = { Text("Tüm çözülen sorular, seri, yanlış defteri ve rozetler silinecek. Emin misin?") },
            confirmButton = {
                Button(
                    onClick = {
                        showResetDialog = false
                        onResetProgress()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error),
                ) { Text("Sıfırla") }
            },
            dismissButton = { TextButton(onClick = { showResetDialog = false }) { Text("İptal") } },
        )
    }
}

@Composable
private fun SettingsCard(
    title: String,
    content: @Composable () -> Unit,
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = MaterialTheme.shapes.large,
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outlineVariant),
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(10.dp))
            content()
        }
    }
}
