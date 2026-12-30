package com.example.data.content

import com.example.model.Difficulty
import com.example.model.Question

object Topic3Questions {
    fun buildAll(): List<Question> = buildBasicPriorityQuestions() + buildNestedParenthesesQuestions()

    // Subtopic t3_s1: Temel İşlem Önceliği (42 questions)
    private fun buildBasicPriorityQuestions(): List<Question> {
        val list = mutableListOf<Question>()

        // 14 EASY: a + b * c, a - b * c, a + b / c
        val easySpecs = listOf(
            Triple(4, 3, 5), Triple(7, 2, 6), Triple(10, 4, 2), Triple(5, 6, 3),
            Triple(8, 3, 4), Triple(12, 2, 5), Triple(9, 4, 3),
            Triple(20, 3, 4), Triple(18, 2, 5), Triple(25, 4, 3),
            Triple(16, 12, 4), Triple(9, 15, 3), Triple(14, 18, 6), Triple(24, 16, 4),
        )
        easySpecs.forEachIndexed { idx, (a, b, c) ->
            when {
                idx < 7 -> {
                    val ans = a + b * c
                    list.add(
                        QuestionBuilder.buildIntQuestion(
                            id = "t3_s1_e_${idx + 1}",
                            topicId = 3,
                            subtopicId = "t3_s1",
                            difficulty = Difficulty.EASY,
                            prompt = "$a + $b × $c işleminin sonucu kaçtır?",
                            correctValue = ans,
                            distractorCandidates = listOf((a + b) * c, a + b + c, ans + c, ans - b),
                            hint1 = "Önce çarpma mı yapılır, toplama mı?",
                            hint2 = "Önce $b × $c = ${b * c} hesapla, sonra $a ile topla.",
                            solutionSteps = listOf(
                                "Çarpma toplamadan önce gelir: $b × $c = ${b * c}.",
                                "Toplama: $a + ${b * c} = $ans.",
                            ),
                            simplerExplanation = "Market fişi gibi: $a TL'lik bir ürün ve $b tane $c TL'lik ürün aldın. Önce $b×$c = ${b * c}, sonra +$a = $ans TL!",
                        )
                    )
                }
                idx < 10 -> {
                    val ans = a - b * c
                    list.add(
                        QuestionBuilder.buildIntQuestion(
                            id = "t3_s1_e_${idx + 1}",
                            topicId = 3,
                            subtopicId = "t3_s1",
                            difficulty = Difficulty.EASY,
                            prompt = "$a − $b × $c işleminin sonucu kaçtır?",
                            correctValue = ans,
                            distractorCandidates = listOf((a - b) * c, a - b - c, ans + 2, ans - 2),
                            hint1 = "Çarpmayı yuvarlak içine al ve ilk önce onu yap.",
                            hint2 = "$b × $c = ${b * c}. Şimdi $a − ${b * c}.",
                            solutionSteps = listOf(
                                "Önce çarpma: $b × $c = ${b * c}.",
                                "Sonra çıkarma: $a − ${b * c} = $ans.",
                            ),
                            simplerExplanation = "$a TL paran vardı, tanesi $c TL'den $b ürün aldın (${b * c} TL). Geriye $ans TL kaldı!",
                        )
                    )
                }
                else -> {
                    val ans = a + b / c
                    list.add(
                        QuestionBuilder.buildIntQuestion(
                            id = "t3_s1_e_${idx + 1}",
                            topicId = 3,
                            subtopicId = "t3_s1",
                            difficulty = Difficulty.EASY,
                            prompt = "$a + $b ÷ $c işleminin sonucu kaçtır?",
                            correctValue = ans,
                            distractorCandidates = listOf((a + b) / c, ans + c, ans - 1, a + b - c),
                            hint1 = "Bölme işlemi toplamadan önce yapılır.",
                            hint2 = "Önce $b ÷ $c = ${b / c} bul, sonra $a ekle.",
                            solutionSteps = listOf(
                                "Önce bölme: $b ÷ $c = ${b / c}.",
                                "Sonra toplama: $a + ${b / c} = $ans.",
                            ),
                            simplerExplanation = "İşlemde ÷ görünce etrafına parantez koy: $a + ($b ÷ $c) = $a + ${b / c} = $ans.",
                        )
                    )
                }
            }
        }

        // 14 MEDIUM: soldan sağa kuralı (a ÷ b × c ve a − b + c)
        val medDivMul = listOf(
            Triple(12, 3, 2), Triple(18, 6, 4), Triple(24, 4, 3), Triple(36, 9, 5),
            Triple(20, 5, 6), Triple(30, 6, 3), Triple(48, 8, 2),
        )
        medDivMul.forEachIndexed { idx, (a, b, c) ->
            val ans = (a / b) * c
            val wrongRightFirst = if (a % (b * c) == 0) a / (b * c) else ans + 4
            list.add(
                QuestionBuilder.buildIntQuestion(
                    id = "t3_s1_m_${idx + 1}",
                    topicId = 3,
                    subtopicId = "t3_s1",
                    difficulty = Difficulty.MEDIUM,
                    prompt = "$a ÷ $b × $c işleminin sonucu kaçtır?",
                    correctValue = ans,
                    distractorCandidates = listOf(wrongRightFirst, (a / b) + c, a - b * c, ans + b),
                    hint1 = "Bölme ve çarpma aynı önceliğe sahiptir!",
                    hint2 = "Eşit güçteki işlemlerde SOLDAN SAĞA gidilir: ($a ÷ $b) × $c.",
                    solutionSteps = listOf(
                        "Soldan sağa ilerle: $a ÷ $b = ${a / b}.",
                        "Sonra çarp: ${a / b} × $c = $ans.",
                    ),
                    simplerExplanation = "Çarpma bölmeden üstün DEĞİLDİR! İkisi kardeş gibidir; solda kim varsa önce o yapılır: ${a / b} × $c = $ans.",
                )
            )
        }
        val medSubAdd = listOf(
            Triple(15, 6, 4), Triple(20, 8, 5), Triple(18, 9, 7), Triple(25, 11, 6),
            Triple(30, 12, 8), Triple(22, 7, 9), Triple(40, 15, 11),
        )
        medSubAdd.forEachIndexed { idx, (a, b, c) ->
            val ans = (a - b) + c
            val wrong = a - (b + c)
            list.add(
                QuestionBuilder.buildIntQuestion(
                    id = "t3_s1_m_${idx + 8}",
                    topicId = 3,
                    subtopicId = "t3_s1",
                    difficulty = Difficulty.MEDIUM,
                    prompt = "$a − $b + $c işleminin sonucu kaçtır?",
                    correctValue = ans,
                    distractorCandidates = listOf(wrong, a + b - c, ans + 2, ans - 2),
                    hint1 = "Toplama ve çıkarma eşit güçtedir. Soldan sağa çöz!",
                    hint2 = "Önce $a − $b = ${a - b}, sonra +$c.",
                    solutionSteps = listOf(
                        "Soldan sağa: $a − $b = ${a - b}.",
                        "Devam: ${a - b} + $c = $ans.",
                    ),
                    simplerExplanation = "Önce $a'dan $b düş, sonra $c ekle. Sonucu parantezle $a − ($b + $c) sanma! Doğrusu $ans.",
                )
            )
        }

        // 14 KPSS: çok adımlı karma işlem önceliği
        val kpssSpecs = (0 until 14).map { i ->
            val a = 24 + i * 2
            val b = 2 + (i % 4)
            val c = 3 + (i % 3)
            val d = 4 + (i % 5)
            val e = 2 + (i % 2)
            listOf(a, b, c, d, e)
        }
        kpssSpecs.forEachIndexed { idx, v ->
            val divA = (v[0] / v[1]) * v[1] // exact division
            val b = v[1]
            val c = v[2]
            val d = v[3]
            val e = v[4]
            val ans = (divA / b) + (c * d) - e
            list.add(
                QuestionBuilder.buildIntQuestion(
                    id = "t3_s1_k_${idx + 1}",
                    topicId = 3,
                    subtopicId = "t3_s1",
                    difficulty = Difficulty.KPSS,
                    prompt = "$divA ÷ $b + $c × $d − $e işleminin sonucu kaçtır?",
                    correctValue = ans,
                    distractorCandidates = listOf(
                        ans + e * 2,
                        (divA / b + c) * d - e,
                        ans - c,
                        ans + c,
                    ),
                    hint1 = "İfadeyi + ve − işaretlerinden parçala: ($divA ÷ $b) + ($c × $d) − $e.",
                    hint2 = "$divA ÷ $b = ${divA / b} ve $c × $d = ${c * d}.",
                    solutionSteps = listOf(
                        "Bölme: $divA ÷ $b = ${divA / b}.",
                        "Çarpma: $c × $d = ${c * d}.",
                        "Soldan sağa topla-çıkar: ${divA / b} + ${c * d} − $e = $ans.",
                    ),
                    simplerExplanation = "Artı ve eksileri duvar gibi gör! Duvarların arasındaki odaları (${divA / b} ve ${c * d}) önce hesapla, sonra birleştir: $ans.",
                )
            )
        }

        return list
    }

