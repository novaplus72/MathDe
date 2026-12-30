package com.example.data.content

import com.example.model.Difficulty
import com.example.model.Question
import kotlin.random.Random

object QuestionBank {
    val allQuestions: List<Question> by lazy {
        Topic1Questions.buildAll() +
            Topic2Questions.buildAll() +
            Topic3Questions.buildAll() +
            Topic4Questions.buildAll() +
            Topic5Questions.buildAll() +
            Topic6Questions.buildAll() +
            Topic7Questions.buildAll() +
            Topic8Questions.buildAll()
    }

    private val byId: Map<String, Question> by lazy {
        allQuestions.associateBy { it.id }
    }

    fun getById(id: String): Question? = byId[id]

    fun getByTopic(topicId: Int): List<Question> = allQuestions.filter { it.topicId == topicId }

    fun getBySubtopic(subtopicId: String, difficulty: Difficulty? = null): List<Question> =
        allQuestions.filter { it.subtopicId == subtopicId && (difficulty == null || it.difficulty == difficulty) }

    fun countForSubtopic(subtopicId: String): Int =
        allQuestions.count { it.subtopicId == subtopicId }

    fun placementTestQuestions(): List<Question> {
        val t1 = getByTopic(1)
        val t2 = getByTopic(2)
        val t3 = getByTopic(3)
        val t4 = getByTopic(4)
        return listOfNotNull(
            t1.firstOrNull { it.difficulty == Difficulty.EASY },
            t1.firstOrNull { it.difficulty == Difficulty.MEDIUM },
            t1.firstOrNull { it.difficulty == Difficulty.KPSS },
            t2.firstOrNull { it.subtopicId == "t2_s1" && it.difficulty == Difficulty.MEDIUM },
            t2.firstOrNull { it.subtopicId == "t2_s3" && it.difficulty == Difficulty.MEDIUM },
            t2.firstOrNull { it.subtopicId == "t2_s3" && it.difficulty == Difficulty.KPSS },
            t3.firstOrNull { it.subtopicId == "t3_s1" && it.difficulty == Difficulty.MEDIUM },
            t3.firstOrNull { it.subtopicId == "t3_s2" && it.difficulty == Difficulty.KPSS },
            t4.firstOrNull { it.subtopicId == "t4_s1" && it.difficulty == Difficulty.MEDIUM },
            t4.firstOrNull { it.subtopicId == "t4_s2" && it.difficulty == Difficulty.KPSS },
        )
    }

    fun smartPracticeQuestions(
        count: Int,
        unlockedTopicIds: Set<Int>,
        weakSubtopicWeights: Map<String, Float>,
        difficultyFilter: Difficulty? = null,
        seed: Long = System.currentTimeMillis(),
    ): List<Question> {
        val rng = Random(seed)
        val allowed = allQuestions.filter {
            it.topicId in unlockedTopicIds && (difficultyFilter == null || it.difficulty == difficultyFilter)
        }.ifEmpty { allQuestions.filter { difficultyFilter == null || it.difficulty == difficultyFilter } }

        val weighted = allowed.map { q ->
            val w = weakSubtopicWeights[q.subtopicId] ?: 1.0f
            q to (rng.nextFloat() * w)
        }.sortedByDescending { it.second }.map { it.first }

        return weighted.take(count)
    }

    fun topicQuizQuestions(topicId: Int, count: Int = 15, seed: Long = System.currentTimeMillis()): List<Question> {
        val rng = Random(seed)
        val pool = getByTopic(topicId)
        val easy = pool.filter { it.difficulty == Difficulty.EASY }.shuffled(rng)
        val med = pool.filter { it.difficulty == Difficulty.MEDIUM }.shuffled(rng)
        val kpss = pool.filter { it.difficulty == Difficulty.KPSS }.shuffled(rng)
        val selected = (easy.take(5) + med.take(5) + kpss.take(5)).toMutableList()
        if (selected.size < count) {
            val rest = pool.filter { it !in selected }.shuffled(rng)
            selected.addAll(rest.take(count - selected.size))
        }
        return selected.take(count).shuffled(rng)
    }

    fun trialExamQuestions(seed: Long = System.currentTimeMillis()): List<Question> {
        val rng = Random(seed)
        val result = mutableListOf<Question>()
        // 30 questions balanced across Topics 1-8 (3, 4, 3, 4, 4, 4, 4, 4 = 30)
        val quotas = mapOf(1 to 3, 2 to 4, 3 to 3, 4 to 4, 5 to 4, 6 to 4, 7 to 4, 8 to 4)
        quotas.forEach { (topicId, quota) ->
            val pool = getByTopic(topicId)
            val easy = pool.filter { it.difficulty == Difficulty.EASY }.shuffled(rng)
            val med = pool.filter { it.difficulty == Difficulty.MEDIUM }.shuffled(rng)
            val kpss = pool.filter { it.difficulty == Difficulty.KPSS }.shuffled(rng)
            val easyCount = 1
            val medCount = if (quota >= 4) 2 else 1
            val advCount = (quota - easyCount - medCount).coerceAtLeast(1)
            result.addAll(easy.take(easyCount) + med.take(medCount) + kpss.take(advCount))
        }
        return result.shuffled(rng).take(30)
    }
}
