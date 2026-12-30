package com.example.data

import com.example.data.content.CurriculumCatalog
import com.example.data.db.DailyActivityEntity
import com.example.data.db.FavoriteQuestionEntity
import com.example.data.db.MultiplicationPairEntity
import com.example.data.db.QuestionAttemptEntity
import com.example.data.db.ReportedQuestionEntity
import com.example.data.db.SpacedRepetitionEntity
import com.example.data.db.StudyDao
import com.example.data.db.TopicProgressEntity
import com.example.data.db.TrialExamEntity
import com.example.data.db.UnlockedBadgeEntity
import com.example.data.db.UserProfileEntity
import com.example.model.MistakeType
import com.example.ui.theme.FontScaleOption
import com.example.ui.theme.ThemeMode
import kotlinx.coroutines.flow.Flow
import java.util.concurrent.TimeUnit

class StudyRepository(private val dao: StudyDao) {

    val profile: Flow<UserProfileEntity?> = dao.observeProfile()
    val topicProgress: Flow<List<TopicProgressEntity>> = dao.observeTopicProgress()
    val attempts: Flow<List<QuestionAttemptEntity>> = dao.observeAllAttempts()
    val spacedRepetition: Flow<List<SpacedRepetitionEntity>> = dao.observeSpacedRepetition()
    val favorites: Flow<List<FavoriteQuestionEntity>> = dao.observeFavorites()
    val reports: Flow<List<ReportedQuestionEntity>> = dao.observeReports()
    val trialExams: Flow<List<TrialExamEntity>> = dao.observeTrialExams()
    val unlockedBadges: Flow<List<UnlockedBadgeEntity>> = dao.observeBadges()
    val dailyActivities: Flow<List<DailyActivityEntity>> = dao.observeDailyActivity()
    val multiplicationMastery: Flow<List<MultiplicationPairEntity>> = dao.observeMultiplicationMastery()

    companion object {
        private val SPACED_DAYS = longArrayOf(1L, 3L, 7L, 30L)
        fun todayEpochDay(): Long = System.currentTimeMillis() / TimeUnit.DAYS.toMillis(1)
    }

    suspend fun ensureInitialized() {
        val existing = dao.getProfileOnce()
        if (existing == null) {
            dao.upsertProfile(UserProfileEntity())
        }
        val t1 = dao.getTopicProgress(1)
        if (t1 == null) {
            val initialTopics = (1..18).map { id ->
                TopicProgressEntity(
                    topicId = id,
                    status = if (id == 1) "AVAILABLE" else "LOCKED",
                )
            }
            dao.upsertAllTopicProgress(initialTopics)
        }
    }

    suspend fun completeOnboarding(userName: String, placementScorePercent: Int?, unlockedUpToTopic: Int) {
        val current = dao.getProfileOnce() ?: UserProfileEntity()
        dao.upsertProfile(
            current.copy(
                onboardingCompleted = true,
                placementCompleted = placementScorePercent != null,
                placementScorePercent = placementScorePercent ?: 0,
                userName = userName.trim(),
            )
        )
        val maxReadyId = CurriculumCatalog.readyTopics.maxOfOrNull { it.id } ?: 4
        val updates = (1..18).map { id ->
            val prev = dao.getTopicProgress(id)
            val status = when {
                id <= maxReadyId && id < unlockedUpToTopic -> "COMPLETED"
                id <= maxReadyId && id == unlockedUpToTopic -> "AVAILABLE"
                id <= maxReadyId -> prev?.status ?: "LOCKED"
                else -> "LOCKED"
            }
            TopicProgressEntity(
                topicId = id,
                status = if (prev?.status == "COMPLETED") "COMPLETED" else status,
                completedChunkIds = prev?.completedChunkIds ?: "",
                lessonCompleted = prev?.lessonCompleted ?: (id < unlockedUpToTopic),
                bestQuizScorePercent = prev?.bestQuizScorePercent ?: 0,
                needsRemediation = prev?.needsRemediation ?: false,
                lastStudiedAtMillis = prev?.lastStudiedAtMillis ?: 0L,
            )
        }
        dao.upsertAllTopicProgress(updates)
    }

