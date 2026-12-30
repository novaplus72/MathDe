package com.example.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "user_profile")
data class UserProfileEntity(
    @PrimaryKey val id: Int = 1,
    val onboardingCompleted: Boolean = false,
    val placementCompleted: Boolean = false,
    val placementScorePercent: Int = 0,
    val userName: String = "",
    val dailyQuestionGoal: Int = 20,
    val dailyMinuteGoal: Int = 60,
    val weeklyQuestionGoal: Int = 120,
    val currentStreak: Int = 0,
    val longestStreak: Int = 0,
    val lastStudyEpochDay: Long = 0L,
    val targetExamEpochDay: Long = 21472L, // ~15 Ekim 2028
    val themeMode: String = "SYSTEM",
    val fontScale: String = "NORMAL",
    val reminderEnabled: Boolean = false,
    val reminderHour: Int = 20,
    val reminderMinute: Int = 0,
    val multiplicationBestScore: Int = 0,
    val speedGameBestScore: Int = 0,
    val cameBackAfterBreak: Boolean = false,
)

@Entity(tableName = "topic_progress")
data class TopicProgressEntity(
    @PrimaryKey val topicId: Int,
    val status: String, // LOCKED, AVAILABLE, IN_PROGRESS, COMPLETED
    val completedChunkIds: String = "", // comma-separated
    val lessonCompleted: Boolean = false,
    val bestQuizScorePercent: Int = 0,
    val needsRemediation: Boolean = false,
    val lastStudiedAtMillis: Long = 0L,
)

@Entity(tableName = "question_attempts")
data class QuestionAttemptEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val questionId: String,
    val topicId: Int,
    val subtopicId: String,
    val selectedIndex: Int,
    val isCorrect: Boolean,
    val timeSpentSeconds: Int,
    val mistakeType: String? = null, // MistakeType name
    val timestampMillis: Long = System.currentTimeMillis(),
)

@Entity(tableName = "spaced_repetition")
data class SpacedRepetitionEntity(
    @PrimaryKey val questionId: String,
    val topicId: Int,
    val subtopicId: String,
    val stage: Int, // 0 -> +1d, 1 -> +3d, 2 -> +7d, 3 -> +30d, 4 -> mastered
    val nextReviewAtMillis: Long,
    val lastWrongAtMillis: Long,
    val mistakeType: String,
)

@Entity(tableName = "favorite_questions")
data class FavoriteQuestionEntity(
    @PrimaryKey val questionId: String,
    val addedAtMillis: Long = System.currentTimeMillis(),
)

@Entity(tableName = "reported_questions")
data class ReportedQuestionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val questionId: String,
    val reason: String,
    val note: String,
    val timestampMillis: Long = System.currentTimeMillis(),
)

@Entity(tableName = "trial_exams")
data class TrialExamEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val timestampMillis: Long = System.currentTimeMillis(),
    val totalQuestions: Int,
    val correctCount: Int,
    val wrongCount: Int,
    val blankCount: Int,
    val netScore: Float,
    val durationSeconds: Int,
)

@Entity(tableName = "unlocked_badges")
data class UnlockedBadgeEntity(
    @PrimaryKey val badgeId: String,
    val unlockedAtMillis: Long = System.currentTimeMillis(),
)

@Entity(tableName = "daily_activity")
data class DailyActivityEntity(
    @PrimaryKey val epochDay: Long,
    val questionsSolved: Int = 0,
    val correctCount: Int = 0,
    val studySeconds: Int = 0,
    val lessonChunksDone: Int = 0,
)

@Entity(tableName = "multiplication_mastery")
data class MultiplicationPairEntity(
    @PrimaryKey val key: String, // "a_x_b"
    val a: Int,
    val b: Int,
    val correctCount: Int = 0,
    val wrongCount: Int = 0,
)
