package com.example.data.content

import com.example.model.Difficulty
import com.example.model.Question

object Topic2Questions {
    fun buildAll(): List<Question> =
        buildMultiplicationQuestions() + buildDivisionQuestions() + buildRemainderQuestions()

    // Subtopic t2_s1: Çarpım Tablosu ve Pratik Çarpma (42 questions)
    private fun buildMultiplicationQuestions(): List<Question> {
        val list = mutableListOf<Question>()

        val easyPairs = listOf(
            6 to 7, 7 to 8, 8 to 9, 6 to 8, 7 to 9, 4 to 9, 6 to 9,
            8 to 8, 9 to 9, 7 to 7, 5 to 9, 8 to 4, 6 to 6, 7 to 6,
        )
        easyPairs.forEachIndexed { idx, (a, b) ->
            val ans = a * b
            list.add(
                QuestionBuilder.buildIntQuestion(
                    id = "t2_s1_e_${idx + 1}",
                    topicId = 2,
                    subtopicId = "t2_s1",
                    difficulty = Difficulty.EASY,
                    prompt = "$a × $b işleminin sonucu kaçtır?",
                    correctValue = ans,
                    distractorCandidates = listOf(ans + a, ans - a, ans + b, ans - b, a + b),
                    hint1 = "$a × $b demek '$a tane $b' demektir.",
                    hint2 = "Bildiğin bir çarpımdan git: $a × ${b - 1} = ${a * (b - 1)}, üstüne $a ekle.",
                    solutionSteps = listOf(
                        "$a × $b = $a × ${b - 1} + $a.",
                        "${a * (b - 1)} + $a = $ans.",
                    ),
                    simplerExplanation = "Ezberden zor gelirse $a tane $b'yi iki parçaya böl: örneğin $b'yi yarıya veya 5'e tamamlayıp topla → $ans.",
                )
            )
        }

        val medPairs = listOf(
            14 to 5, 18 to 5, 24 to 5, 36 to 5, 42 to 5,
            13 to 9, 16 to 9, 22 to 9, 14 to 11, 17 to 11,
            23 to 11, 15 to 6, 18 to 4, 25 to 8,
        )
        medPairs.forEachIndexed { idx, (a, b) ->
            val ans = a * b
            val trick = when (b) {
                5 -> "10 ile çarp (${a * 10}), yarıya böl: $ans."
                9 -> "10 ile çarp (${a * 10}), $a çıkar: $ans."
                11 -> "10 ile çarp (${a * 10}), $a ekle: $ans."
                else -> "Sayıyı parçalayıp çarp: (${a / 10 * 10} × $b) + (${a % 10} × $b) = $ans."
            }
            list.add(
                QuestionBuilder.buildIntQuestion(
                    id = "t2_s1_m_${idx + 1}",
                    topicId = 2,
                    subtopicId = "t2_s1",
                    difficulty = Difficulty.MEDIUM,
                    prompt = "$a × $b işlemini pratik yoldan hesaplayalım:",
                    correctValue = ans,
                    distractorCandidates = listOf(ans + 10, ans - 10, ans + a, ans - a, ans + b),
                    hint1 = if (b == 5) "5 ile çarpmak = 10 ile çarpıp 2'ye bölmektir." else if (b == 9) "9 ile çarpmak = 10 ile çarpıp sayıyı çıkarmaktır." else if (b == 11) "11 ile çarpmak = 10 ile çarpıp sayıyı eklemektir." else "İlk sayıyı onluk ve birlik olarak ayır.",
                    hint2 = trick,
                    solutionSteps = listOf(
                        "Pratik yöntem: $trick",
                    ),
                    simplerExplanation = "Zihinden hız kazanmak için $a × $b işlemini $a × 10 üzerinden düşünmek seni hem rahatlatır hem hatayı azaltır: sonuç $ans.",
                )
            )
        }

        val kpssSpecs = listOf(
            Triple(12, 8, 15), Triple(14, 6, 25), Triple(15, 9, 18), Triple(16, 7, 20),
            Triple(18, 5, 34), Triple(24, 4, 19), Triple(13, 11, 27),
            Triple(21, 6, 14), Triple(19, 9, 11), Triple(25, 6, 32),
            Triple(17, 7, 21), Triple(14, 9, 16), Triple(22, 5, 45), Triple(16, 8, 22),
        )
        kpssSpecs.forEachIndexed { idx, (boxes, perBox, extra) ->
            val ans = boxes * perBox + extra
            list.add(
                QuestionBuilder.buildIntQuestion(
                    id = "t2_s1_k_${idx + 1}",
                    topicId = 2,
                    subtopicId = "t2_s1",
                    difficulty = Difficulty.KPSS,
                    prompt = "Bir depoda her birinde $perBox adet ürün bulunan $boxes koli ve ayrıca açıkta $extra ürün vardır. Depoda toplam kaç ürün vardır?",
                    correctValue = ans,
                    distractorCandidates = listOf(boxes * perBox, ans + perBox, ans - perBox, ans + 10, (boxes + extra) * perBox),
                    hint1 = "Önce kolilerdeki toplam ürün sayısını bul: $boxes × $perBox.",
                    hint2 = "Bulduğun sayıya açıktaki $extra ürünü ekle.",
                    solutionSteps = listOf(
                        "Kolilerdeki ürün: $boxes × $perBox = ${boxes * perBox}.",
                        "Açıkta bulunanlarla toplam: ${boxes * perBox} + $extra = $ans.",
                    ),
                    simplerExplanation = "Her kutu $perBox tane taşıyor; $boxes kutu ${boxes * perBox} yapar. Kenardaki $extra taneyi de sayınca $ans ürün olur.",
                )
            )
        }

        return list
    }

