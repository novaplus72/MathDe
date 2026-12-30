package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Insights
import androidx.compose.material.icons.outlined.Map
import androidx.compose.material.icons.outlined.Quiz
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Insights
import androidx.compose.material.icons.rounded.Map
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.model.PracticeSessionConfig
import com.example.ui.AppOverlay
import com.example.ui.MainTab
import com.example.ui.MainViewModel
import com.example.ui.screens.FavoritesScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.LessonScreen
import com.example.ui.screens.MathLabScreen
import com.example.ui.screens.MistakeNotebookScreen
import com.example.ui.screens.MultiplicationTableScreen
import com.example.ui.screens.OnboardingScreen
import com.example.ui.screens.PracticeHubScreen
import com.example.ui.screens.PracticeSessionScreen
import com.example.ui.screens.ProgressScreen
import com.example.ui.screens.RoadmapScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.SpeedGameScreen
import com.example.ui.screens.SummaryCardsScreen
import com.example.ui.screens.TrueFalseScreen
import com.example.ui.theme.SifirdanMatTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val vm: MainViewModel = viewModel()
            val state by vm.uiState.collectAsStateWithLifecycle()
            val selectedTab by vm.selectedTab.collectAsStateWithLifecycle()
            val overlayStack by vm.overlayStack.collectAsStateWithLifecycle()
            var pendingOnboardingName by remember { mutableStateOf("") }

            SifirdanMatTheme(
                themeMode = state.themeModeEnum,
                fontScaleOption = state.fontScaleEnum,
            ) {
                if (!state.isReady) {
                    Surface(
                        modifier = Modifier.fillMaxSize(),
                        color = MaterialTheme.colorScheme.background,
                    ) {
                        Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                            CircularProgressIndicator(color = MaterialTheme.colorScheme.primary)
                        }
                    }
                    return@SifirdanMatTheme
                }

                val currentOverlay = overlayStack.lastOrNull() ?: AppOverlay.None

                when {
                    currentOverlay != AppOverlay.None -> {
                        when (currentOverlay) {
                            is AppOverlay.Lesson -> {
                                val prog = state.topicProgressMap[currentOverlay.topicId]
                                val doneChunks = prog?.completedChunkIds
                                    ?.split(",")
                                    ?.filter { it.isNotBlank() }
                                    ?.toSet()
                                    ?: emptySet()
                                LessonScreen(
                                    topicId = currentOverlay.topicId,
                                    completedChunkIds = doneChunks,
                                    onMarkChunkDone = { chunkId -> vm.markChunkCompleted(currentOverlay.topicId, chunkId) },
                                    onLessonFinished = { vm.markLessonCompleted(currentOverlay.topicId) },
                                    onStartTopicQuiz = {
                                        vm.popOverlay()
                                        vm.startPractice(
                                            PracticeSessionConfig.TopicQuiz(
                                                topicId = currentOverlay.topicId,
                                                title = "Konu ${currentOverlay.topicId} Testi",
                                            )
                                        )
                                    },
                                    onBack = vm::popOverlay,
                                )
                            }
                            is AppOverlay.PracticeSession -> {
                                PracticeSessionScreen(
                                    config = currentOverlay.config,
                                    questions = currentOverlay.questions,
                                    favoriteIds = state.favoriteIds,
                                    onToggleFavorite = vm::toggleFavorite,
                                    onReportQuestion = vm::reportQuestion,
                                    onRecordAttempt = vm::recordAttempt,
                                    onSetMistakeType = vm::setMistakeType,
                                    onFinishTopicQuiz = vm::recordTopicQuizResult,
                                    onFinishTrialExam = vm::saveTrialExam,
                                    onFinishPlacementTest = { percent ->
                                        vm.finishPlacementTest(percent, pendingOnboardingName)
                                    },
                                    onOpenLessonForRemediation = { topicId ->
                                        vm.popOverlay()
                                        vm.openOverlay(AppOverlay.Lesson(topicId))
                                    },
                                    onBack = vm::popOverlay,
                                )
                            }
                            AppOverlay.SpeedGame -> SpeedGameScreen(
                                bestScore = state.profile.speedGameBestScore,
                                onGameFinished = vm::recordSpeedGameScore,
                                onBack = vm::popOverlay,
                            )
                            AppOverlay.MultiplicationTable -> MultiplicationTableScreen(
                                masteryMap = state.multiplicationMastery,
                                bestQuizScore = state.profile.multiplicationBestScore,
                                onRecordPairResult = vm::recordMultiplicationResult,
                                onUpdateBest = vm::updateMultiplicationBest,
                                onBack = vm::popOverlay,
                            )
                            AppOverlay.MistakeNotebook -> MistakeNotebookScreen(
                                items = state.spacedRepetition,
                                onStartReview = {
                                    vm.startPractice(PracticeSessionConfig.SpacedRepetition("Yanlış Defteri Tekrarı"))
                                },
                                onBack = vm::popOverlay,
                            )
                            AppOverlay.Favorites -> FavoritesScreen(
                                favoriteIds = state.favoriteIds,
                                onToggleFavorite = vm::toggleFavorite,
                                onPracticeFavorites = {
                                    vm.startPractice(PracticeSessionConfig.FavoritesPractice())
                                },
                                onBack = vm::popOverlay,
                            )
                            AppOverlay.SummaryCards -> SummaryCardsScreen(onBack = vm::popOverlay)
                            AppOverlay.Settings -> SettingsScreen(
                                state = state,
                                onSetThemeMode = vm::setThemeMode,
                                onSetFontScale = vm::setFontScale,
                                onSetReminder = vm::setReminder,
                                onSetWeeklyGoal = vm::setWeeklyGoal,
                                onSetUserName = vm::setUserName,
                                onResetProgress = vm::resetAllProgress,
                                onBack = vm::popOverlay,
                            )
                            AppOverlay.MathLab -> MathLabScreen(onBack = vm::popOverlay)
                            AppOverlay.TrueFalse -> TrueFalseScreen(onBack = vm::popOverlay)
                            AppOverlay.None -> Unit
                        }
                    }

                    !state.profile.onboardingCompleted -> {
                        OnboardingScreen(
                            onStartPlacementTest = { name ->
                                pendingOnboardingName = name
                                vm.startPlacementTestFromOnboarding()
                            },
                            onStartFromZero = { name ->
                                vm.skipPlacementAndStartFromZero(name)
                            },
                            modifier = Modifier.windowInsetsPadding(WindowInsets.safeDrawing),
                        )
                    }

                    else -> {
                        MainTabbedShell(
                            selectedTab = selectedTab,
                            onSelectTab = vm::selectTab,
                            state = state,
                            vm = vm,
                        )
                    }
                }
            }
        }
    }
}

