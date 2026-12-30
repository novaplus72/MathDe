package com.example.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

@Dao
interface StudyDao {
    // Profile
    @Query("SELECT * FROM user_profile WHERE id = 1")
    fun observeProfile(): Flow<UserProfileEntity?>

    @Query("SELECT * FROM user_profile WHERE id = 1")
    suspend fun getProfileOnce(): UserProfileEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertProfile(profile: UserProfileEntity)

    // Topic progress
    @Query("SELECT * FROM topic_progress ORDER BY topicId ASC")
    fun observeTopicProgress(): Flow<List<TopicProgressEntity>>

    @Query("SELECT * FROM topic_progress WHERE topicId = :topicId")
    suspend fun getTopicProgress(topicId: Int): TopicProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertTopicProgress(progress: TopicProgressEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertAllTopicProgress(list: List<TopicProgressEntity>)

    // Question attempts
    @Query("SELECT * FROM question_attempts ORDER BY timestampMillis DESC")
    fun observeAllAttempts(): Flow<List<QuestionAttemptEntity>>

    @Insert
    suspend fun insertAttempt(attempt: QuestionAttemptEntity): Long

    @Query("UPDATE question_attempts SET mistakeType = :mistakeType WHERE id = :attemptId")
    suspend fun updateAttemptMistakeType(attemptId: Long, mistakeType: String)

    // Spaced repetition
    @Query("SELECT * FROM spaced_repetition ORDER BY nextReviewAtMillis ASC")
    fun observeSpacedRepetition(): Flow<List<SpacedRepetitionEntity>>

    @Query("SELECT * FROM spaced_repetition WHERE questionId = :questionId")
    suspend fun getSpacedItem(questionId: String): SpacedRepetitionEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertSpacedItem(item: SpacedRepetitionEntity)

    @Query("DELETE FROM spaced_repetition WHERE questionId = :questionId")
    suspend fun deleteSpacedItem(questionId: String)

    // Favorites
    @Query("SELECT * FROM favorite_questions ORDER BY addedAtMillis DESC")
    fun observeFavorites(): Flow<List<FavoriteQuestionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavorite(item: FavoriteQuestionEntity)

    @Query("DELETE FROM favorite_questions WHERE questionId = :questionId")
    suspend fun deleteFavorite(questionId: String)

    // Reported questions
    @Query("SELECT * FROM reported_questions ORDER BY timestampMillis DESC")
    fun observeReports(): Flow<List<ReportedQuestionEntity>>

    @Insert
    suspend fun insertReport(report: ReportedQuestionEntity)

    // Trial exams
    @Query("SELECT * FROM trial_exams ORDER BY timestampMillis ASC")
    fun observeTrialExams(): Flow<List<TrialExamEntity>>

    @Insert
    suspend fun insertTrialExam(exam: TrialExamEntity)

    // Badges
    @Query("SELECT * FROM unlocked_badges ORDER BY unlockedAtMillis DESC")
    fun observeBadges(): Flow<List<UnlockedBadgeEntity>>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertBadge(badge: UnlockedBadgeEntity)

    // Daily activity
    @Query("SELECT * FROM daily_activity ORDER BY epochDay DESC")
    fun observeDailyActivity(): Flow<List<DailyActivityEntity>>

    @Query("SELECT * FROM daily_activity WHERE epochDay = :epochDay")
    suspend fun getDailyActivity(epochDay: Long): DailyActivityEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertDailyActivity(activity: DailyActivityEntity)

    // Multiplication mastery
    @Query("SELECT * FROM multiplication_mastery")
    fun observeMultiplicationMastery(): Flow<List<MultiplicationPairEntity>>

    @Query("SELECT * FROM multiplication_mastery WHERE key = :key")
    suspend fun getMultiplicationPair(key: String): MultiplicationPairEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertMultiplicationPair(pair: MultiplicationPairEntity)

    // Full reset
    @Query("DELETE FROM topic_progress")
    suspend fun clearTopicProgress()

    @Query("DELETE FROM question_attempts")
    suspend fun clearAttempts()

    @Query("DELETE FROM spaced_repetition")
    suspend fun clearSpacedRepetition()

    @Query("DELETE FROM favorite_questions")
    suspend fun clearFavorites()

    @Query("DELETE FROM reported_questions")
    suspend fun clearReports()

    @Query("DELETE FROM trial_exams")
    suspend fun clearTrialExams()

    @Query("DELETE FROM unlocked_badges")
    suspend fun clearBadges()

    @Query("DELETE FROM daily_activity")
    suspend fun clearDailyActivity()

    @Query("DELETE FROM multiplication_mastery")
    suspend fun clearMultiplicationMastery()
}
