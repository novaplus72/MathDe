package com.example.data.content

import com.example.model.Difficulty
import com.example.model.Question
import kotlin.math.abs

object Topic6Questions {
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

    private fun fmtFrac(num: Int, den: Int): String {
        val g = gcd(num, den)
        val n = num / g
        val d = den / g
        return if (d == 1) "$n" else if (n < 0) "−${abs(n)}/$d" else "$n/$d"
    }

    private fun buildFracQuestion(
        id: String,
        subtopicId: String,
        diff: Difficulty,
        prompt: String,
        correctNum: Int,
        correctDen: Int,
        wrongPairs: List<Pair<Int, Int>>,
        hint1: String,
        hint2: String,
        steps: List<String>,
        simple: String,
    ): Question {
        val correctText = fmtFrac(correctNum, correctDen)
        val wrongs = mutableListOf<String>()
        for ((wn, wd) in wrongPairs) {
            if (wd != 0) {
                val t = fmtFrac(wn, wd)
                if (t != correctText && t !in wrongs) wrongs.add(t)
            }
        }
        val g = gcd(correctNum, correctDen)
        val sn = correctNum / g
        val sd = correctDen / g
        var delta = 1
        while (wrongs.size < 4) {
            val cand = fmtFrac(sn + delta, sd.coerceAtLeast(2))
            if (cand != correctText && cand !in wrongs) wrongs.add(cand)
            val cand2 = fmtFrac((sn).coerceAtLeast(1), sd + delta)
            if (wrongs.size < 4 && cand2 != correctText && cand2 !in wrongs) wrongs.add(cand2)
            delta++
        }
        return QuestionBuilder.buildTextQuestion(
            id = id,
            topicId = 6,
            subtopicId = subtopicId,
            difficulty = diff,
            prompt = prompt,
            correctText = correctText,
            wrongTexts = wrongs.take(4),
            hint1 = hint1,
            hint2 = hint2,
            solutionSteps = steps,
            simplerExplanation = simple,
        )
    }

    fun buildAll(): List<Question> = buildSubtopic1() + buildSubtopic2() + buildSubtopic3()