    // Subtopic t3_s2: Parantezli ve İç İçe İşlemler (42 questions)
    private fun buildNestedParenthesesQuestions(): List<Question> {
        val list = mutableListOf<Question>()

        // 14 EASY: (a + b) * c ve (a - b) * c
        for (idx in 0 until 14) {
            val a = 4 + idx
            val b = 2 + (idx % 5)
            val c = 3 + (idx % 4)
            if (idx % 2 == 0) {
                val ans = (a + b) * c
                list.add(
                    QuestionBuilder.buildIntQuestion(
                        id = "t3_s2_e_${idx + 1}",
                        topicId = 3,
                        subtopicId = "t3_s2",
                        difficulty = Difficulty.EASY,
                        prompt = "($a + $b) × $c işleminin sonucu kaçtır?",
                        correctValue = ans,
                        distractorCandidates = listOf(a + b * c, (a * c) + b, ans + c, ans - c),
                        hint1 = "Parantez her zaman bir numaralı önceliğe sahiptir.",
                        hint2 = "Önce $a + $b = ${a + b}, sonra $c ile çarp.",
                        solutionSteps = listOf(
                            "Parantez içi: $a + $b = ${a + b}.",
                            "Çarpma: ${a + b} × $c = $ans.",
                        ),
                        simplerExplanation = "Parantez 'ilk önce beni bitir!' der. ${a + b} bulduktan sonra $c ile çarp: $ans.",
                    )
                )
            } else {
                val big = a + b + 3
                val ans = (big - b) * c
                list.add(
                    QuestionBuilder.buildIntQuestion(
                        id = "t3_s2_e_${idx + 1}",
                        topicId = 3,
                        subtopicId = "t3_s2",
                        difficulty = Difficulty.EASY,
                        prompt = "($big − $b) × $c işleminin sonucu kaçtır?",
                        correctValue = ans,
                        distractorCandidates = listOf(big - b * c, ans + c, ans - c, (big + b) * c),
                        hint1 = "Önce parantezin içindeki çıkarmayı yap.",
                        hint2 = "$big − $b = ${big - b}. Şimdi $c ile çarp.",
                        solutionSteps = listOf(
                            "Parantez içi: $big − $b = ${big - b}.",
                            "Çarpma: ${big - b} × $c = $ans.",
                        ),
                        simplerExplanation = "Parantezi tek bir sayı gibi düşün: ${big - b}. Sonra ${big - b} × $c = $ans.",
                    )
                )
            }
        }

        // 14 MEDIUM: köşeli parantez k × [a − (b + c)]
        for (idx in 0 until 14) {
            val b = 2 + (idx % 4)
            val c = 1 + (idx % 3)
            val a = b + c + 3 + (idx % 5)
            val k = 2 + (idx % 4)
            val inner = b + c
            val bracket = a - inner
            val ans = k * bracket
            list.add(
                QuestionBuilder.buildIntQuestion(
                    id = "t3_s2_m_${idx + 1}",
                    topicId = 3,
                    subtopicId = "t3_s2",
                    difficulty = Difficulty.MEDIUM,
                    prompt = "$k × [$a − ($b + $c)] işleminin sonucu kaçtır?",
                    correctValue = ans,
                    distractorCandidates = listOf(k * a - inner, k * (a - b) + c, ans + k, ans - k),
                    hint1 = "İç içe parantezde her zaman EN İÇTEKİNDEN başla.",
                    hint2 = "En iç: ($b + $c) = $inner. Sonra köşeli parantez: $a − $inner = $bracket.",
                    solutionSteps = list.addSteps(
                        "En iç parantez: $b + $c = $inner.",
                        "Köşeli parantez: $a − $inner = $bracket.",
                        "Dış çarpma: $k × $bracket = $ans.",
                    ),
                    simplerExplanation = "Matruşka bebek gibi en küçük kutudan başla: $inner → $bracket → $k ile çarp = $ans!",
                )
            )
        }

        // 14 KPSS: çift parantez + bölme + dış toplama
        for (idx in 0 until 14) {
            val p = 2 + (idx % 4)
            val q = 2 + ((idx + 1) % 3)
            val sumPQ = p + q
            val m = (3 + (idx % 4)) * sumPQ
            val r = 6 + (idx % 5)
            val s = 2 + (idx % 4)
            val t = 2 + ((idx + 2) % 3)
            val ans = (m / sumPQ) + t * (r - s)
            list.add(
                QuestionBuilder.buildIntQuestion(
                    id = "t3_s2_k_${idx + 1}",
                    topicId = 3,
                    subtopicId = "t3_s2",
                    difficulty = Difficulty.KPSS,
                    prompt = "$m ÷ ($p + $q) + $t × ($r − $s) işleminin sonucu kaçtır?",
                    correctValue = ans,
                    distractorCandidates = listOf(
                        ans + t,
                        ans - t,
                        (m / sumPQ + t) * (r - s),
                        ans + 2,
                    ),
                    hint1 = "Önce iki parantezin içini de ayrı ayrı hesapla.",
                    hint2 = "($p + $q) = $sumPQ ve ($r − $s) = ${r - s}.",
                    solutionSteps = listOf(
                        "Parantezler: $p + $q = $sumPQ ve $r − $s = ${r - s}.",
                        "Bölme ve çarpma: $m ÷ $sumPQ = ${m / sumPQ} ve $t × ${r - s} = ${t * (r - s)}.",
                        "Toplama: ${m / sumPQ} + ${t * (r - s)} = $ans.",
                    ),
                    simplerExplanation = "Her adımda ifadeyi daha kısa yaz: $m ÷ $sumPQ + $t × ${r - s} → ${m / sumPQ} + ${t * (r - s)} = $ans!",
                )
            )
        }

        return list
    }

    private fun MutableList<Question>.addSteps(vararg s: String): List<String> = s.toList()
}
