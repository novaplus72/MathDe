package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.StudyRepository
import com.example.data.content.CurriculumCatalog
import com.example.data.content.QuestionBank
import com.example.data.db.AppDatabase
import com.example.data.db.DailyActivityEntity
import com.example.data.db.MultiplicationPairEntity
import com.example.data.db.QuestionAttemptEntity
import com.example.data.db.SpacedRepetitionEntity
import com.example.data.db.TopicProgressEntity
import com.example.data.db.TrialExamEntity
import com.example.data.db.UserProfileEntity
import com.example.model.Difficulty
import com.example.model.MistakeType
import com.example.model.PracticeSessionConfig
import com.example.model.Question
import com.example.ui.theme.FontScaleOption
import com.example.ui.theme.ThemeMode
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class SubtopicAccuracy(
    val subtopicId: String,
    val topicId: Int,
    val title: String,
    val total: Int,
    val correct: Int,
) {
    val accuracyPercent: Int get() = if (total == 0) 0 else (correct * 100) / total
}

enum class MainTab {
    HOME,
    ROADMAP,
    PRACTICE,
    PROGRESS,
}

sealed interface AppOverlay {
    data object None : AppOverlay
    data class Lesson(val topicId: Int) : AppOverlay
    data class PracticeSession(val config: PracticeSessionConfig, val questions: List<Question>) : AppOverlay
    data object SpeedGame : AppOverlay
    data object MultiplicationTable : AppOverlay
    data object MistakeNotebook : AppOverlay
    data object Favorites : AppOverlay
    data object SummaryCards : AppOverlay
    data object Settings : AppOverlay
    data object MathLab : AppOverlay
    data object TrueFalse : AppOverlay
}

data class DashboardUiState(
    val isReady: Boolean = false,
    val profile: UserProfileEntity = UserProfileEntity(),
    val topicProgressMap: Map<Int, TopicProgressEntity> = emptyMap(),
    val attempts: List<QuestionAttemptEntity> = emptyList(),
    val spacedRepetition: List<SpacedRepetitionEntity> = emptyList(),
    val favoriteIds: Set<String> = emptySet(),
    val reportedCount: Int = 0,
    val trialExams: List<TrialExamEntity> = emptyList(),
    val unlockedBadgeIds: Set<String> = emptySet(),
    val dailyActivities: List<DailyActivityEntity> = emptyList(),
    val multiplicationMastery: Map<String, MultiplicationPairEntity> = emptyMap(),
) {
    val todayActivity: DailyActivityEntity?
        get() = dailyActivities.find { it.epochDay == StudyRepository.todayEpochDay() }

    val dueReviewItems: List<SpacedRepetitionEntity>
        get() {
            val now = System.currentTimeMillis()
            return spacedRepetition.filter { it.nextReviewAtMillis <= now }
        }

    val totalQuestionsSolved: Int get() = attempts.size
    val totalCorrect: Int get() = attempts.count { it.isCorrect }
    val overallAccuracyPercent: Int
        get() = if (attempts.isEmpty()) 0 else (totalCorrect * 100) / attempts.size

    val averageSecondsPerQuestion: Int
        get() = if (attempts.isEmpty()) 0 else attempts.map { it.timeSpentSeconds }.average().toInt()

    val subtopicAccuracies: List<SubtopicAccuracy>
        get() = CurriculumCatalog.readyTopics.flatMap { topic ->
            topic.subtopics.map { sub ->
                val subAttempts = attempts.filter { it.subtopicId == sub.id }
                SubtopicAccuracy(
                    subtopicId = sub.id,
                    topicId = topic.id,
                    title = sub.title,
                    total = subAttempts.size,
                    correct = subAttempts.count { it.isCorrect },
                )
            }
        }

    val weakSubtopics: List<SubtopicAccuracy>
        get() = subtopicAccuracies
            .filter { it.total >= 2 && it.accuracyPercent < 75 }
            .sortedBy { it.accuracyPercent }

    val mistakeBreakdown: Map<MistakeType, Int>
        get() = MistakeType.entries.associateWith { mt ->
            attempts.count { !it.isCorrect && it.mistakeType == mt.name }
        }

    val daysUntilExam: Long
        get() {
            val today = StudyRepository.todayEpochDay()
            return (profile.targetExamEpochDay - today).coerceAtLeast(0L)
        }

    val streakDays: Int
        get() {
            val today = StudyRepository.todayEpochDay()
            val last = profile.lastStudyEpochDay
            return if (last == today || last == today - 1L) profile.currentStreak else 0
        }

    val daysSinceLastStudy: Long
        get() {
            val last = profile.lastStudyEpochDay
            if (last == 0L) return 0L
            return (StudyRepository.todayEpochDay() - last).coerceAtLeast(0L)
        }

    val weeklyQuestionsSolved: Int
        get() {
            val minDay = StudyRepository.todayEpochDay() - 6L
            return dailyActivities.filter { it.epochDay >= minDay }.sumOf { it.questionsSolved }
        }

    val unlockedTopicIds: Set<Int>
        get() {
            val readyIds = CurriculumCatalog.readyTopics.map { it.id }.toSet()
            return topicProgressMap.values
                .filter { it.status != "LOCKED" && it.topicId in readyIds }
                .map { it.topicId }
                .toSet()
                .ifEmpty { setOf(1) }
        }

    val currentActiveTopicId: Int
        get() {
            val readyIds = CurriculumCatalog.readyTopics.map { it.id }
            return readyIds.firstOrNull { id ->
                val st = topicProgressMap[id]?.status
                st == "IN_PROGRESS" || st == "AVAILABLE"
            } ?: readyIds.firstOrNull { id ->
                topicProgressMap[id]?.needsRemediation == true
            } ?: 1
        }

    val themeModeEnum: ThemeMode
        get() = runCatching { ThemeMode.valueOf(profile.themeMode) }.getOrDefault(ThemeMode.SYSTEM)

    val fontScaleEnum: FontScaleOption
        get() = runCatching { FontScaleOption.valueOf(profile.fontScale) }.getOrDefault(FontScaleOption.NORMAL)
}

