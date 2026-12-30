package com.example.data.content

import com.example.model.Difficulty
import com.example.model.Question
import kotlin.math.abs

object Topic7Questions {
    private fun fmtDec(hundredths: Int): String {
        val sign = if (hundredths < 0) "−" else ""
        val a = abs(hundredths)
        val whole = a / 100
        val rem = a % 100
        return when {
            rem == 0 -> "$sign$whole"
            rem % 10 == 0 -> "$sign$whole,${rem / 10}"
            else -> "$sign$whole,${rem.toString().padStart(2, '0')}"
        }
    }

    private fun gcd(a: Int, b: Int): Int {
        var x = abs(a)
        var y = abs(b)
        while (y != 0) {
            val t = x % y
            x = y
            y = t
        }
        return if (x == 0) 1 else x
    }

    private fun fmtFrac(n: Int, d: Int): String {
        val g = gcd(n, d)
        return if (d / g == 1) "${n / g}" else "${n / g}/${d / g}"
    }

    fun buildAll(): List<Question> = buildSubtopic1() + buildSubtopic2()

    // t7_s1: Ondalık Dört İşlem ve Virgül Kaydırma (42 Qs)
    private fun buildSubtopic1(): List<Question> {
        val list = mutableListOf<Question>()

        // 14 EASY: Toplama / Çıkarma (integer scaled by 100)
        for (idx in 0 until 14) {
            val a = 120 + idx * 15
            val b = 35 + idx * 10
            val isAdd = idx % 2 == 0
            val ans = if (isAdd) a + b else a - b
            val op = if (isAdd) "+" else "−"
            val correct = fmtDec(ans)
            val wrongs = listOf(ans + 10, ans - 10, ans + 5, ans + 100, ans - 5)
                .map { fmtDec(it) }
                .filter { it != correct }
                .distinct()
                .take(4)
            list.add(
                QuestionBuilder.buildTextQuestion(
                    id = "t7_s1_e${idx + 1}",
                    topicId = 7,
                    subtopicId = "t7_s1",
                    difficulty = Difficulty.EASY,
                    prompt = "${fmtDec(a)} $op ${fmtDec(b)} işleminin sonucu kaçtır?",
                    correctText = correct,
                    wrongTexts = wrongs,
                    hint1 = "Virgülleri tam alt alta hizala.",
                    hint2 = "Eksik basamak varsa sonuna 0 ekleyebilirsin.",
                    solutionSteps = listOf(
                        "${fmtDec(a)} ve ${fmtDec(b)} virgülleri hizalanır.",
                        "İşlem sonucu = $correct.",
                    ),
                    simplerExplanation = "Virgülleri kuruş gibi düşün: 1,25 → 125 kuruş!",
                )
            )
        }

        // 14 MEDIUM: Virgül kaydırmalı bölme (exact integer answer)
        for (idx in 0 until 14) {
            val q = 2 + (idx % 8)
            val dTenths = 2 + (idx % 5)
            val nTenths = q * dTenths
            val nStr = fmtDec(nTenths * 10)
            val dStr = fmtDec(dTenths * 10)
            list.add(
                QuestionBuilder.buildIntQuestion(
                    id = "t7_s1_m${idx + 1}",
                    topicId = 7,
                    subtopicId = "t7_s1",
                    difficulty = Difficulty.MEDIUM,
                    prompt = "$nStr ÷ $dStr işleminin sonucu kaçtır?",
                    correctValue = q,
                    distractorCandidates = listOf(q + 1, q - 1, q * 10, q + 2, (q + 3)),
                    hint1 = "Pay ve paydayı 10 ile çarparak virgülden kurtar.",
                    hint2 = "$nTenths ÷ $dTenths işlemini yap.",
                    solutionSteps = listOf("Virgülü bir basamak sağa kaydır: $nTenths ÷ $dTenths.", "Sonuç = $q."),
                    simplerExplanation = "İkisini de 10 ile çarparsan virgül kaybolur ve $nTenths ÷ $dTenths = $q kalır!",
                )
            )
        }

        // 14 ADVANCED: İki bölmeli ondalık ifade
        for (idx in 0 until 14) {
            val q1 = 3 + (idx % 5)
            val d1 = 2 + (idx % 3)
            val n1 = q1 * d1 // scaled 100 vs 100
            val q2 = 2 + (idx % 4)
            val d2 = 3 + (idx % 3)
            val n2 = q2 * d2
            val isAdd = idx % 2 == 0
            val ans = if (isAdd) q1 + q2 else q1 - q2
            val op = if (isAdd) "+" else "−"
            val p1 = "${fmtDec(n1)} ÷ ${fmtDec(d1)}"
            val p2 = "${fmtDec(n2 * 10)} ÷ ${fmtDec(d2 * 10)}"
            list.add(
                QuestionBuilder.buildIntQuestion(
                    id = "t7_s1_k${idx + 1}",
                    topicId = 7,
                    subtopicId = "t7_s1",
                    difficulty = Difficulty.KPSS,
                    prompt = "($p1) $op ($p2) işleminin sonucu kaçtır?",
                    correctValue = ans,
                    distractorCandidates = listOf(ans + 1, ans - 1, ans + 2, ans - 2, q1 + q2 + 1),
                    hint1 = "Her parantezi ayrı ayrı virgül kaydırarak hesapla.",
                    hint2 = "İlk parantez = $q1, ikinci parantez = $q2.",
                    solutionSteps = listOf(
                        "$p1 = $n1 ÷ $d1 = $q1.",
                        "$p2 = $n2 ÷ $d2 = $q2.",
                        "$q1 $op $q2 = $ans.",
                    ),
                    simplerExplanation = "İki virgüllü kesri ayrı ayrı tam sayıya çevirip sonra $op yap!",
                )
            )
        }
        return list
    }