    // Subtopic t2_s2: Bölme İşlemi (42 questions)
    private fun buildDivisionQuestions(): List<Question> {
        val list = mutableListOf<Question>()

        val easyPairs = listOf(
            48 to 6, 56 to 7, 72 to 8, 63 to 9, 54 to 6, 45 to 5, 81 to 9,
            64 to 8, 42 to 7, 36 to 4, 49 to 7, 56 to 8, 72 to 9, 84 to 7,
        )
        easyPairs.forEachIndexed { idx, (dividend, divisor) ->
            val ans = dividend / divisor
            list.add(
                QuestionBuilder.buildIntQuestion(
                    id = "t2_s2_e_${idx + 1}",
                    topicId = 2,
                    subtopicId = "t2_s2",
                    difficulty = Difficulty.EASY,
                    prompt = "$dividend ÷ $divisor işleminin sonucu kaçtır?",
                    correctValue = ans,
                    distractorCandidates = listOf(ans + 1, ans - 1, ans + 2, ans - 2, divisor),
                    hint1 = "'$divisor ile kaçı çarparsam $dividend eder?' diye sor.",
                    hint2 = "$divisor × $ans = $dividend sağlamasını yap.",
                    solutionSteps = listOf(
                        "$dividend içinde $divisor kaç tane var?",
                        "$divisor × $ans = $dividend olduğu için cevap $ans.",
                    ),
                    simplerExplanation = "$dividend TL'yi $divisor kişiye eşit bölüştürürsek kişi başı $ans TL düşer!",
                )
            )
        }

        val medPairs = listOf(
            96 to 3, 128 to 4, 155 to 5, 168 to 6, 204 to 4,
            309 to 3, 408 to 4, 515 to 5, 246 to 6, 189 to 9,
            312 to 3, 424 to 4, 618 to 6, 714 to 7,
        )
        medPairs.forEachIndexed { idx, (dividend, divisor) ->
            val ans = dividend / divisor
            val hundreds = (dividend / 100) * 100
            val rest = dividend - hundreds
            list.add(
                QuestionBuilder.buildIntQuestion(
                    id = "t2_s2_m_${idx + 1}",
                    topicId = 2,
                    subtopicId = "t2_s2",
                    difficulty = Difficulty.MEDIUM,
                    prompt = "$dividend ÷ $divisor işleminin sonucu kaçtır?",
                    correctValue = ans,
                    distractorCandidates = listOf(ans + 10, ans - 10, ans + 1, ans - 1, if (ans >= 100) ans - 90 else ans + 9),
                    hint1 = "Sıfır atlamamak için sayıyı parçalayarak böl ve sonuçla geri çarp.",
                    hint2 = "Örneğin $dividend = ${dividend / divisor / 10 * 10 * divisor} + ${dividend - (dividend / divisor / 10 * 10 * divisor)}.",
                    solutionSteps = listOf(
                        if (hundreds >= divisor && hundreds % divisor == 0) {
                            "Parçalayalım: $hundreds ÷ $divisor = ${hundreds / divisor} ve $rest ÷ $divisor = ${rest / divisor}."
                        } else {
                            "Parçalayalım: $divisor × ${(ans / 10) * 10} = ${divisor * (ans / 10) * 10}, kalan ${dividend - divisor * (ans / 10) * 10}."
                        },
                        "Sonuç: $ans. Sağlama: $ans × $divisor = $dividend ✓",
                    ),
                    simplerExplanation = "Bölümdeki basamak sayısına dikkat et! $ans × $divisor = $dividend çıkıyor, sıfırları sakın atlama.",
                )
            )
        }

        val kpssSpecs = listOf(
            Triple(180, 6, 4), Triple(240, 8, 5), Triple(315, 5, 7), Triple(288, 6, 3),
            Triple(420, 7, 4), Triple(360, 9, 5), Triple(252, 4, 3),
            Triple(324, 6, 9), Triple(450, 9, 5), Triple(336, 8, 7),
            Triple(270, 5, 6), Triple(392, 7, 8), Triple(480, 8, 6), Triple(540, 9, 4),
        )
        kpssSpecs.forEachIndexed { idx, (total, group1, perBox2) ->
            val part = total / group1
            val ans = part * perBox2
            list.add(
                QuestionBuilder.buildIntQuestion(
                    id = "t2_s2_k_${idx + 1}",
                    topicId = 2,
                    subtopicId = "t2_s2",
                    difficulty = Difficulty.KPSS,
                    prompt = "$total kg un $group1 eşit çuvala dolduruluyor. Bu çuvallardan $perBox2 tanesinde toplam kaç kg un vardır?",
                    correctValue = ans,
                    distractorCandidates = listOf(part, ans + part, ans - part, total, ans + group1),
                    hint1 = "Önce 1 çuvalda kaç kg un olduğunu bölme ile bul.",
                    hint2 = "1 çuval = $total ÷ $group1 = $part kg. Şimdi $perBox2 ile çarp.",
                    solutionSteps = listOf(
                        "1 çuvaldaki un: $total ÷ $group1 = $part kg.",
                        "$perBox2 çuvaldaki un: $part × $perBox2 = $ans kg.",
                    ),
                    simplerExplanation = "Birim değeri bul, sonra istenen sayı kadar al: önce 1 çuval ($part kg), sonra $perBox2 çuval ($ans kg).",
                )
            )
        }

        return list
    }