    // t6_s1: Kesir Türleri, Sadeleştirme ve Sıralama (42 Qs)
    private fun buildSubtopic1(): List<Question> {
        val list = mutableListOf<Question>()

        // 14 EASY: Sadeleştirme
        val easyPairs = listOf(
            2 to 4, 3 to 6, 4 to 8, 6 to 9, 8 to 12, 10 to 15, 12 to 18,
            14 to 21, 15 to 20, 16 to 24, 18 to 24, 20 to 25, 9 to 15, 12 to 16,
        )
        easyPairs.forEachIndexed { idx, (n, d) ->
            val g = gcd(n, d)
            list.add(
                buildFracQuestion(
                    id = "t6_s1_e${idx + 1}",
                    subtopicId = "t6_s1",
                    diff = Difficulty.EASY,
                    prompt = "$n/$d kesrinin en sade hali aşağıdakilerden hangisidir?",
                    correctNum = n,
                    correctDen = d,
                    wrongPairs = listOf((n / g + 1) to (d / g), (n / g) to (d / g + 1), (n / g + 1) to (d / g + 2), 1 to (d / g + 1)),
                    hint1 = "Hem payı hem paydayı bölen en büyük sayıyı bul.",
                    hint2 = "İkisi de $g sayısına tam bölünür.",
                    steps = listOf("EBOB($n, $d) = $g.", "$n ÷ $g = ${n / g} ve $d ÷ $g = ${d / g}.", "En sade hal: ${fmtFrac(n, d)}."),
                    simple = "Üstü ve altı aynı sayıya ($g) bölünce değer değişmez, sadece sadeleşir!",
                )
            )
        }

        // 14 MEDIUM: Tam sayılı kesri bileşik kesre çevirme
        for (idx in 0 until 14) {
            val whole = 1 + (idx % 4)
            val den = 3 + (idx % 5)
            val rem = 1 + (idx % (den - 1))
            val imp = whole * den + rem
            list.add(
                buildFracQuestion(
                    id = "t6_s1_m${idx + 1}",
                    subtopicId = "t6_s1",
                    diff = Difficulty.MEDIUM,
                    prompt = "$whole tam $rem/$den sayısı bileşik kesir olarak hangisine eşittir?",
                    correctNum = imp,
                    correctDen = den,
                    wrongPairs = listOf((imp + 1) to den, (imp - 1) to den, (whole + rem) to den, (whole * rem + den) to den),
                    hint1 = "Tam kısmı payda ile çarp, üstüne payı ekle.",
                    hint2 = "($whole × $den) + $rem = $imp.",
                    steps = listOf("Pay = ($whole × $den) + $rem = $imp.", "Payda değişmez: $den.", "Sonuç: ${fmtFrac(imp, den)}."),
                    simple = "Her tamda $den parça var; $whole tamda ${whole * den} parça + $rem parça = $imp/$den!",
                )
            )
        }

        // 14 ADVANCED: İki kesirden büyük olanı seçme
        val compares = listOf(
            Triple(1 to 2, 2 to 5, "1/2"), Triple(2 to 3, 3 to 5, "2/3"), Triple(3 to 4, 5 to 7, "3/4"),
            Triple(4 to 5, 3 to 4, "4/5"), Triple(5 to 6, 4 to 5, "5/6"), Triple(3 to 7, 2 to 5, "3/7"),
            Triple(5 to 8, 3 to 5, "5/8"), Triple(7 to 9, 3 to 4, "7/9"), Triple(4 to 7, 1 to 2, "4/7"),
            Triple(5 to 9, 1 to 2, "5/9"), Triple(7 to 10, 2 to 3, "7/10"), Triple(5 to 7, 2 to 3, "5/7"),
            Triple(6 to 11, 1 to 2, "6/11"), Triple(8 to 9, 7 to 8, "8/9"),
        )
        compares.forEachIndexed { idx, (a, b, _) ->
            val big = if (a.first * b.second > b.first * a.second) a else b
            val small = if (big == a) b else a
            list.add(
                buildFracQuestion(
                    id = "t6_s1_k${idx + 1}",
                    subtopicId = "t6_s1",
                    diff = Difficulty.KPSS,
                    prompt = "${a.first}/${a.second} ve ${b.first}/${b.second} kesirlerinden BÜYÜK olan hangisidir?",
                    correctNum = big.first,
                    correctDen = big.second,
                    wrongPairs = listOf(small, (big.first + 1) to (big.second + 3), (small.first) to (small.second + 1), (big.first) to (big.second + 2)),
                    hint1 = "Çapraz çarpım yaparak hızlıca kıyaslayabilirsin.",
                    hint2 = "${a.first} × ${b.second} = ${a.first * b.second} ve ${b.first} × ${a.second} = ${b.first * a.second}.",
                    steps = listOf(
                        "Paydalar eşitlenir veya çapraz çarpılır: ${a.first * b.second} ile ${b.first * a.second}.",
                        "${maxOf(a.first * b.second, b.first * a.second)} daha büyüktür.",
                        "Büyük kesir: ${fmtFrac(big.first, big.second)}.",
                    ),
                    simple = "Çapraz çarp: hangi pay tarafı büyük çıkarsa o kesir daha büyüktür!",
                )
            )
        }
        return list
    }