private data class NavDestination(
    val tab: MainTab,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String,
)

@Composable
private fun MainTabbedShell(
    selectedTab: MainTab,
    onSelectTab: (MainTab) -> Unit,
    state: com.example.ui.DashboardUiState,
    vm: MainViewModel,
) {
    val destinations = listOf(
        NavDestination(MainTab.HOME, R.string.nav_home, Icons.Rounded.Home, Icons.Outlined.Home, "nav_home"),
        NavDestination(MainTab.ROADMAP, R.string.nav_roadmap, Icons.Rounded.Map, Icons.Outlined.Map, "nav_roadmap"),
        NavDestination(MainTab.PRACTICE, R.string.nav_practice, Icons.Rounded.Quiz, Icons.Outlined.Quiz, "nav_practice"),
        NavDestination(MainTab.PROGRESS, R.string.nav_progress, Icons.Rounded.Insights, Icons.Outlined.Insights, "nav_progress"),
    )

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useRail = maxWidth >= 600.dp

        if (useRail) {
            Surface(
                modifier = Modifier.fillMaxSize(),
                color = MaterialTheme.colorScheme.background,
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .windowInsetsPadding(WindowInsets.safeDrawing),
                ) {
                    NavigationRail(
                        modifier = Modifier.fillMaxHeight(),
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                    ) {
                        destinations.forEach { d ->
                            val isSelected = selectedTab == d.tab
                            NavigationRailItem(
                                selected = isSelected,
                                onClick = { onSelectTab(d.tab) },
                                icon = { Icon(if (isSelected) d.selectedIcon else d.unselectedIcon, contentDescription = stringResource(d.labelRes)) },
                                label = { Text(stringResource(d.labelRes)) },
                                modifier = Modifier.testTag(d.testTag),
                            )
                        }
                    }
                    Box(modifier = Modifier.weight(1f)) {
                        TabContent(selectedTab, state, vm)
                    }
                }
            }
        } else {
            Scaffold(
                containerColor = MaterialTheme.colorScheme.background,
                contentWindowInsets = WindowInsets.safeDrawing,
                bottomBar = {
                    NavigationBar(
                        containerColor = MaterialTheme.colorScheme.surfaceContainerLow,
                        windowInsets = WindowInsets.navigationBars,
                    ) {
                        destinations.forEach { d ->
                            val isSelected = selectedTab == d.tab
                            NavigationBarItem(
                                selected = isSelected,
                                onClick = { onSelectTab(d.tab) },
                                icon = { Icon(if (isSelected) d.selectedIcon else d.unselectedIcon, contentDescription = stringResource(d.labelRes)) },
                                label = { Text(stringResource(d.labelRes), maxLines = 1) },
                                modifier = Modifier.testTag(d.testTag),
                            )
                        }
                    }
                },
            ) { innerPadding ->
                Box(modifier = Modifier.padding(innerPadding).fillMaxSize()) {
                    TabContent(selectedTab, state, vm)
                }
            }
        }
    }
}