    // t7_s2: Kesir-Ondalık Dönüşümü ve Devirli Sayılar (42 Qs)
    private fun buildSubtopic2(): List<Question> {
        val list = mutableListOf<Question>()

        val decToFrac = listOf(
            20 to (1 to 5), 25 to (1 to 4), 40 to (2 to 5), 50 to (1 to 2), 60 to (3 to 5),
            75 to (3 to 4), 80 to (4 to 5), 10 to (1 to 10), 30 to (3 to 10), 70 to (7 to 10),
            90 to (9 to 10), 15 to (3 to 20), 35 to (7 to 20), 45 to (9 to 20),
        )
        decToFrac.forEachIndexed { idx, (hund, pair) ->
            val correct = fmtFrac(pair.first, pair.second)
            val wrongs = listOf(
                fmtFrac(pair.first + 1, pair.second + 1),
                fmtFrac(pair.first, pair.second + 2),
                fmtFrac(pair.first + 1, pair.second),
                fmtFrac((pair.first + 2).coerceAtMost(9), 10),
                fmtFrac(1, pair.second + 3),
            ).filter { it != correct }.distinct().take(4)
            list.add(
                QuestionBuilder.buildTextQuestion(
                    id = "t7_s2_e${idx + 1}",
                    topicId = 7,
                    subtopicId = "t7_s2",
                    difficulty = Difficulty.EASY,
                    prompt = "${fmtDec(hund)} ondalık sayısının en sade kesir hali hangisidir?",
                    correctText = correct,
                    wrongTexts = wrongs,
                    hint1 = "Sayıyı $hund/100 şeklinde yazıp sadeleştir.",
                    hint2 = "Pay ve paydayı EBOB($hund, 100) = ${gcd(hund, 100)} ile böl.",
                    solutionSteps = listOf("${fmtDec(hund)} = $hund/100.", "Sadeleştir → $correct."),
                    simplerExplanation = "Virgülden sonra iki basamak varsa paydaya 100 yaz ve sadeleştir!",
                )
            )
        }

        // 14 MEDIUM: Kesri ondalığa çevirme
        val fracToDec = listOf(
            (1 to 2) to 50, (1 to 4) to 25, (3 to 4) to 75, (1 to 5) to 20, (2 to 5) to 40,
            (3 to 5) to 60, (4 to 5) to 80, (1 to 10) to 10, (3 to 10) to 30, (7 to 10) to 70,
            (9 to 10) to 90, (3 to 20) to 15, (1 to 20) to 5, (7 to 20) to 35,
        )
        fracToDec.forEachIndexed { idx, (frac, hund) ->
            val correct = fmtDec(hund)
            val wrongs = listOf(hund + 5, (hund - 5).coerceAtLeast(1), hund + 10, hund + 25, hund - 10)
                .map { fmtDec(it) }
                .filter { it != correct }
                .distinct()
                .take(4)
            list.add(
                QuestionBuilder.buildTextQuestion(
                    id = "t7_s2_m${idx + 1}",
                    topicId = 7,
                    subtopicId = "t7_s2",
                    difficulty = Difficulty.MEDIUM,
                    prompt = "${frac.first}/${frac.second} kesrinin ondalık yazılışı hangisidir?",
                    correctText = correct,
                    wrongTexts = wrongs,
                    hint1 = "Paydayı 10 veya 100 yapmak için genişlet.",
                    hint2 = "100 ÷ ${frac.second} = ${100 / frac.second} ile çarp.",
                    solutionSteps = listOf(
                        "${frac.first}/${frac.second} = $hund/100.",
                        "Ondalık karşılığı = $correct.",
                    ),
                    simplerExplanation = "Alt tarafı 100 yaparsan üst taraf virgülden sonraki kısım olur!",
                )
            )
        }

        // 14 ADVANCED: Devirli ondalık toplamları 0,ā + 0,b̄ veya 0,ā kesir hali
        for (idx in 0 until 14) {
            if (idx < 7) {
                val a = idx + 1 // 1..7
                val correct = fmtFrac(a, 9)
                val candidates = listOf(
                    "$a/10",
                    fmtFrac((a + 1).coerceAtMost(8), 9),
                    fmtFrac(a + 2, 11),
                    fmtFrac(a, 11),
                    fmtFrac(a + 1, 10),
                    fmtFrac(2, 9),
                    fmtFrac(4, 9),
                    "1/2",
                )
                val wrongs = candidates.filter { it != correct }.distinct().take(4)
                list.add(
                    QuestionBuilder.buildTextQuestion(
                        id = "t7_s2_k${idx + 1}",
                        topicId = 7,
                        subtopicId = "t7_s2",
                        difficulty = Difficulty.KPSS,
                        prompt = "0,${a}̄ (devirli) sayısının en sade kesir hali hangisidir?",
                        correctText = correct,
                        wrongTexts = wrongs,
                        hint1 = "Devreden her rakam için paydaya 9 yazılır.",
                        hint2 = "$a/9 kesrini sadeleştirmeyi unutma.",
                        solutionSteps = listOf("0,${a}̄ = $a/9.", "En sade hali = $correct."),
                        simplerExplanation = "Devir çizgisi varsa 10 değil 9'a böl: $a/9!",
                    )
                )
            } else {
                val a = (idx - 6)
                val b = 9 - a
                val correct = "1"
                val wrongs = listOf("0,9", "9/10", "1,1", "8/9")
                list.add(
                    QuestionBuilder.buildTextQuestion(
                        id = "t7_s2_k${idx + 1}",
                        topicId = 7,
                        subtopicId = "t7_s2",
                        difficulty = Difficulty.KPSS,
                        prompt = "0,${a}̄ + 0,${b}̄ devirli sayılarının toplamı kaçtır?",
                        correctText = correct,
                        wrongTexts = wrongs,
                        hint1 = "Her iki sayıyı da paydası 9 olacak şekilde kesre çevir.",
                        hint2 = "$a/9 + $b/9 = ${a + b}/9.",
                        solutionSteps = listOf("0,${a}̄ = $a/9, 0,${b}̄ = $b/9.", "Toplam = 9/9 = 1."),
                        simplerExplanation = "0,9̄ her zaman tam 1'e eşittir!",
                    )
                )
            }
        }
        return list
    }
}