    // t6_s2: Kesirlerle Dört İşlem (42 Qs)
    private fun buildSubtopic2(): List<Question> {
        val list = mutableListOf<Question>()

        // 14 EASY: Aynı paydalı toplama / çıkarma
        for (idx in 0 until 14) {
            val d = 5 + (idx % 6)
            val a = 2 + (idx % 4)
            val b = 1 + (idx % 3)
            val isAdd = idx % 2 == 0
            val resN = if (isAdd) a + b else a + d - b
            val firstN = if (isAdd) a else a + d
            val op = if (isAdd) "+" else "−"
            list.add(
                buildFracQuestion(
                    id = "t6_s2_e${idx + 1}",
                    subtopicId = "t6_s2",
                    diff = Difficulty.EASY,
                    prompt = "$firstN/$d $op $b/$d işleminin en sade sonucu nedir?",
                    correctNum = resN,
                    correctDen = d,
                    wrongPairs = listOf((resN + 1) to d, (resN - 1).coerceAtLeast(1) to d, (firstN + b) to (d * 2), resN to (d + 1)),
                    hint1 = "Paydalar eşit olduğundan sadece payları işlem yap.",
                    hint2 = "$firstN $op $b = $resN. Payda $d olarak kalır.",
                    steps = listOf("Payları hesapla: $firstN $op $b = $resN.", "Sonuç: $resN/$d → en sade hali ${fmtFrac(resN, d)}."),
                    simple = "Aynı boyuttaki dilimleri topluyor/çıkarıyoruz; alt sayı ($d) değişmez!",
                )
            )
        }

        // 14 MEDIUM: Farklı paydalı toplama
        val medPairs = listOf(
            Pair(1 to 2, 1 to 3), Pair(1 to 2, 1 to 4), Pair(1 to 3, 1 to 6), Pair(1 to 4, 1 to 8),
            Pair(2 to 3, 1 to 6), Pair(1 to 2, 1 to 5), Pair(2 to 5, 1 to 10), Pair(3 to 4, 1 to 8),
            Pair(1 to 3, 1 to 4), Pair(1 to 2, 2 to 5), Pair(3 to 5, 1 to 10), Pair(1 to 4, 1 to 6),
            Pair(2 to 3, 1 to 4), Pair(1 to 5, 1 to 2),
        )
        medPairs.forEachIndexed { idx, (p1, p2) ->
            val num = p1.first * p2.second + p2.first * p1.second
            val den = p1.second * p2.second
            list.add(
                buildFracQuestion(
                    id = "t6_s2_m${idx + 1}",
                    subtopicId = "t6_s2",
                    diff = Difficulty.MEDIUM,
                    prompt = "${p1.first}/${p1.second} + ${p2.first}/${p2.second} işleminin en sade sonucu nedir?",
                    correctNum = num,
                    correctDen = den,
                    wrongPairs = listOf((p1.first + p2.first) to (p1.second + p2.second), (num + 1) to den, (num - 1).coerceAtLeast(1) to den, num to (den * 2)),
                    hint1 = "Paydaları eşitle (örneğin ${p1.second} × ${p2.second} = $den).",
                    hint2 = "(${p1.first * p2.second} + ${p2.first * p1.second}) / $den.",
                    steps = listOf("Paydaları eşitle: ${p1.first * p2.second}/$den + ${p2.first * p1.second}/$den.", "Topla ve sadeleştir: ${fmtFrac(num, den)}."),
                    simple = "Çapraz çarpıp topla, altına da paydaların çarpımını yaz. Sonra sadeleştir!",
                )
            )
        }

        // 14 ADVANCED: Çarpma ve Bölme
        for (idx in 0 until 14) {
            val a = 1 + (idx % 4)
            val b = 2 + (idx % 5)
            val c = 1 + ((idx + 1) % 3)
            val d = 3 + (idx % 4)
            val isDiv = idx % 2 == 1
            val resN = if (isDiv) a * d else a * c
            val resD = if (isDiv) b * c else b * d
            val op = if (isDiv) "÷" else "×"
            list.add(
                buildFracQuestion(
                    id = "t6_s2_k${idx + 1}",
                    subtopicId = "t6_s2",
                    diff = Difficulty.KPSS,
                    prompt = "$a/$b $op $c/$d işleminin en sade sonucu nedir?",
                    correctNum = resN,
                    correctDen = resD,
                    wrongPairs = listOf(resD to resN, (a * c) to (b * d), (a * d) to (b * c), (resN + 1) to resD),
                    hint1 = if (isDiv) "İkinci kesri ters çevirip çarp!" else "Pay payla, payda paydayla çarpılır.",
                    hint2 = if (isDiv) "$a/$b × $d/$c." else "($a × $c) / ($b × $d).",
                    steps = listOf(
                        if (isDiv) "$a/$b × $d/$c = $resN/$resD." else "$resN/$resD.",
                        "En sade hali: ${fmtFrac(resN, resD)}.",
                    ),
                    simple = if (isDiv) "Bölmede ilkini tut, ikinciye takla attır ve çarp!" else "Çarpmada payda eşitlemek yok: düz çarp ve sadeleştir!",
                )
            )
        }
        return list
    }

