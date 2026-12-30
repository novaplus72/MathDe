package com.example.data.content

import com.example.model.Question
import kotlin.math.abs

object QuestionBuilder {
    /**
     * Builds a mathematically verified 5-option multiple-choice Question.
     * Ensures all 5 options are unique strings and shuffles them deterministically using [seed].
     */
    fun buildIntQuestion(
        id: String,
        topicId: Int,
        subtopicId: String,
        difficulty: com.example.model.Difficulty,
        prompt: String,
        correctValue: Int,
        distractorCandidates: List<Int>,
        hint1: String,
        hint2: String,
        solutionSteps: List<String>,
        simplerExplanation: String,
        unitSuffix: String = "",
        seed: Int = id.hashCode(),
    ): Question {
        val uniqueValues = mutableListOf(correctValue)
        for (cand in distractorCandidates) {
            if (cand !in uniqueValues) {
                uniqueValues.add(cand)
            }
            if (uniqueValues.size == 5) break
        }
        val stepOptions = listOf(1, -1, 2, -2, 3, -3, 10, -10, 4, -4, 5, -5)
        var idx = 0
        while (uniqueValues.size < 5) {
            val delta = stepOptions[idx % stepOptions.size] + (idx / stepOptions.size) * 7
            val fallback = correctValue + delta
            if (fallback !in uniqueValues) {
                uniqueValues.add(fallback)
            }
            idx++
        }

        val sortedShuffle = uniqueValues.sortedBy { deterministicHash(seed, it) }
        val correctIndex = sortedShuffle.indexOf(correctValue)
        val formatted = sortedShuffle.map { v -> formatNum(v) + unitSuffix }

        return Question(
            id = id,
            topicId = topicId,
            subtopicId = subtopicId,
            difficulty = difficulty,
            prompt = prompt,
            options = formatted,
            correctIndex = correctIndex,
            hint1 = hint1,
            hint2 = hint2,
            solutionSteps = solutionSteps,
            simplerExplanation = simplerExplanation,
            verifiedAnswerText = formatNum(correctValue) + unitSuffix,
        )
    }

    fun buildTextQuestion(
        id: String,
        topicId: Int,
        subtopicId: String,
        difficulty: com.example.model.Difficulty,
        prompt: String,
        correctText: String,
        wrongTexts: List<String>,
        hint1: String,
        hint2: String,
        solutionSteps: List<String>,
        simplerExplanation: String,
        seed: Int = id.hashCode(),
    ): Question {
        val unique = mutableListOf(correctText)
        for (w in wrongTexts) {
            if (w !in unique) unique.add(w)
            if (unique.size == 5) break
        }
        require(unique.size == 5) { "Question $id must have 5 unique options, got ${unique.size}" }
        val shuffled = unique.sortedBy { deterministicHash(seed, it.hashCode()) }
        val correctIndex = shuffled.indexOf(correctText)
        return Question(
            id = id,
            topicId = topicId,
            subtopicId = subtopicId,
            difficulty = difficulty,
            prompt = prompt,
            options = shuffled,
            correctIndex = correctIndex,
            hint1 = hint1,
            hint2 = hint2,
            solutionSteps = solutionSteps,
            simplerExplanation = simplerExplanation,
            verifiedAnswerText = correctText,
        )
    }

    private fun deterministicHash(seed: Int, value: Int): Int {
        var x = seed xor (value * 0x9E3779B9.toInt())
        x = (x xor (x ushr 16)) * 0x45D9F3B
        x = (x xor (x ushr 16)) * 0x45D9F3B
        return x xor (x ushr 16)
    }

    fun formatNum(n: Int): String = if (n < 0) "−${abs(n)}" else n.toString()
    fun wrapNeg(n: Int): String = if (n < 0) "(${formatNum(n)})" else n.toString()
}