    suspend fun markChunkCompleted(topicId: Int, chunkId: String) {
        val current = dao.getTopicProgress(topicId)
            ?: TopicProgressEntity(topicId = topicId, status = "IN_PROGRESS")
        val set = current.completedChunkIds.split(",").filter { it.isNotBlank() }.toMutableSet()
        set.add(chunkId)
        val newStatus = if (current.status == "COMPLETED") "COMPLETED" else "IN_PROGRESS"
        dao.upsertTopicProgress(
            current.copy(
                status = newStatus,
                completedChunkIds = set.joinToString(","),
                lastStudiedAtMillis = System.currentTimeMillis(),
            )
        )
        recordStudyActivity(questionsAdded = 0, correctAdded = 0, secondsAdded = 60, chunksAdded = 1)
    }

    suspend fun markLessonCompleted(topicId: Int) {
        val current = dao.getTopicProgress(topicId)
            ?: TopicProgressEntity(topicId = topicId, status = "IN_PROGRESS")
        val newStatus = if (current.status == "COMPLETED") "COMPLETED" else "IN_PROGRESS"
        dao.upsertTopicProgress(
            current.copy(
                status = newStatus,
                lessonCompleted = true,
                needsRemediation = false,
                lastStudiedAtMillis = System.currentTimeMillis(),
            )
        )
        dao.insertBadge(UnlockedBadgeEntity("first_lesson"))
        touchStreak()
    }

    suspend fun recordTopicQuizResult(topicId: Int, scorePercent: Int) {
        val current = dao.getTopicProgress(topicId)
            ?: TopicProgressEntity(topicId = topicId, status = "IN_PROGRESS")
        val passed = scorePercent >= 70
        val newStatus = when {
            passed -> "COMPLETED"
            current.status == "COMPLETED" -> "COMPLETED"
            else -> "IN_PROGRESS"
        }
        dao.upsertTopicProgress(
            current.copy(
                status = newStatus,
                bestQuizScorePercent = maxOf(current.bestQuizScorePercent, scorePercent),
                needsRemediation = !passed,
                lastStudiedAtMillis = System.currentTimeMillis(),
            )
        )
        if (passed) {
            dao.insertBadge(UnlockedBadgeEntity("topic_master"))
            // Unlock next topic if within available modules
            val nextId = topicId + 1
            val maxReadyId = CurriculumCatalog.readyTopics.maxOfOrNull { it.id } ?: 4
            if (nextId <= maxReadyId) {
                val next = dao.getTopicProgress(nextId)
                if (next == null || next.status == "LOCKED") {
                    dao.upsertTopicProgress(
                        TopicProgressEntity(topicId = nextId, status = "AVAILABLE")
                    )
                }
            }
        }
    }

    suspend fun recordQuestionAttempt(
        questionId: String,
        topicId: Int,
        subtopicId: String,
        selectedIndex: Int,
        isCorrect: Boolean,
        timeSpentSeconds: Int,
        mistakeType: MistakeType? = null,
    ): Long {
        val attemptId = dao.insertAttempt(
            QuestionAttemptEntity(
                questionId = questionId,
                topicId = topicId,
                subtopicId = subtopicId,
                selectedIndex = selectedIndex,
                isCorrect = isCorrect,
                timeSpentSeconds = timeSpentSeconds.coerceAtLeast(1),
                mistakeType = mistakeType?.name,
            )
        )

        val now = System.currentTimeMillis()
        val existingSr = dao.getSpacedItem(questionId)
        if (isCorrect) {
            if (existingSr != null) {
                val nextStage = existingSr.stage + 1
                if (nextStage >= SPACED_DAYS.size) {
                    dao.deleteSpacedItem(questionId)
                } else {
                    val delayMillis = TimeUnit.DAYS.toMillis(SPACED_DAYS[nextStage])
                    dao.upsertSpacedItem(
                        existingSr.copy(
                            stage = nextStage,
                            nextReviewAtMillis = now + delayMillis,
                        )
                    )
                }
            }
        } else {
            val delayMillis = TimeUnit.DAYS.toMillis(SPACED_DAYS[0])
            dao.upsertSpacedItem(
                SpacedRepetitionEntity(
                    questionId = questionId,
                    topicId = topicId,
                    subtopicId = subtopicId,
                    stage = 0,
                    nextReviewAtMillis = now + delayMillis,
                    lastWrongAtMillis = now,
                    mistakeType = mistakeType?.name ?: MistakeType.UNKNOWN_CONCEPT.name,
                )
            )
        }

        // Mark topic as in progress if still available
        val topicProg = dao.getTopicProgress(topicId)
        if (topicProg != null && topicProg.status == "AVAILABLE") {
            dao.upsertTopicProgress(
                topicProg.copy(status = "IN_PROGRESS", lastStudiedAtMillis = now)
            )
        }

        recordStudyActivity(
            questionsAdded = 1,
            correctAdded = if (isCorrect) 1 else 0,
            secondsAdded = timeSpentSeconds.coerceIn(2, 600),
            chunksAdded = 0,
        )
        dao.insertBadge(UnlockedBadgeEntity("first_step"))
        return attemptId
    }

