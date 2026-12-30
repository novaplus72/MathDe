package com.example.data.content

import com.example.model.Difficulty
import com.example.model.Question
import kotlin.math.abs

object Topic8Questions {
    fun buildAll(): List<Question> = buildSubtopic1() + buildSubtopic2()

    // t8_s1: Basit Eşitsizlikler ve Aralıklar (42 Qs)
    private fun buildSubtopic1(): List<Question> {
        val list = mutableListOf<Question>()

        // 14 EASY: x + a < b -> en büyük tam sayı
        for (idx in 0 until 14) {
            val a = 2 + idx
            val limit = 7 + idx * 2
            val maxBound = limit - a
            val ans = maxBound - 1
            list.add(
                QuestionBuilder.buildIntQuestion(
                    id = "t8_s1_e${idx + 1}",
                    topicId = 8,
                    subtopicId = "t8_s1",
                    difficulty = Difficulty.EASY,
                    prompt = "x + $a < $limit eşitsizliğini sağlayan en büyük tam sayı kaçtır?",
                    correctValue = ans,
                    distractorCandidates = listOf(maxBound, ans - 1, maxBound + 1, limit, ans - 2),
                    hint1 = "$a sayısını karşı tarafa eksi olarak at.",
                    hint2 = "x < $maxBound. Dikkat: '<' dahil değildir!",
                    solutionSteps = listOf("x < $limit − $a = $maxBound.", "En büyük tam sayı = $maxBound − 1 = $ans."),
                    simplerExplanation = "x'in $maxBound'den küçük olması lazım; hemen bir küçüğü $ans!",
                )
            )
        }

        // 14 MEDIUM: ax + b ≤ c -> en büyük tam sayı
        for (idx in 0 until 14) {
            val coeff = 2 + (idx % 4)
            val bound = 4 + idx
            val sub = 1 + (idx % 5)
            val rhs = coeff * bound - sub
            val ans = bound
            list.add(
                QuestionBuilder.buildIntQuestion(
                    id = "t8_s1_m${idx + 1}",
                    topicId = 8,
                    subtopicId = "t8_s1",
                    difficulty = Difficulty.MEDIUM,
                    prompt = "${coeff}x − $sub ≤ $rhs eşitsizliğini sağlayan en büyük tam sayı kaçtır?",
                    correctValue = ans,
                    distractorCandidates = listOf(ans - 1, ans + 1, ans - 2, ans + 2, bound * 2),
                    hint1 = "Önce −$sub sayısını sağa +$sub olarak at.",
                    hint2 = "${coeff}x ≤ ${rhs + sub} ⇒ x ≤ $bound.",
                    solutionSteps = listOf("${coeff}x ≤ $rhs + $sub = ${rhs + sub}.", "x ≤ $bound.", "≤ dahil olduğu için cevap $ans."),
                    simplerExplanation = "Sırayla x'i yalnız bırak. Altında çizgi (≤) varsa sınır sayısı dahildir!",
                )
            )
        }

        // 14 ADVANCED: Aralıkta kaç tam sayı vardır? a < x ≤ b
        for (idx in 0 until 14) {
            val a = -4 + (idx % 5)
            val b = a + 4 + (idx % 5)
            val bothInclusive = idx % 2 == 1
            val count = if (bothInclusive) (b - a + 1) else (b - a)
            val rangeStr = if (bothInclusive) "${QuestionBuilder.formatNum(a)} ≤ x ≤ $b" else "${QuestionBuilder.formatNum(a)} < x ≤ $b"
            list.add(
                QuestionBuilder.buildIntQuestion(
                    id = "t8_s1_k${idx + 1}",
                    topicId = 8,
                    subtopicId = "t8_s1",
                    difficulty = Difficulty.KPSS,
                    prompt = "$rangeStr aralığında kaç farklı tam sayı vardır?",
                    correctValue = count,
                    distractorCandidates = listOf(count - 1, count + 1, count + 2, (count - 2).coerceAtLeast(1), b),
                    hint1 = "Sınırların dahil olup olmadığına (< mi ≤ mi) dikkat et.",
                    hint2 = "Sayıları tek tek say veya fark formülünü kullan.",
                    solutionSteps = listOf(
                        "Başlangıç: ${if (bothInclusive) a else a + 1}, Bitiş: $b.",
                        "Tam sayı adedi = $count.",
                    ),
                    simplerExplanation = "İkisinin de çizgisi varsa (≤, ≤) farka +1 ekle; tek çizgi varsa direkt farkı al!",
                )
            )
        }
        return list
    }