@Composable
private fun TabContent(
    selectedTab: MainTab,
    state: com.example.ui.DashboardUiState,
    vm: MainViewModel,
) {
    when (selectedTab) {
        MainTab.HOME -> HomeScreen(
            state = state,
            onContinueLesson = { id -> vm.openOverlay(AppOverlay.Lesson(id)) },
            onStartDueReview = { vm.startPractice(PracticeSessionConfig.SpacedRepetition()) },
            onStartMixedPractice = { vm.startPractice(PracticeSessionConfig.MixedReview()) },
            onStartTrialExam = { vm.startPractice(PracticeSessionConfig.TrialExam()) },
            onOpenSpeedGame = { vm.openOverlay(AppOverlay.SpeedGame) },
            onOpenMultiplication = { vm.openOverlay(AppOverlay.MultiplicationTable) },
            onOpenMistakeNotebook = { vm.openOverlay(AppOverlay.MistakeNotebook) },
            onOpenFavorites = { vm.openOverlay(AppOverlay.Favorites) },
            onOpenSummaryCards = { vm.openOverlay(AppOverlay.SummaryCards) },
            onOpenMathLab = { vm.openOverlay(AppOverlay.MathLab) },
            onOpenTrueFalse = { vm.openOverlay(AppOverlay.TrueFalse) },
            onOpenRoadmap = { vm.selectTab(MainTab.ROADMAP) },
            onOpenSettings = { vm.openOverlay(AppOverlay.Settings) },
        )
        MainTab.ROADMAP -> RoadmapScreen(
            state = state,
            onOpenLesson = { id -> vm.openOverlay(AppOverlay.Lesson(id)) },
            onStartTopicQuiz = { id ->
                vm.startPractice(PracticeSessionConfig.TopicQuiz(id, "Konu $id Testi"))
            },
            onUnlockTopic = vm::unlockTopicManually,
        )
        MainTab.PRACTICE -> PracticeHubScreen(
            state = state,
            onStartPractice = vm::startPractice,
            onOpenSpeedGame = { vm.openOverlay(AppOverlay.SpeedGame) },
            onOpenMultiplication = { vm.openOverlay(AppOverlay.MultiplicationTable) },
            onOpenMistakeNotebook = { vm.openOverlay(AppOverlay.MistakeNotebook) },
            onOpenFavorites = { vm.openOverlay(AppOverlay.Favorites) },
            onOpenMathLab = { vm.openOverlay(AppOverlay.MathLab) },
            onOpenTrueFalse = { vm.openOverlay(AppOverlay.TrueFalse) },
        )
        MainTab.PROGRESS -> ProgressScreen(
            state = state,
            onPracticeSubtopic = vm::startPractice,
            onOpenSummaryCards = { vm.openOverlay(AppOverlay.SummaryCards) },
            onStartTrialExam = { vm.startPractice(PracticeSessionConfig.TrialExam()) },
        )
    }
}