    suspend fun updateMistakeType(attemptId: Long, questionId: String, mistakeType: MistakeType) {
        dao.updateAttemptMistakeType(attemptId, mistakeType.name)
        val existingSr = dao.getSpacedItem(questionId)
        if (existingSr != null) {
            dao.upsertSpacedItem(existingSr.copy(mistakeType = mistakeType.name))
        }
    }

    suspend fun toggleFavorite(questionId: String, currentlyFavorite: Boolean) {
        if (currentlyFavorite) {
            dao.deleteFavorite(questionId)
        } else {
            dao.insertFavorite(FavoriteQuestionEntity(questionId = questionId))
        }
    }

    suspend fun reportQuestion(questionId: String, reason: String, note: String) {
        dao.insertReport(
            ReportedQuestionEntity(
                questionId = questionId,
                reason = reason,
                note = note.trim(),
            )
        )
    }

    suspend fun saveTrialExam(correct: Int, wrong: Int, blank: Int, durationSeconds: Int) {
        val net = correct - (wrong / 4f)
        dao.insertTrialExam(
            TrialExamEntity(
                totalQuestions = correct + wrong + blank,
                correctCount = correct,
                wrongCount = wrong,
                blankCount = blank,
                netScore = net,
                durationSeconds = durationSeconds,
            )
        )
        dao.insertBadge(UnlockedBadgeEntity("first_trial"))
        touchStreak()
    }

    suspend fun recordSpeedGameScore(score: Int) {
        val current = dao.getProfileOnce() ?: UserProfileEntity()
        if (score > current.speedGameBestScore) {
            dao.upsertProfile(current.copy(speedGameBestScore = score))
        }
        if (score >= 12) {
            dao.insertBadge(UnlockedBadgeEntity("speed_demon"))
        }
        recordStudyActivity(questionsAdded = 0, correctAdded = 0, secondsAdded = 60, chunksAdded = 0)
    }

    suspend fun recordMultiplicationResult(a: Int, b: Int, isCorrect: Boolean) {
        val key = "${minOf(a, b)}_x_${maxOf(a, b)}"
        val existing = dao.getMultiplicationPair(key)
            ?: MultiplicationPairEntity(key = key, a = minOf(a, b), b = maxOf(a, b))
        dao.upsertMultiplicationPair(
            existing.copy(
                correctCount = existing.correctCount + if (isCorrect) 1 else 0,
                wrongCount = existing.wrongCount + if (isCorrect) 0 else 1,
            )
        )
    }

    suspend fun updateMultiplicationBest(score: Int) {
        val current = dao.getProfileOnce() ?: UserProfileEntity()
        if (score > current.multiplicationBestScore) {
            dao.upsertProfile(current.copy(multiplicationBestScore = score))
        }
    }

    private suspend fun recordStudyActivity(
        questionsAdded: Int,
        correctAdded: Int,
        secondsAdded: Int,
        chunksAdded: Int,
    ) {
        val today = todayEpochDay()
        val existing = dao.getDailyActivity(today) ?: DailyActivityEntity(epochDay = today)
        dao.upsertDailyActivity(
            existing.copy(
                questionsSolved = existing.questionsSolved + questionsAdded,
                correctCount = existing.correctCount + correctAdded,
                studySeconds = existing.studySeconds + secondsAdded,
                lessonChunksDone = existing.lessonChunksDone + chunksAdded,
            )
        )
        touchStreak()
    }

