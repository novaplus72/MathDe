package com.example.model

enum class Difficulty(val label: String) {
    EASY("Kolay"),
    MEDIUM("Orta"),
    KPSS("İleri"),
}

enum class MistakeType(val label: String, val tip: String) {
    UNKNOWN_CONCEPT("Konuyu bilmiyorum", "Ders kartına kısa bir göz atıp mantığını oturtalım."),
    ARITHMETIC_ERROR("İşlem hatası", "Karalama alanını kullanıp ara adımları yazmak bunu azaltır."),
    MISREAD_QUESTION("Soruyu yanlış anladım", "Önce 'ne soruluyor?' kısmının altını çizmeyi dene."),
    OUT_OF_TIME("Süre yetmedi", "Hızlı işlem oyunuyla gün içinde 2 dakikalık tempo yapalım."),
}

enum class VisualDiagramType {
    PLACE_VALUE_BLOCKS,
    ADDITION_MAKE_TEN,
    MULTIPLICATION_GROUPS,
    DIVISION_REMAINDER,
    ORDER_OF_OPERATIONS_LADDER,
    NESTED_PARENTHESES,
    NUMBER_LINE_NEGATIVE,
    SIGN_RULES_GRID,
    MENTAL_MATH_BRIDGES,
    BALANCE_CHECK_SCALE,
    PARITY_RULES_VISUAL,
    DIVISIBILITY_TRICKS_CHART,
    EBOB_EKOK_LADDER,
    FRACTION_BARS,
    FRACTION_OPERATIONS,
    DECIMAL_SHIFT_ARROW,
    INEQUALITY_RANGE,
    ABSOLUTE_VALUE_DISTANCE,
}

data class Subtopic(
    val id: String,
    val topicId: Int,
    val order: Int,
    val title: String,
    val description: String,
)

data class LessonChunk(
    val id: String,
    val title: String,
    val explanation: String,
    val keyPoint: String,
    val visualType: VisualDiagramType,
    val checkQuestions: List<CheckQuestion>,
)

data class CheckQuestion(
    val prompt: String,
    val options: List<String>,
    val correctIndex: Int,
    val feedbackCorrect: String,
    val feedbackWrong: String,
)

data class WorkedExample(
    val level: Difficulty,
    val title: String,
    val problem: String,
    val steps: List<String>,
    val answer: String,
)

data class CommonMistake(
    val title: String,
    val wrongWay: String,
    val rightWay: String,
    val why: String,
)

data class SummaryCard(
    val topicId: Int,
    val title: String,
    val subtitle: String,
    val goldenRules: List<String>,
    val formulas: List<Pair<String, String>>,
    val quickTip: String,
)

data class TopicLesson(
    val topicId: Int,
    val dailyLifeTitle: String,
    val dailyLifeQuestion: String,
    val dailyLifeHook: String,
    val dailyLifeAnswer: String,
    val chunks: List<LessonChunk>,
    val workedExamples: List<WorkedExample>,
    val commonMistakes: List<CommonMistake>,
    val summaryCard: SummaryCard,
)

data class Topic(
    val id: Int,
    val title: String,
    val shortTitle: String,
    val description: String,
    val estimatedMinutes: Int,
    val isContentReady: Boolean,
    val subtopics: List<Subtopic>,
    val plannedSubtopicTitles: List<String> = emptyList(),
)

data class Question(
    val id: String,
    val topicId: Int,
    val subtopicId: String,
    val difficulty: Difficulty,
    val prompt: String,
    val options: List<String>,
    val correctIndex: Int,
    val hint1: String,
    val hint2: String,
    val solutionSteps: List<String>,
    val simplerExplanation: String,
    val verifiedAnswerText: String,
)

data class BadgeDef(
    val id: String,
    val title: String,
    val description: String,
    val requirementText: String,
    val iconName: String,
)

sealed interface PracticeSessionConfig {
    data class SubtopicPractice(val topicId: Int, val subtopicId: String, val title: String, val difficulty: Difficulty? = null) : PracticeSessionConfig
    data class TopicQuiz(val topicId: Int, val title: String, val count: Int = 15) : PracticeSessionConfig
    data class MixedReview(val title: String = "Karışık Tekrar", val difficulty: Difficulty? = null, val count: Int = 15) : PracticeSessionConfig
    data class SpacedRepetition(val title: String = "Bugünkü Tekrarlar") : PracticeSessionConfig
    data class FavoritesPractice(val title: String = "Favori Sorularım") : PracticeSessionConfig
    data class PlacementTest(val title: String = "Seviye Belirleme Testi") : PracticeSessionConfig
    data class TrialExam(val title: String = "Genel Karma Test (30 Soru)", val durationSeconds: Int = 30 * 60) : PracticeSessionConfig
    data class WeakAreasPractice(val title: String = "Zayıf Konular Çalışması") : PracticeSessionConfig
}

object BadgeCatalog {
    val all = listOf(
        BadgeDef("first_step", "İlk Adım", "İlk soruyu çözdün.", "1 soru çöz", "star"),
        BadgeDef("first_lesson", "Temel Atıldı", "Bir konunun dersini tamamladın.", "1 ders bitir", "school"),
        BadgeDef("streak_3", "İstikrarlı Başlangıç", "3 gün üst üste çalıştın.", "3 günlük seri", "fire"),
        BadgeDef("streak_7", "Haftalık Kahraman", "7 gün üst üste çalıştın.", "7 günlük seri", "trophy"),
        BadgeDef("questions_50", "Ellilik Kulüp", "Toplam 50 soru çözdün.", "50 soru çöz", "bolt"),
        BadgeDef("questions_150", "Azimli Çırak", "Toplam 150 soru çözdün.", "150 soru çöz", "workspace"),
        BadgeDef("topic_master", "Usta Rozeti", "Bir konu testinde %70 ve üzeri aldın.", "Konu testi ≥ %70", "verified"),
        BadgeDef("first_trial", "İlk Genel Test", "30 soruluk karma testi tamamladın.", "1 karma test bitir", "timer"),
        BadgeDef("comeback", "Geri Dönüş", "Ara verdikten sonra tekrar masaya oturdun.", "Yeniden başla", "favorite"),
        BadgeDef("speed_demon", "Hızlı Zihin", "Hızlı işlem oyununda 12+ doğru yaptın.", "Oyunda 12+ doğru", "speed"),
    )
}