    // t8_s2: Mutlak Değer (42 Qs)
    private fun buildSubtopic2(): List<Question> {
        val list = mutableListOf<Question>()

        // 14 EASY: |−a| + |b| − |−c|
        for (idx in 0 until 14) {
            val a = 4 + idx
            val b = 2 + (idx % 6)
            val c = 1 + (idx % 5)
            val ans = abs(-a) + abs(b) - abs(-c)
            list.add(
                QuestionBuilder.buildIntQuestion(
                    id = "t8_s2_e${idx + 1}",
                    topicId = 8,
                    subtopicId = "t8_s2",
                    difficulty = Difficulty.EASY,
                    prompt = "|−$a| + |$b| − |−$c| işleminin sonucu kaçtır?",
                    correctValue = ans,
                    distractorCandidates = listOf(ans + 2 * c, -a + b - c, ans + 2, ans - 2, a + b + c),
                    hint1 = "Mutlak değerin dışına her sayı pozitif çıkar.",
                    hint2 = "$a + $b − $c işlemini yap.",
                    solutionSteps = listOf("|−$a| = $a, |$b| = $b, |−$c| = $c.", "$a + $b − $c = $ans."),
                    simplerExplanation = "Önce dikey çizgilerin içini pozitife çevir, aradaki işaretleri koru!",
                )
            )
        }

        // 14 MEDIUM: |x − a| = k denkleminin çözümündeki x değerlerinin toplamı (= 2a!)
        for (idx in 0 until 14) {
            val a = 2 + idx
            val k = 3 + (idx % 6)
            val x1 = a + k
            val x2 = a - k
            val ans = x1 + x2
            list.add(
                QuestionBuilder.buildIntQuestion(
                    id = "t8_s2_m${idx + 1}",
                    topicId = 8,
                    subtopicId = "t8_s2",
                    difficulty = Difficulty.MEDIUM,
                    prompt = "|x − $a| = $k denklemini sağlayan x değerlerinin toplamı kaçtır?",
                    correctValue = ans,
                    distractorCandidates = listOf(a, k, 2 * k, ans + 2, ans - 2),
                    hint1 = "İki durum vardır: x − $a = $k ve x − $a = −$k.",
                    hint2 = "Kökler: $x1 ve ${QuestionBuilder.formatNum(x2)}.",
                    solutionSteps = listOf(
                        "x − $a = $k ⇒ x = $x1.",
                        "x − $a = −$k ⇒ x = ${QuestionBuilder.formatNum(x2)}.",
                        "Toplam = $x1 + ${QuestionBuilder.wrapNeg(x2)} = $ans.",
                    ),
                    simplerExplanation = "Merkez $a'dır. $a'dan $k ileri ($x1) ve $k geri (${QuestionBuilder.formatNum(x2)}) — toplamları hep 2 × $a = $ans!",
                )
            )
        }

        // 14 ADVANCED: |x − a| < k eşitsizliğini sağlayan tam sayı adedi (= 2k - 1) veya toplamı
        for (idx in 0 until 14) {
            val a = 1 + idx
            val k = 2 + (idx % 5)
            val askSum = idx % 2 == 1
            val minX = a - k + 1
            val maxX = a + k - 1
            val values = (minX..maxX).toList()
            val ans = if (askSum) values.sum() else values.size
            val prompt = if (askSum) {
                "|x − $a| < $k eşitsizliğini sağlayan tam sayıların toplamı kaçtır?"
            } else {
                "|x − $a| < $k eşitsizliğini sağlayan kaç farklı tam sayı vardır?"
            }
            list.add(
                QuestionBuilder.buildIntQuestion(
                    id = "t8_s2_k${idx + 1}",
                    topicId = 8,
                    subtopicId = "t8_s2",
                    difficulty = Difficulty.KPSS,
                    prompt = prompt,
                    correctValue = ans,
                    distractorCandidates = listOf(ans + 1, (ans - 1).coerceAtLeast(1), ans + 2, ans + a, 2 * k),
                    hint1 = "−$k < x − $a < $k şeklinde aç.",
                    hint2 = "Her tarafa +$a ekle: ${QuestionBuilder.formatNum(a - k)} < x < ${a + k}.",
                    solutionSteps = listOf(
                        "−$k < x − $a < $k ⇒ ${QuestionBuilder.formatNum(a - k)} < x < ${a + k}.",
                        "Tam sayılar: ${values.joinToString(", ") { QuestionBuilder.formatNum(it) }}.",
                        "Cevap = $ans.",
                    ),
                    simplerExplanation = "Sınırların içindeki sayıları listele, sonra ${if (askSum) "topla" else "say"}!",
                )
            )
        }
        return list
    }
}