    private suspend fun touchStreak() {
        val today = todayEpochDay()
        val current = dao.getProfileOnce() ?: UserProfileEntity()
        val last = current.lastStudyEpochDay
        val newStreak: Int
        val cameBack: Boolean
        when {
            last == today -> {
                newStreak = maxOf(1, current.currentStreak)
                cameBack = current.cameBackAfterBreak
            }
            last == today - 1L -> {
                newStreak = current.currentStreak + 1
                cameBack = false
            }
            last > 0L && last < today - 1L -> {
                newStreak = 1
                cameBack = true
                dao.insertBadge(UnlockedBadgeEntity("comeback"))
            }
            else -> {
                newStreak = 1
                cameBack = false
            }
        }
        val longest = maxOf(current.longestStreak, newStreak)
        dao.upsertProfile(
            current.copy(
                currentStreak = newStreak,
                longestStreak = longest,
                lastStudyEpochDay = today,
                cameBackAfterBreak = cameBack,
            )
        )
        if (newStreak >= 3) dao.insertBadge(UnlockedBadgeEntity("streak_3"))
        if (newStreak >= 7) dao.insertBadge(UnlockedBadgeEntity("streak_7"))
    }

    suspend fun checkQuestionMilestones(totalAttempts: Int) {
        if (totalAttempts >= 50) dao.insertBadge(UnlockedBadgeEntity("questions_50"))
        if (totalAttempts >= 150) dao.insertBadge(UnlockedBadgeEntity("questions_150"))
    }

    suspend fun updateThemeMode(mode: ThemeMode) {
        val current = dao.getProfileOnce() ?: UserProfileEntity()
        dao.upsertProfile(current.copy(themeMode = mode.name))
    }

    suspend fun updateFontScale(option: FontScaleOption) {
        val current = dao.getProfileOnce() ?: UserProfileEntity()
        dao.upsertProfile(current.copy(fontScale = option.name))
    }

    suspend fun updateReminder(enabled: Boolean, hour: Int, minute: Int) {
        val current = dao.getProfileOnce() ?: UserProfileEntity()
        dao.upsertProfile(
            current.copy(
                reminderEnabled = enabled,
                reminderHour = hour,
                reminderMinute = minute,
            )
        )
    }

    suspend fun updateWeeklyGoal(goal: Int) {
        val current = dao.getProfileOnce() ?: UserProfileEntity()
        dao.upsertProfile(current.copy(weeklyQuestionGoal = goal, dailyQuestionGoal = (goal / 6).coerceAtLeast(10)))
    }

    suspend fun updateExamDate(epochDay: Long) {
        val current = dao.getProfileOnce() ?: UserProfileEntity()
        dao.upsertProfile(current.copy(targetExamEpochDay = epochDay))
    }

    suspend fun updateUserName(name: String) {
        val current = dao.getProfileOnce() ?: UserProfileEntity()
        dao.upsertProfile(current.copy(userName = name.trim()))
    }

    suspend fun unlockTopicManually(topicId: Int) {
        val prev = dao.getTopicProgress(topicId)
        if (prev == null || prev.status == "LOCKED") {
            dao.upsertTopicProgress(TopicProgressEntity(topicId = topicId, status = "AVAILABLE"))
        }
    }

    suspend fun resetAllProgress() {
        dao.clearTopicProgress()
        dao.clearAttempts()
        dao.clearSpacedRepetition()
        dao.clearFavorites()
        dao.clearReports()
        dao.clearTrialExams()
        dao.clearBadges()
        dao.clearDailyActivity()
        dao.clearMultiplicationMastery()
        dao.upsertProfile(UserProfileEntity())
        val initialTopics = (1..18).map { id ->
            TopicProgressEntity(
                topicId = id,
                status = if (id == 1) "AVAILABLE" else "LOCKED",
            )
        }
        dao.upsertAllTopicProgress(initialTopics)
    }
}
