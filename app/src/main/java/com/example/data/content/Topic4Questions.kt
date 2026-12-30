package com.example.data.content

import com.example.model.Difficulty
import com.example.model.Question
import kotlin.math.abs

object Topic4Questions {
    fun buildAll(): List<Question> = buildAddSubQuestions() + buildMulDivMixedQuestions()

    // Subtopic t4_s1: Sayı Doğrusu, Toplama ve Çıkarma (42 questions)
    private fun buildAddSubQuestions(): List<Question> {
        val list = mutableListOf<Question>()

        // 14 EASY: same sign and opposite sign basic sums
        val easyPairs = listOf(
            -4 to -5, -7 to -3, -6 to -8, -9 to -2, -5 to -11, -8 to -7, -12 to -4,
            -8 to 5, -10 to 4, -6 to 9, -3 to 8, -12 to 7, -5 to 11, -9 to 9,
        )
        easyPairs.forEachIndexed { idx, (a, b) ->
            val ans = a + b
            val fA = QuestionBuilder.wrapNeg(a)
            val fB = QuestionBuilder.wrapNeg(b)
            list.add(
                QuestionBuilder.buildIntQuestion(
                    id = "t4_s1_e_${idx + 1}",
                    topicId = 4,
                    subtopicId = "t4_s1",
                    difficulty = Difficulty.EASY,
                    prompt = "$fA + $fB işleminin sonucu kaçtır?",
                    correctValue = ans,
                    distractorCandidates = listOf(-ans, a - b, abs(a) + abs(b), ans + 1, ans - 1),
                    hint1 = "Artı = cebindeki para, Eksi = borç olarak düşün.",
                    hint2 = if (b < 0) "İkisi de borç: miktarları topla ve önüne eksi koy." else "Büyükten küçüğü çıkar, büyük sayının işaretini al.",
                    solutionSteps = listOf(
                        if (b < 0) "Aynı işaretli: ${abs(a)} + ${abs(b)} = ${abs(ans)}, ortak işaret (−) ⇒ ${QuestionBuilder.formatNum(ans)}."
                        else "Zıt işaretli: |${abs(a)} − ${abs(b)}| = ${abs(ans)}, büyük olanın işareti ⇒ ${QuestionBuilder.formatNum(ans)}.",
                    ),
                    simplerExplanation = if (b < 0) "${abs(a)} TL borcun vardı, ${abs(b)} TL daha borçlandın. Toplam ${abs(ans)} TL borç (${QuestionBuilder.formatNum(ans)})!"
                    else "${abs(a)} TL borcun vardı, $b TL ödedin. Son durum: ${QuestionBuilder.formatNum(ans)}!",
                )
            )
        }

        // 14 MEDIUM: double negative a - (-b)
        val medPairs = listOf(
            5 to -3, 8 to -4, -6 to -9, -10 to -4, 7 to -8, -3 to -11, 12 to -5,
            -9 to -9, -14 to -6, 0 to -7, -15 to -10, 4 to -12, -2 to -8, 9 to -6,
        )
        medPairs.forEachIndexed { idx, (a, b) ->
            val ans = a - b // b is negative so -(-k) = +k
            val fA = QuestionBuilder.wrapNeg(a)
            val fB = QuestionBuilder.wrapNeg(b)
            val posB = abs(b)
            list.add(
                QuestionBuilder.buildIntQuestion(
                    id = "t4_s1_m_${idx + 1}",
                    topicId = 4,
                    subtopicId = "t4_s1",
                    difficulty = Difficulty.MEDIUM,
                    prompt = "$fA − $fB işleminin sonucu kaçtır?",
                    correctValue = ans,
                    distractorCandidates = listOf(a + b, -ans, a + posB + 2, a + posB - 2),
                    hint1 = "Yan yana iki eksi (−(−...)) neye dönüşür?",
                    hint2 = "−(−$posB) = +$posB. Yani $fA + $posB!",
                    solutionSteps = list.addSteps(
                        "Yan yana iki eksi artı olur: −$fB = +$posB.",
                        "Yeni işlem: $fA + $posB = ${QuestionBuilder.formatNum(ans)}.",
                    ),
                    simplerExplanation = "Birisi senin $posB TL borcunu sildi! Bu sana +$posB TL kazanç gibidir: $fA + $posB = ${QuestionBuilder.formatNum(ans)}.",
                )
            )
        }

        // 14 KPSS: termometre / asansör / 3 terimli işaretli işlemler
        for (idx in 0 until 14) {
            if (idx < 7) {
                val startTemp = -3 - idx * 2
                val rise = 6 + idx * 2
                val drop = 4 + (idx % 4)
                val ans = startTemp + rise - drop
                list.add(
                    QuestionBuilder.buildIntQuestion(
                        id = "t4_s1_k_${idx + 1}",
                        topicId = 4,
                        subtopicId = "t4_s1",
                        difficulty = Difficulty.KPSS,
                        prompt = "Gece sıcaklığı ${QuestionBuilder.formatNum(startTemp)}°C olan bir şehirde sıcaklık önce $rise°C artmış, sonra $drop°C azalmıştır. Son sıcaklık kaç °C'dir?",
                        correctValue = ans,
                        distractorCandidates = listOf(-ans, startTemp + rise + drop, startTemp - rise + drop, ans + 2, ans - 2),
                        hint1 = "Artış (+), azalış (−) demektir.",
                        hint2 = "${QuestionBuilder.formatNum(startTemp)} + $rise − $drop işlemini soldan sağa yap.",
                        solutionSteps = listOf(
                            "Artış sonrası: ${QuestionBuilder.formatNum(startTemp)} + $rise = ${QuestionBuilder.formatNum(startTemp + rise)}°C.",
                            "Azalış sonrası: ${QuestionBuilder.formatNum(startTemp + rise)} − $drop = ${QuestionBuilder.formatNum(ans)}°C.",
                        ),
                        simplerExplanation = "Net değişim: $rise yükseldi, $drop düştü → toplam +${rise - drop}°C yükseldi! ${QuestionBuilder.formatNum(startTemp)} + ${rise - drop} = ${QuestionBuilder.formatNum(ans)}°C.",
                    )
                )
            } else {
                val a = -2 - (idx % 6)
                val b = -(3 + (idx % 5))
                val c = -(1 + (idx % 4))
                val ans = a - b + c
                list.add(
                    QuestionBuilder.buildIntQuestion(
                        id = "t4_s1_k_${idx + 1}",
                        topicId = 4,
                        subtopicId = "t4_s1",
                        difficulty = Difficulty.KPSS,
                        prompt = "${QuestionBuilder.wrapNeg(a)} − ${QuestionBuilder.wrapNeg(b)} + ${QuestionBuilder.wrapNeg(c)} işleminin sonucu kaçtır?",
                        correctValue = ans,
                        distractorCandidates = listOf(-ans, a + b + c, a - b - c, ans + 2, ans - 2),
                        hint1 = "Önce yan yana gelen işaretleri sadeleştir.",
                        hint2 = "−${QuestionBuilder.wrapNeg(b)} = +${abs(b)} ve +${QuestionBuilder.wrapNeg(c)} = −${abs(c)}.",
                        solutionSteps = listOf(
                            "İşaretleri aç: ${QuestionBuilder.formatNum(a)} + ${abs(b)} − ${abs(c)}.",
                            "Soldan sağa: ${QuestionBuilder.formatNum(a + abs(b))} − ${abs(c)} = ${QuestionBuilder.formatNum(ans)}.",
                        ),
                        simplerExplanation = "Parantezleri atıp sade hâlini yazalım: ${QuestionBuilder.formatNum(a)} + ${abs(b)} − ${abs(c)} = ${QuestionBuilder.formatNum(ans)}.",
                    )
                )
            }
        }

        return list
    }