    // Subtopic t2_s3: Kalanlı Bölme (42 questions)
    private fun buildRemainderQuestions(): List<Question> {
        val list = mutableListOf<Question>()

        // 14 EASY: A = B*C + K direkt bulma
        val easySpecs = listOf(
            Triple(5, 4, 2), Triple(6, 7, 3), Triple(7, 5, 4), Triple(8, 6, 5),
            Triple(9, 4, 7), Triple(4, 9, 3), Triple(6, 8, 5), Triple(7, 6, 2),
            Triple(8, 5, 6), Triple(9, 3, 8), Triple(5, 8, 4), Triple(6, 9, 1),
            Triple(7, 7, 5), Triple(8, 4, 7),
        )
        easySpecs.forEachIndexed { idx, (divisor, quotient, remainder) ->
            val ans = divisor * quotient + remainder
            list.add(
                QuestionBuilder.buildIntQuestion(
                    id = "t2_s3_e_${idx + 1}",
                    topicId = 2,
                    subtopicId = "t2_s3",
                    difficulty = Difficulty.EASY,
                    prompt = "Bir A sayısı $divisor ile bölündüğünde bölüm $quotient, kalan $remainder oluyor. A sayısı kaçtır?",
                    correctValue = ans,
                    distractorCandidates = listOf(divisor * quotient, divisor * quotient - remainder, ans + 1, ans - 1, quotient * remainder + divisor),
                    hint1 = "Kalanlı bölmenin altın kuralı: Bölünen = Bölen × Bölüm + Kalan.",
                    hint2 = "A = $divisor × $quotient + $remainder.",
                    solutionSteps = listOf(
                        "A = Bölen × Bölüm + Kalan",
                        "A = $divisor × $quotient + $remainder = ${divisor * quotient} + $remainder = $ans.",
                    ),
                    simplerExplanation = "$quotient tane $divisor'li paket dolmuş, bir de $remainder tane artmış. Toplamda $ans tane vardır!",
                )
            )
        }

        // 14 MEDIUM: kalanı bulma veya en büyük kalan / bölen ilişkisi
        val medSpecs = listOf(
            Pair(47, 6), Pair(59, 8), Pair(67, 9), Pair(75, 8), Pair(83, 7), Pair(94, 9), Pair(103, 10),
            Pair(6, 5), Pair(7, 8), Pair(8, 6), Pair(9, 7), Pair(11, 5), Pair(12, 4), Pair(15, 3),
        )
        medSpecs.forEachIndexed { idx, (x, y) ->
            if (idx < 7) {
                val q = x / y
                val r = x % y
                list.add(
                    QuestionBuilder.buildIntQuestion(
                        id = "t2_s3_m_${idx + 1}",
                        topicId = 2,
                        subtopicId = "t2_s3",
                        difficulty = Difficulty.MEDIUM,
                        prompt = "$x sayısını $y sayısına böldüğümüzde kalan kaç olur?",
                        correctValue = r,
                        distractorCandidates = listOf(q, r + 1, if (r > 0) r - 1 else y - 1, y - r, r + 2),
                        hint1 = "$x'i geçmeyen en büyük $y katını bul.",
                        hint2 = "$y × $q = ${y * q}. $x'ten bunu çıkar.",
                        solutionSteps = listOf(
                            "$x içinde $y tam $q defa vardır ($y × $q = ${y * q}).",
                            "Kalan = $x − ${y * q} = $r.",
                            "Kontrol: $r < $y ✓",
                        ),
                        simplerExplanation = "$y'şer sayıp $x'e en yakın yerde dur (${y * q}). Geriye kalan küçük fark $r olur.",
                    )
                )
            } else {
                val maxR = x - 1
                val ans = x * y + maxR
                list.add(
                    QuestionBuilder.buildIntQuestion(
                        id = "t2_s3_m_${idx + 1}",
                        topicId = 2,
                        subtopicId = "t2_s3",
                        difficulty = Difficulty.MEDIUM,
                        prompt = "Bir A sayısı $x'e bölündüğünde bölüm $y'dir. Buna göre A sayısının alabileceği EN BÜYÜK değer kaçtır?",
                        correctValue = ans,
                        distractorCandidates = listOf(x * y, x * y + x, ans - 1, x * y + 1, ans - 2),
                        hint1 = "A'nın en büyük olması için kalan en büyük olmalıdır.",
                        hint2 = "Kalan bölenden ($x) küçük olduğu için en fazla $maxR olabilir.",
                        solutionSteps = listOf(
                            "Kalan < $x olduğundan en büyük kalan = $x − 1 = $maxR.",
                            "A = $x × $y + $maxR = ${x * y} + $maxR = $ans.",
                        ),
                        simplerExplanation = "Bir kutu $x tane alıyor. Dolmayan son kutuya en çok $maxR tane sığar! $y dolu kutu + $maxR = $ans.",
                    )
                )
            }
        }

        // 14 KPSS: iki aşamalı kalanlı bölme & minimum bölen soruları
        val kpssSpecs = listOf(
            Triple(5, 4, 3), Triple(6, 5, 2), Triple(7, 4, 1), Triple(4, 6, 3),
            Triple(5, 7, 2), Triple(6, 3, 4), Triple(8, 3, 2),
        )
        kpssSpecs.forEachIndexed { idx, (d1, d2, r1) ->
            val r2 = 1 + (idx % 2)
            val q2 = 2 + (idx % 3)
            val b = d2 * q2 + r2
            val a = d1 * b + r1
            list.add(
                QuestionBuilder.buildIntQuestion(
                    id = "t2_s3_k_${idx + 1}",
                    topicId = 2,
                    subtopicId = "t2_s3",
                    difficulty = Difficulty.KPSS,
                    prompt = "A sayısını $d1'e bölünce bölüm B, kalan $r1'dir. B sayısını $d2'e bölünce bölüm $q2, kalan $r2'dir. A sayısı kaçtır?",
                    correctValue = a,
                    distractorCandidates = listOf(b, a - r1, a + d1, d1 * q2 + r1, a + 1),
                    hint1 = "Bu tarz sorularda her zaman sondaki bölmeden başlanır!",
                    hint2 = "Önce B = $d2 × $q2 + $r2 = $b bul. Sonra A = $d1 × B + $r1.",
                    solutionSteps = listOf(
                        "Sondan başla: B = $d2 × $q2 + $r2 = $b.",
                        "B değerini ilk bölmede yaz: A = $d1 × $b + $r1.",
                        "A = ${d1 * b} + $r1 = $a.",
                    ),
                    simplerExplanation = "İki katlı merdiven gibi: alt basamağı (B = $b) bulunca üst basamak (A = $a) kendiliğinden çıkar!",
                )
            )
        }
        val minDivisorSpecs = listOf(
            Pair(5, 4), Pair(6, 5), Pair(7, 3), Pair(8, 4), Pair(9, 6), Pair(4, 7), Pair(6, 8),
        )
        minDivisorSpecs.forEachIndexed { idx, (rem, quot) ->
            val minB = rem + 1
            val minA = minB * quot + rem
            list.add(
                QuestionBuilder.buildIntQuestion(
                    id = "t2_s3_k_${idx + 8}",
                    topicId = 2,
                    subtopicId = "t2_s3",
                    difficulty = Difficulty.KPSS,
                    prompt = "A sayısı B sayısına bölündüğünde bölüm $quot ve kalan $rem oluyor. A sayısının alabileceği EN KÜÇÜK değer kaçtır?",
                    correctValue = minA,
                    distractorCandidates = listOf(rem * quot + rem, minA + quot, minA - rem, minB * quot, minA + 1),
                    hint1 = "Kalan $rem ise bölen B en küçük kaç olabilir?",
                    hint2 = "Bölen her zaman kalandan büyük olmalı: B ≥ $minB. En küçük B = $minB.",
                    solutionSteps = listOf(
                        "Kalan < Bölen ⇒ $rem < B ⇒ B en az $minB olur.",
                        "A'nın en küçük değeri: A = $minB × $quot + $rem = ${minB * quot} + $rem = $minA.",
                    ),
                    simplerExplanation = "Artan $rem parça varsa kutu kapasitesi $rem'den büyük, yani en az $minB olmalıdır. $quot kutu + $rem = $minA!",
                )
            )
        }

        return list
    }
}