class MainViewModel(application: Application) : AndroidViewModel(application) {
    private val db = AppDatabase.getInstance(application)
    val repository = StudyRepository(db.studyDao())

    private val _selectedTab = MutableStateFlow(MainTab.HOME)
    val selectedTab: StateFlow<MainTab> = _selectedTab

    private val _overlayStack = MutableStateFlow<List<AppOverlay>>(emptyList())
    val overlayStack: StateFlow<List<AppOverlay>> = _overlayStack

    val uiState: StateFlow<DashboardUiState> = combine(
        combine(
            repository.profile,
            repository.topicProgress,
            repository.attempts,
            repository.spacedRepetition,
        ) { profile, topics, attempts, spaced ->
            Quad(profile, topics, attempts, spaced)
        },
        combine(
            repository.favorites,
            repository.reports,
            repository.trialExams,
            repository.unlockedBadges,
            repository.dailyActivities,
        ) { favs, reports, exams, badges, days ->
            Quint(favs, reports, exams, badges, days)
        },
        repository.multiplicationMastery,
    ) { q, qi, mult ->
        DashboardUiState(
            isReady = q.first != null,
            profile = q.first ?: UserProfileEntity(),
            topicProgressMap = q.second.associateBy { it.topicId },
            attempts = q.third,
            spacedRepetition = q.fourth,
            favoriteIds = qi.first.map { it.questionId }.toSet(),
            reportedCount = qi.second.size,
            trialExams = qi.third,
            unlockedBadgeIds = qi.fourth.map { it.badgeId }.toSet(),
            dailyActivities = qi.fifth,
            multiplicationMastery = mult.associateBy { it.key },
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = DashboardUiState(isReady = false),
    )

    init {
        viewModelScope.launch {
            repository.ensureInitialized()
        }
    }

    fun selectTab(tab: MainTab) {
        _selectedTab.value = tab
    }

    fun openOverlay(overlay: AppOverlay) {
        _overlayStack.value = _overlayStack.value + overlay
    }

    fun popOverlay() {
        val current = _overlayStack.value
        if (current.isNotEmpty()) {
            _overlayStack.value = current.dropLast(1)
        }
    }

    fun closeAllOverlays() {
        _overlayStack.value = emptyList()
    }

    fun startPractice(config: PracticeSessionConfig) {
        val state = uiState.value
        val weakWeights = state.subtopicAccuracies.associate { sub ->
            val w = when {
                sub.total == 0 -> 1.5f
                sub.accuracyPercent < 60 -> 3.0f
                sub.accuracyPercent < 75 -> 2.0f
                else -> 1.0f
            }
            sub.subtopicId to w
        }

        val questions: List<Question> = when (config) {
            is PracticeSessionConfig.SubtopicPractice -> {
                QuestionBank.getBySubtopic(config.subtopicId, config.difficulty).shuffled()
            }
            is PracticeSessionConfig.TopicQuiz -> {
                QuestionBank.topicQuizQuestions(config.topicId, config.count)
            }
            is PracticeSessionConfig.MixedReview -> {
                QuestionBank.smartPracticeQuestions(
                    count = config.count,
                    unlockedTopicIds = state.unlockedTopicIds,
                    weakSubtopicWeights = weakWeights,
                    difficultyFilter = config.difficulty,
                )
            }
            is PracticeSessionConfig.SpacedRepetition -> {
                val due = state.dueReviewItems.ifEmpty { state.spacedRepetition }
                due.mapNotNull { QuestionBank.getById(it.questionId) }
            }
            is PracticeSessionConfig.FavoritesPractice -> {
                state.favoriteIds.mapNotNull { QuestionBank.getById(it) }
            }
            is PracticeSessionConfig.PlacementTest -> {
                QuestionBank.placementTestQuestions()
            }
            is PracticeSessionConfig.TrialExam -> {
                QuestionBank.trialExamQuestions()
            }
            is PracticeSessionConfig.WeakAreasPractice -> {
                val weakIds = state.weakSubtopics.map { it.subtopicId }.toSet()
                if (weakIds.isEmpty()) {
                    QuestionBank.smartPracticeQuestions(15, state.unlockedTopicIds, weakWeights)
                } else {
                    QuestionBank.allQuestions.filter { it.subtopicId in weakIds }.shuffled().take(15)
                }
            }
        }

        if (questions.isNotEmpty()) {
            openOverlay(AppOverlay.PracticeSession(config, questions))
        }
    }

    fun startPlacementTestFromOnboarding() {
        val questions = QuestionBank.placementTestQuestions()
        openOverlay(AppOverlay.PracticeSession(PracticeSessionConfig.PlacementTest(), questions))
    }

    fun skipPlacementAndStartFromZero(userName: String) {
        viewModelScope.launch {
            repository.completeOnboarding(userName, placementScorePercent = null, unlockedUpToTopic = 1)
            closeAllOverlays()
        }
    }

    fun finishPlacementTest(scorePercent: Int, userName: String) {
        val unlockTo = when {
            scorePercent >= 85 -> 4
            scorePercent >= 65 -> 3
            scorePercent >= 40 -> 2
            else -> 1
        }
        viewModelScope.launch {
            repository.completeOnboarding(userName, placementScorePercent = scorePercent, unlockedUpToTopic = unlockTo)
            closeAllOverlays()
        }
    }

    fun markChunkCompleted(topicId: Int, chunkId: String) {
        viewModelScope.launch { repository.markChunkCompleted(topicId, chunkId) }
    }

    fun markLessonCompleted(topicId: Int) {
        viewModelScope.launch { repository.markLessonCompleted(topicId) }
    }

    fun recordTopicQuizResult(topicId: Int, scorePercent: Int) {
        viewModelScope.launch { repository.recordTopicQuizResult(topicId, scorePercent) }
    }

    fun recordAttempt(
        question: Question,
        selectedIndex: Int,
        isCorrect: Boolean,
        timeSpentSeconds: Int,
        onResult: (Long) -> Unit = {},
    ) {
        viewModelScope.launch {
            val id = repository.recordQuestionAttempt(
                questionId = question.id,
                topicId = question.topicId,
                subtopicId = question.subtopicId,
                selectedIndex = selectedIndex,
                isCorrect = isCorrect,
                timeSpentSeconds = timeSpentSeconds,
            )
            repository.checkQuestionMilestones(uiState.value.totalQuestionsSolved + 1)
            onResult(id)
        }
    }

    fun setMistakeType(attemptId: Long, questionId: String, type: MistakeType) {
        viewModelScope.launch { repository.updateMistakeType(attemptId, questionId, type) }
    }

    fun toggleFavorite(questionId: String) {
        val isFav = questionId in uiState.value.favoriteIds
        viewModelScope.launch { repository.toggleFavorite(questionId, isFav) }
    }

    fun reportQuestion(questionId: String, reason: String, note: String) {
        viewModelScope.launch { repository.reportQuestion(questionId, reason, note) }
    }

    fun saveTrialExam(correct: Int, wrong: Int, blank: Int, durationSeconds: Int) {
        viewModelScope.launch { repository.saveTrialExam(correct, wrong, blank, durationSeconds) }
    }

    fun recordSpeedGameScore(score: Int) {
        viewModelScope.launch { repository.recordSpeedGameScore(score) }
    }

    fun recordMultiplicationResult(a: Int, b: Int, isCorrect: Boolean) {
        viewModelScope.launch { repository.recordMultiplicationResult(a, b, isCorrect) }
    }

    fun updateMultiplicationBest(score: Int) {
        viewModelScope.launch { repository.updateMultiplicationBest(score) }
    }

    fun setThemeMode(mode: ThemeMode) {
        viewModelScope.launch { repository.updateThemeMode(mode) }
    }

    fun setFontScale(option: FontScaleOption) {
        viewModelScope.launch { repository.updateFontScale(option) }
    }

    fun setReminder(enabled: Boolean, hour: Int, minute: Int) {
        viewModelScope.launch { repository.updateReminder(enabled, hour, minute) }
    }

    fun setWeeklyGoal(goal: Int) {
        viewModelScope.launch { repository.updateWeeklyGoal(goal) }
    }

    fun setExamDate(epochDay: Long) {
        viewModelScope.launch { repository.updateExamDate(epochDay) }
    }

    fun setUserName(name: String) {
        viewModelScope.launch { repository.updateUserName(name) }
    }

    fun unlockTopicManually(topicId: Int) {
        viewModelScope.launch { repository.unlockTopicManually(topicId) }
    }

    fun resetAllProgress() {
        viewModelScope.launch {
            repository.resetAllProgress()
            _overlayStack.value = emptyList()
            _selectedTab.value = MainTab.HOME
        }
    }

    private data class Quad<A, B, C, D>(val first: A, val second: B, val third: C, val fourth: D)
    private data class Quint<A, B, C, D, E>(val first: A, val second: B, val third: C, val fourth: D, val fifth: E)
}
