package com.example

import com.example.data.content.CurriculumCatalog
import com.example.data.content.LessonContent
import com.example.data.content.QuestionBank
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class QuestionBankTest {
    @Test
    fun everyReadySubtopicHasAtLeast40VerifiedQuestions() {
        val readyTopics = CurriculumCatalog.readyTopics
        assertEquals(8, readyTopics.size)

        readyTopics.forEach { topic ->
            assertNotNull("Missing lesson for topic ${topic.id}", LessonContent.lessonFor(topic.id))
            val lesson = LessonContent.lessonFor(topic.id)!!
            assertTrue("Topic ${topic.id} must have at least 5 worked examples", lesson.workedExamples.size >= 5)
            assertTrue("Topic ${topic.id} must have common mistakes", lesson.commonMistakes.isNotEmpty())
            assertTrue("Topic ${topic.id} chunks must have check questions", lesson.chunks.all { it.checkQuestions.isNotEmpty() })

            topic.subtopics.forEach { sub ->
                val count = QuestionBank.countForSubtopic(sub.id)
                assertTrue("Subtopic ${sub.id} expected >= 40 questions, got $count", count >= 40)
            }
        }
    }

    @Test
    fun allQuestionsHaveUniqueIdsFiveUniqueOptionsAndValidAnswerKey() {
        val all = QuestionBank.allQuestions
        assertTrue("Expected at least 790 questions across topics 1-8, got ${all.size}", all.size >= 790)

        val uniqueIds = all.map { it.id }.toSet()
        assertEquals("Question IDs must be unique", all.size, uniqueIds.size)

        all.forEach { q ->
            assertEquals("Question ${q.id} must have 5 options", 5, q.options.size)
            assertEquals("Question ${q.id} options must be unique", 5, q.options.toSet().size)
            assertTrue("Question ${q.id} correctIndex out of range", q.correctIndex in 0..4)
            assertEquals(
                "Question ${q.id} answer key mismatch",
                q.verifiedAnswerText,
                q.options[q.correctIndex],
            )
            assertTrue("Question ${q.id} missing hint1", q.hint1.isNotBlank())
            assertTrue("Question ${q.id} missing hint2", q.hint2.isNotBlank())
            assertTrue("Question ${q.id} missing solutionSteps", q.solutionSteps.isNotEmpty())
            assertTrue("Question ${q.id} missing simplerExplanation", q.simplerExplanation.isNotBlank())
        }
    }

    @Test
    fun placementAndTrialExamCountsAreExact() {
        assertEquals(10, QuestionBank.placementTestQuestions().size)
        assertEquals(30, QuestionBank.trialExamQuestions(seed = 42L).size)
    }
}
