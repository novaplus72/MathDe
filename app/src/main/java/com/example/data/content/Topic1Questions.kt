package com.example.data.content

import com.example.model.Difficulty
import com.example.model.Question

object Topic1Questions {
    fun buildAll(): List<Question> = buildPlaceValueQuestions() + buildMentalAddSubQuestions()

    // Subtopic t1_s1: Basamak Değeri ve Çözümleme (42 questions: 14 Easy, 14 Medium, 14 KPSS)
    private fun buildPlaceValueQuestions(): List<Question> {
        val list = mutableListOf<Question>()

        // 14 EASY: basamak değeri ve basit çözümleme
        val easyNums = listOf(
            Triple(347, 1, "onlar"),
            Triple(582, 2, "yüzler"),
            Triple(1649, 3, "binler"),
            Triple(805, 2, "yüzler"),
            Triple(2734, 1, "onlar"),
            Triple(4918, 2, "yüzler"),
            Triple(635, 0, "birler"),
            Triple(7290, 3, "binler"),
            Triple(914, 1, "onlar"),
            Triple(3082, 2, "yüzler"),
            Triple(5467, 1, "onlar"),
            Triple(892, 2, "yüzler"),
            Triple(4125, 3, "binler"),
            Triple(6703, 0, "birler"),
        )
        easyNums.forEachIndexed { idx, (num, placePow, placeName) ->
            val mult = when (placePow) { 0 -> 1; 1 -> 10; 2 -> 100; else -> 1000 }
            val digit = (num / mult) % 10
            val ans = digit * mult
            list.add(
                QuestionBuilder.buildIntQuestion(
                    id = "t1_s1_e_${idx + 1}",
                    topicId = 1,
                    subtopicId = "t1_s1",
                    difficulty = Difficulty.EASY,
                    prompt = "$num sayısındaki $placeName basamağında bulunan rakamın basamak değeri kaçtır?",
                    correctValue = ans,
                    distractorCandidates = listOf(digit, digit * 10, digit * 100, digit * 1000, ans + mult, if (ans >= 10) ans / 10 else ans + 5),
                    hint1 = "Önce en sağdan sola doğru say: birler, onlar, yüzler, binler.",
                    hint2 = "$placeName basamağındaki rakam $digit'dir. Bu rakamı $mult ile çarp.",
                    solutionSteps = listOf(
                        "$num sayısında $placeName basamağındaki rakam $digit'dir.",
                        "Basamak değeri = Rakam × Basamak Katsayısı.",
                        "$digit × $mult = $ans.",
                    ),
                    simplerExplanation = "Sayıyı paraya çevir gibi düşün: $digit tane $mult TL'lik banknot kaç TL eder? Tam $ans TL eder!",
                )
            )
        }

        // 14 MEDIUM: basamak değeri farkı, toplamı, ab + ba, ab - ba
        val abPairs = listOf(
            3 to 5, 4 to 7, 2 to 8, 1 to 6, 5 to 9, 2 to 7, 3 to 8,
            6 to 2, 8 to 3, 9 to 4, 7 to 1, 5 to 2, 8 to 5, 9 to 1,
        )
        abPairs.forEachIndexed { idx, (a, b) ->
            if (idx < 7) {
                val ab = 10 * a + b
                val ba = 10 * b + a
                val sum = ab + ba
                list.add(
                    QuestionBuilder.buildIntQuestion(
                        id = "t1_s1_m_${idx + 1}",
                        topicId = 1,
                        subtopicId = "t1_s1",
                        difficulty = Difficulty.MEDIUM,
                        prompt = "a = $a ve b = $b olduğuna göre iki basamaklı ab ve ba sayılarının toplamı (ab + ba) kaçtır?",
                        correctValue = sum,
                        distractorCandidates = listOf(sum - 10, sum + 10, 10 * (a + b), 2 * (a + b), 9 * (a + b), sum + 11),
                        hint1 = "ab sayısı $ab, ba sayısı $ba olur.",
                        hint2 = "Kısa kural: ab + ba = 11 × (a + b) = 11 × ${a + b}.",
                        solutionSteps = listOf(
                            "ab = $ab ve ba = $ba.",
                            "Çözümleme ile: ab + ba = 11(a + b).",
                            "11 × ($a + $b) = 11 × ${a + b} = $sum.",
                        ),
                        simplerExplanation = "Alt alta yaz: $ab + $ba. Birler: $b + $a = ${a + b}. Onlar: $a + $b = ${a + b} onluk. Sonuç $sum!",
                    )
                )
            } else {
                val ab = 10 * a + b
                val ba = 10 * b + a
                val diff = ab - ba
                list.add(
                    QuestionBuilder.buildIntQuestion(
                        id = "t1_s1_m_${idx + 1}",
                        topicId = 1,
                        subtopicId = "t1_s1",
                        difficulty = Difficulty.MEDIUM,
                        prompt = "a = $a ve b = $b için iki basamaklı ab sayısı, ba sayısından kaç fazladır?",
                        correctValue = diff,
                        distractorCandidates = listOf(diff + 9, diff - 9, 10 * (a - b), a - b, diff + 1, 11 * (a - b)),
                        hint1 = "'Kaç fazladır?' demek ab − ba çıkarma işlemi demektir.",
                        hint2 = "Kısa kural: ab − ba = 9 × (a − b) = 9 × ${a - b}.",
                        solutionSteps = listOf(
                            "ab = $ab ve ba = $ba.",
                            "Fark: ab − ba = 9(a − b).",
                            "9 × ($a − $b) = 9 × ${a - b} = $diff.",
                        ),
                        simplerExplanation = "Direkt sayıları yazıp çıkaralım: $ab − $ba = $diff. Rakamlar yer değiştirince fark hep 9'un katı çıkar!",
                    )
                )
            }
        }

        // 14 KPSS: rakam değiştirme, sayı değeri değişimi, üç basamaklı çözümleme
        val kpssSpecs = listOf(
            Triple(2, 3, 0), Triple(3, 5, 1), Triple(1, 4, 2), Triple(4, 2, 0),
            Triple(2, 7, 1), Triple(5, 3, 0), Triple(1, 6, 3),
        )
        kpssSpecs.forEachIndexed { idx, (h, t, o) ->
            val delta = h * 100 - t * 10 + o
            list.add(
                QuestionBuilder.buildIntQuestion(
                    id = "t1_s1_k_${idx + 1}",
                    topicId = 1,
                    subtopicId = "t1_s1",
                    difficulty = Difficulty.KPSS,
                    prompt = "Üç basamaklı bir sayının yüzler basamağı $h artırılır, onlar basamağı $t azaltılır ve birler basamağı $o artırılırsa sayı kaç artar?",
                    correctValue = delta,
                    distractorCandidates = listOf(delta + 20, delta - 20, h * 100 + t * 10 + o, h * 10 + t, delta + 100, delta - 10),
                    hint1 = "Her basamağın değişimini kendi basamak değeri (100, 10, 1) ile çarp.",
                    hint2 = "Yüzler: +${h * 100}, Onlar: −${t * 10}, Birler: +$o.",
                    solutionSteps = listOf(
                        "Yüzler basamağı $h artarsa sayı +${h * 100} değişir.",
                        "Onlar basamağı $t azalırsa sayı −${t * 10} değişir.",
                        "Birler basamağı $o artarsa sayı +$o değişir.",
                        "Toplam değişim: ${h * 100} − ${t * 10} + $o = $delta artar.",
                    ),
                    simplerExplanation = "Herhangi bir sayı seç, mesela 555! Yüzleri $h artır, onları $t azalt, birleri $o artır: ${555 + delta}. Farkı çıkar: ${555 + delta} − 555 = $delta!",
                )
            )
        }
        val kpssReverse = listOf(
            Pair(4, 2), Pair(5, 1), Pair(6, 3), Pair(7, 2), Pair(8, 3), Pair(9, 4), Pair(6, 2),
        )
        kpssReverse.forEachIndexed { idx, (a, b) ->
            val ab = 10 * a + b
            val ba = 10 * b + a
            val sumDigits = a + b
            val diff = ab - ba
            list.add(
                QuestionBuilder.buildIntQuestion(
                    id = "t1_s1_k_${idx + 8}",
                    topicId = 1,
                    subtopicId = "t1_s1",
                    difficulty = Difficulty.KPSS,
                    prompt = "İki basamaklı bir sayının rakamları toplamı $sumDigits'dir. Rakamları yer değiştirildiğinde sayı $diff azalıyor. Bu sayının ilk hâli kaçtır?",
                    correctValue = ab,
                    distractorCandidates = listOf(ba, ab + 9, ab - 9, ab + 11, ab - 10),
                    hint1 = "Sayıya ab dersek yeni sayı ba olur ve ab − ba = $diff.",
                    hint2 = "9(a − b) = $diff ⇒ a − b = ${a - b}. Şimdi a + b = $sumDigits ile düşün.",
                    solutionSteps = listOf(
                        "a + b = $sumDigits verildi.",
                        "ab − ba = 9(a − b) = $diff ⇒ a − b = ${a - b}.",
                        "İki sayıyı topla: 2a = ${sumDigits + (a - b)} ⇒ a = $a, buradan b = $b.",
                        "İlk sayı ab = $ab olur. Sağlama: $ab − $ba = $diff ✓",
                    ),
                    simplerExplanation = "Toplamları $sumDigits olan rakamları dene: ($a, $b) için $ab − $ba = $diff şartını tam sağlıyor!",
                )
            )
        }

        return list
    }