    // t6_s3: Merdivenli Kesirler ve Problemler (42 Qs)
    private fun buildSubtopic3(): List<Question> {
        val list = mutableListOf<Question>()

        // 14 EASY: Sayının kesri (whole number answer)
        for (idx in 0 until 14) {
            val den = 2 + (idx % 6)
            val num = 1 + (idx % (den - 1)).coerceAtLeast(1)
            val mult = 4 + idx
            val total = den * mult
            val ans = num * mult
            list.add(
                QuestionBuilder.buildIntQuestion(
                    id = "t6_s3_e${idx + 1}",
                    topicId = 6,
                    subtopicId = "t6_s3",
                    difficulty = Difficulty.EASY,
                    prompt = "$total sayısının $num/$den'i kaçtır?",
                    correctValue = ans,
                    distractorCandidates = listOf(ans + mult, (ans - mult).coerceAtLeast(1), total / den, ans + 5, total - ans),
                    hint1 = "Önce paydayla böl ($total ÷ $den), sonra payla çarp.",
                    hint2 = "$total ÷ $den = $mult. Şimdi $mult × $num yap.",
                    solutionSteps = listOf("$total ÷ $den = $mult.", "$mult × $num = $ans."),
                    simplerExplanation = "Bir bütünü $den eşit parçaya böl ($mult), $num tanesini al → $ans!",
                )
            )
        }

        // 14 MEDIUM: Kesri verilen sayının tamamı
        for (idx in 0 until 14) {
            val den = 3 + (idx % 5)
            val num = 1 + (idx % 2)
            val unit = 5 + idx * 2
            val part = num * unit
            val whole = den * unit
            list.add(
                QuestionBuilder.buildIntQuestion(
                    id = "t6_s3_m${idx + 1}",
                    topicId = 6,
                    subtopicId = "t6_s3",
                    difficulty = Difficulty.MEDIUM,
                    prompt = "$num/$den'i $part olan sayının tamamı kaçtır?",
                    correctValue = whole,
                    distractorCandidates = listOf(whole + unit, whole - unit, part * den, whole + 10, whole - 5),
                    hint1 = "Ters işlem yap: önce paya böl ($part ÷ $num), sonra paydayla çarp.",
                    hint2 = "1 parça = $unit. Tamamı $den parça olduğu için $unit × $den.",
                    solutionSteps = listOf("1/$den parça = $part ÷ $num = $unit.", "Tamamı = $unit × $den = $whole."),
                    simplerExplanation = "Sayıyı vermediyse tersini yap: üsttekine böl, alttakiyle çarp!",
                )
            )
        }

        // 14 ADVANCED: Merdivenli kesirler 1 + 1/(1 + 1/k)
        for (idx in 0 until 14) {
            val k = 1 + (idx % 7)
            val a = 1 + (idx % 3)
            // a + 1 / (1 + 1/k) = a + k/(k+1) = (a*(k+1) + k) / (k+1)
            val resN = a * (k + 1) + k
            val resD = k + 1
            list.add(
                buildFracQuestion(
                    id = "t6_s3_k${idx + 1}",
                    subtopicId = "t6_s3",
                    diff = Difficulty.KPSS,
                    prompt = "$a + 1 / (1 + 1/$k) işleminin en sade sonucu nedir?",
                    correctNum = resN,
                    correctDen = resD,
                    wrongPairs = listOf((resN + 1) to resD, (resN - 1) to resD, (a + k) to resD, resN to k),
                    hint1 = "En alt basamaktan başla: 1 + 1/$k = ${k + 1}/$k.",
                    hint2 = "1 ÷ (${k + 1}/$k) = $k/${k + 1}. Şimdi $a ile topla.",
                    steps = listOf(
                        "Alt kısım: 1 + 1/$k = ${k + 1}/$k.",
                        "Ters çevir: 1 / (${k + 1}/$k) = $k/${k + 1}.",
                        "$a + $k/${k + 1} = ${fmtFrac(resN, resD)}.",
                    ),
                    simple = "Alttan yukarı merdiven çıkar gibi çöz: önce 1 + 1/$k, sonra ters çevirip $a ekle!",
                )
            )
        }
        return list
    }
}