    // Subtopic t4_s2: Çarpma, Bölme ve Karma İşlemler (42 questions)
    private fun buildMulDivMixedQuestions(): List<Question> {
        val list = mutableListOf<Question>()

        // 14 EASY: çarpma ve bölme işaret kuralları
        val easyPairs = listOf(
            -3 to -4, -5 to 6, 7 to -3, -8 to -2, -4 to 9, 6 to -5, -9 to -3,
            -24 to 6, -30 to -5, 36 to -4, -42 to 7, -48 to -8, 28 to -7, -54 to -9,
        )
        easyPairs.forEachIndexed { idx, (a, b) ->
            if (idx < 7) {
                val ans = a * b
                list.add(
                    QuestionBuilder.buildIntQuestion(
                        id = "t4_s2_e_${idx + 1}",
                        topicId = 4,
                        subtopicId = "t4_s2",
                        difficulty = Difficulty.EASY,
                        prompt = "${QuestionBuilder.wrapNeg(a)} × ${QuestionBuilder.wrapNeg(b)} işleminin sonucu kaçtır?",
                        correctValue = ans,
                        distractorCandidates = listOf(-ans, a + b, ans + 2, ans - 2),
                        hint1 = "Önce işaretine karar ver: aynı işaret (+), zıt işaret (−).",
                        hint2 = "Sonra sayıları çarp: ${abs(a)} × ${abs(b)} = ${abs(ans)}.",
                        solutionSteps = listOf(
                            if ((a < 0) == (b < 0)) "İki sayı aynı işaretli → sonuç POZİTİF (+)."
                            else "İki sayı zıt işaretli → sonuç NEGATİF (−).",
                            "Sayısal çarpım: ${abs(a)} × ${abs(b)} = ${abs(ans)}. Cevap: ${QuestionBuilder.formatNum(ans)}.",
                        ),
                        simplerExplanation = "İşaret dost-düşman gibidir: aynıysa +, farklıysa −. Sonuç ${QuestionBuilder.formatNum(ans)}.",
                    )
                )
            } else {
                val ans = a / b
                list.add(
                    QuestionBuilder.buildIntQuestion(
                        id = "t4_s2_e_${idx + 1}",
                        topicId = 4,
                        subtopicId = "t4_s2",
                        difficulty = Difficulty.EASY,
                        prompt = "${QuestionBuilder.wrapNeg(a)} ÷ ${QuestionBuilder.wrapNeg(b)} işleminin sonucu kaçtır?",
                        correctValue = ans,
                        distractorCandidates = listOf(-ans, ans + 1, ans - 1, ans + 2),
                        hint1 = "Bölmede de işaret kuralı çarpmayla aynıdır.",
                        hint2 = "${abs(a)} ÷ ${abs(b)} = ${abs(ans)} ve işaretleri karşılaştır.",
                        solutionSteps = listOf(
                            if ((a < 0) == (b < 0)) "Aynı işaretlerin bölümü pozitiftir (+)."
                            else "Zıt işaretlerin bölümü negatiftir (−).",
                            "${abs(a)} ÷ ${abs(b)} = ${abs(ans)} ⇒ ${QuestionBuilder.formatNum(ans)}.",
                        ),
                        simplerExplanation = "Bölümün büyüklüğü ${abs(ans)}. İşaretler aynıysa artı, farklıysa eksi: ${QuestionBuilder.formatNum(ans)}.",
                    )
                )
            }
        }

        // 14 MEDIUM: 3 çarpanlı işaretli çarpım ve işlem önceliğiyle negatif sayılar
        val medTriples = listOf(
            Triple(-2, -3, -4), Triple(-3, 2, -5), Triple(-4, -2, 3), Triple(5, -2, -3),
            Triple(-1, -6, -7), Triple(-2, -2, -8), Triple(-3, -3, 2),
        )
        medTriples.forEachIndexed { idx, (a, b, c) ->
            val ans = a * b * c
            val negCount = listOf(a, b, c).count { it < 0 }
            list.add(
                QuestionBuilder.buildIntQuestion(
                    id = "t4_s2_m_${idx + 1}",
                    topicId = 4,
                    subtopicId = "t4_s2",
                    difficulty = Difficulty.MEDIUM,
                    prompt = "${QuestionBuilder.wrapNeg(a)} × ${QuestionBuilder.wrapNeg(b)} × ${QuestionBuilder.wrapNeg(c)} işleminin sonucu kaçtır?",
                    correctValue = ans,
                    distractorCandidates = listOf(-ans, a + b + c, ans + 2, ans - 2),
                    hint1 = "Kaç tane eksi (−) işareti var? Tekse sonuç (−), çiftse (+).",
                    hint2 = "$negCount tane eksi var. Sayıların çarpımı: ${abs(a)} × ${abs(b)} × ${abs(c)} = ${abs(ans)}.",
                    solutionSteps = listOf(
                        "Eksi sayısı = $negCount (${if (negCount % 2 == 0) "çift ⇒ +" else "tek ⇒ −"}).",
                        "Değer: ${abs(a)} × ${abs(b)} × ${abs(c)} = ${abs(ans)}.",
                        "Sonuç: ${QuestionBuilder.formatNum(ans)}.",
                    ),
                    simplerExplanation = "İkili ikili çarp: önce ${QuestionBuilder.wrapNeg(a)} × ${QuestionBuilder.wrapNeg(b)} = ${QuestionBuilder.formatNum(a * b)}. Sonra ${QuestionBuilder.wrapNeg(c)} ile çarp = ${QuestionBuilder.formatNum(ans)}.",
                )
            )
        }
        for (idx in 0 until 7) {
            val a = -(3 + idx)
            val b = -(2 + (idx % 3))
            val c = 3 + (idx % 4)
            val ans = a - b * c
            list.add(
                QuestionBuilder.buildIntQuestion(
                    id = "t4_s2_m_${idx + 8}",
                    topicId = 4,
                    subtopicId = "t4_s2",
                    difficulty = Difficulty.MEDIUM,
                    prompt = "${QuestionBuilder.formatNum(a)} − ${QuestionBuilder.wrapNeg(b)} × $c işleminin sonucu kaçtır?",
                    correctValue = ans,
                    distractorCandidates = listOf((a - b) * c, a + b * c, -ans, ans + 2),
                    hint1 = "Önce çarpmayı yap: ${QuestionBuilder.wrapNeg(b)} × $c.",
                    hint2 = "İfade: ${QuestionBuilder.formatNum(a)} − (${QuestionBuilder.formatNum(b * c)}).",
                    solutionSteps = listOf(
                        "Önce çarpma: ${QuestionBuilder.wrapNeg(b)} × $c = ${QuestionBuilder.formatNum(b * c)}.",
                        "Çift eksi artı olur: ${QuestionBuilder.formatNum(a)} + ${abs(b * c)} = ${QuestionBuilder.formatNum(ans)}.",
                    ),
                    simplerExplanation = "Çarpmanın önündeki eksiyle birlikte düşün: −(${QuestionBuilder.formatNum(b)}) × $c = +${abs(b * c)}. Şimdi ${QuestionBuilder.formatNum(a)} + ${abs(b * c)} = ${QuestionBuilder.formatNum(ans)}!",
                )
            )
        }

        // 14 KPSS: (−a) ÷ (−b) + (−c) × d tipi karma KPSS soruları
        for (idx in 0 until 14) {
            val d1 = -(2 + (idx % 4))
            val q1 = if (idx % 2 == 0) -(3 + (idx % 5)) else (3 + (idx % 5))
            val a = d1 * q1
            val c = -(2 + (idx % 5))
            val d = if (idx % 3 == 0) -(2 + (idx % 3)) else (2 + (idx % 4))
            val part2 = c * d
            val ans = q1 + part2
            list.add(
                QuestionBuilder.buildIntQuestion(
                    id = "t4_s2_k_${idx + 1}",
                    topicId = 4,
                    subtopicId = "t4_s2",
                    difficulty = Difficulty.KPSS,
                    prompt = "${QuestionBuilder.wrapNeg(a)} ÷ ${QuestionBuilder.wrapNeg(d1)} + ${QuestionBuilder.wrapNeg(c)} × ${QuestionBuilder.wrapNeg(d)} işleminin sonucu kaçtır?",
                    correctValue = ans,
                    distractorCandidates = listOf(-ans, q1 - part2, -q1 + part2, ans + 2, ans - 2),
                    hint1 = "Artı işaretinden iki parçaya ayır: bölme kısmı ve çarpma kısmı.",
                    hint2 = "Bölme: ${QuestionBuilder.formatNum(q1)}, Çarpma: ${QuestionBuilder.formatNum(part2)}.",
                    solutionSteps = listOf(
                        "Bölme: ${QuestionBuilder.wrapNeg(a)} ÷ ${QuestionBuilder.wrapNeg(d1)} = ${QuestionBuilder.formatNum(q1)}.",
                        "Çarpma: ${QuestionBuilder.wrapNeg(c)} × ${QuestionBuilder.wrapNeg(d)} = ${QuestionBuilder.formatNum(part2)}.",
                        "Toplama: ${QuestionBuilder.formatNum(q1)} + ${QuestionBuilder.wrapNeg(part2)} = ${QuestionBuilder.formatNum(ans)}.",
                    ),
                    simplerExplanation = "Sol odayı (${QuestionBuilder.formatNum(q1)}) ve sağ odayı (${QuestionBuilder.formatNum(part2)}) ayrı ayrı hesaplayıp birleştir: ${QuestionBuilder.formatNum(ans)}!",
                )
            )
        }

        return list
    }

    private fun MutableList<Question>.addSteps(vararg s: String): List<String> = s.toList()
}