    // Subtopic t1_s2: Toplama, Çıkarma ve Zihinden İşlem (42 questions: 14 Easy, 14 Medium, 14 KPSS)
    private fun buildMentalAddSubQuestions(): List<Question> {
        val list = mutableListOf<Question>()

        // 14 EASY: yuvarlayarak toplama ve 100'den çıkarma
        val easyPairs = listOf(
            39 to 26, 48 to 35, 29 to 44, 58 to 27, 69 to 18, 37 to 49, 78 to 15,
            100 to 37, 100 to 54, 100 to 68, 100 to 29, 100 to 46, 100 to 73, 100 to 82,
        )
        easyPairs.forEachIndexed { idx, (a, b) ->
            if (idx < 7) {
                val ans = a + b
                list.add(
                    QuestionBuilder.buildIntQuestion(
                        id = "t1_s2_e_${idx + 1}",
                        topicId = 1,
                        subtopicId = "t1_s2",
                        difficulty = Difficulty.EASY,
                        prompt = "$a + $b işleminin sonucu kaçtır?",
                        correctValue = ans,
                        distractorCandidates = listOf(ans - 10, ans + 10, ans - 1, ans + 1, ans + 2),
                        hint1 = "Birinci sayıyı en yakın onluğa yuvarla, eklediğini ikinci sayıdan çıkar.",
                        hint2 = "Onlukları ve birlikleri ayrı ayrı toplayıp birleştir.",
                        solutionSteps = listOf(
                            "Onluklar: ${(a / 10) * 10} + ${(b / 10) * 10} = ${(a / 10 + b / 10) * 10}.",
                            "Birlikler: ${a % 10} + ${b % 10} = ${a % 10 + b % 10}.",
                            "Toplam: ${(a / 10 + b / 10) * 10} + ${a % 10 + b % 10} = $ans.",
                        ),
                        simplerExplanation = "Cebinde $a TL vardı, $b TL daha koydun. Önce yuvarlak kısmı sonra küsuratı ekleyince $ans TL olur.",
                    )
                )
            } else {
                val ans = a - b
                list.add(
                    QuestionBuilder.buildIntQuestion(
                        id = "t1_s2_e_${idx + 1}",
                        topicId = 1,
                        subtopicId = "t1_s2",
                        difficulty = Difficulty.EASY,
                        prompt = "$a − $b işleminin sonucu kaçtır?",
                        correctValue = ans,
                        distractorCandidates = listOf(ans + 10, ans - 10, ans + 1, ans - 1, b),
                        hint1 = "$b'den 100'e ileri doğru saymak çok daha kolaydır!",
                        hint2 = "$b sayısını önce en yakın onluğa tamamla, sonra 100'e git.",
                        solutionSteps = listOf(
                            "$b'den ${((b / 10) + 1) * 10}'a gitmek için +${10 - (b % 10)}.",
                            "${((b / 10) + 1) * 10}'dan 100'e gitmek için +${100 - ((b / 10) + 1) * 10}.",
                            "Toplam fark: $ans. Sağlama: $b + $ans = 100 ✓",
                        ),
                        simplerExplanation = "100 TL verdin, $b TL tuttu. Önce bozuk parayı 10'a tamamla, üstüne onlukları say: $ans TL para üstü!",
                    )
                )
            }
        }

        // 14 MEDIUM: üçlü zihinden işlem ve market hesabı
        val medTriples = listOf(
            Triple(145, 78, 55), Triple(236, 94, 64), Triple(182, 67, 18), Triple(320, 145, 80),
            Triple(275, 88, 25), Triple(164, 59, 36), Triple(410, 165, 90),
            Triple(250, 86, 49), Triple(300, 118, 72), Triple(400, 134, 86), Triple(500, 215, 95),
            Triple(350, 128, 62), Triple(220, 67, 53), Triple(450, 185, 115),
        )
        medTriples.forEachIndexed { idx, (a, b, c) ->
            if (idx < 7) {
                val ans = a + b + c
                list.add(
                    QuestionBuilder.buildIntQuestion(
                        id = "t1_s2_m_${idx + 1}",
                        topicId = 1,
                        subtopicId = "t1_s2",
                        difficulty = Difficulty.MEDIUM,
                        prompt = "$a + $b + $c işlemini kolayca gruplayarak bulalım:",
                        correctValue = ans,
                        distractorCandidates = listOf(ans + 10, ans - 10, ans + 20, ans - 20, ans + 5),
                        hint1 = "Birler basamakları toplamı 10 eden iki sayıyı önce topla!",
                        hint2 = "Önce $a + $c = ${a + c} yap, sonra $b ekle.",
                        solutionSteps = listOf(
                            "Kolay ikiliyi grupla: $a + $c = ${a + c}.",
                            "Kalan sayıyı ekle: ${a + c} + $b = $ans.",
                        ),
                        simplerExplanation = "Toplamada sıra önemsizdir. Birbirini onluğa/yüzlüğe tamamlayan $a ile $c'yi birleştir, gerisi çok rahat!",
                    )
                )
            } else {
                val spent = b + c
                val ans = a - spent
                list.add(
                    QuestionBuilder.buildIntQuestion(
                        id = "t1_s2_m_${idx + 1}",
                        topicId = 1,
                        subtopicId = "t1_s2",
                        difficulty = Difficulty.MEDIUM,
                        prompt = "Cebinde $a TL var. Markette $b TL ve manavda $c TL harcadın. Geriye kaç TL kaldı?",
                        correctValue = ans,
                        distractorCandidates = listOf(ans + 10, ans - 10, spent, a - b, ans + 20),
                        hint1 = "Önce toplam ne kadar harcadığını bul: $b + $c.",
                        hint2 = "Başlangıç parası $a'dan toplam harcamayı ($spent) çıkar.",
                        solutionSteps = listOf(
                            "Toplam harcama: $b + $c = $spent TL.",
                            "Kalan para: $a − $spent = $ans TL.",
                            "Sağlama: $spent + $ans = $a ✓",
                        ),
                        simplerExplanation = "İki harcamayı tek sepete koy: $spent TL tuttu. $a TL'den $spent TL çıkınca $ans TL kalır.",
                    )
                )
            }
        }

        // 14 KPSS: ardışık fark/dengeli toplama ve eksik sayıyı bulma
        val kpssSpecs = (0 until 14).toList()
        kpssSpecs.forEach { idx ->
            when {
                idx < 7 -> {
                    val base = 120 + idx * 35
                    val k = 14 + idx * 3
                    val a = base + k
                    val b = base - k + 8
                    val diff = (a + 12) - (b + 12)
                    val ans = a + b + (100 - k)
                    list.add(
                        QuestionBuilder.buildIntQuestion(
                            id = "t1_s2_k_${idx + 1}",
                            topicId = 1,
                            subtopicId = "t1_s2",
                            difficulty = Difficulty.KPSS,
                            prompt = "Bir kırtasiyede sabah $a, öğleden sonra $b ve akşam ${100 - k} adet defter satıldı. Gün sonunda toplam kaç defter satılmıştır?",
                            correctValue = ans,
                            distractorCandidates = listOf(ans + 10, ans - 10, ans + diff, a + b, ans - 8),
                            hint1 = "İlk iki sayıyı topla, sonra akşam satılanı ekle.",
                            hint2 = "$a + $b = ${a + b}. Üstüne ${100 - k} eklerken önce 100 ekle, sonra $k çıkar!",
                            solutionSteps = listOf(
                                "Sabah + öğleden sonra: $a + $b = ${a + b}.",
                                "Akşam ekle: ${a + b} + ${100 - k} = $ans.",
                                "Pratik yol: ${a + b} + 100 − $k = $ans.",
                            ),
                            simplerExplanation = "Son sayıyı eklerken zorlanırsan 100 ekleyip $k geri gel: sonuç tam $ans!",
                        )
                    )
                }
                else -> {
                    val i = idx - 7
                    val start = 340 + i * 25
                    val add = 185 + i * 15
                    val wrongAdd = add - 30 - i * 2
                    val total = start + add
                    val targetSub = 95 + i * 10
                    val ans = total - targetSub
                    list.add(
                        QuestionBuilder.buildIntQuestion(
                            id = "t1_s2_k_${idx + 1}",
                            topicId = 1,
                            subtopicId = "t1_s2",
                            difficulty = Difficulty.KPSS,
                            prompt = "Bir depoda $start litre su vardı. Önce $add litre su eklendi, sonra $targetSub litre kullanıldı. Depoda kaç litre su kaldı?",
                            correctValue = ans,
                            distractorCandidates = listOf(ans + 30, ans - 30, total, start + wrongAdd - targetSub, ans + 10),
                            hint1 = "Önce net değişimi bulmak işi kolaylaştırır: +$add − $targetSub.",
                            hint2 = "Net eklenen su: ${add - targetSub} litre. Bunu $start ile topla!",
                            solutionSteps = listOf(
                                "Net değişim: $add − $targetSub = +${add - targetSub} litre.",
                                "Son miktar: $start + ${add - targetSub} = $ans litre.",
                                "Alternatif: ($start + $add) − $targetSub = $total − $targetSub = $ans.",
                            ),
                            simplerExplanation = "Eklenen ve çıkandan hangisi büyük? Eklenen ${add - targetSub} litre daha fazla. $start'ın üstüne ${add - targetSub} koy: $ans!",
                        )
                    )
                }
            }
        }

        return list
    }
}
