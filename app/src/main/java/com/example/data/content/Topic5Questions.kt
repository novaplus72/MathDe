package com.example.data.content

import com.example.model.Difficulty
import com.example.model.Question

object Topic5Questions {
    private fun gcd(a: Int, b: Int): Int {
        var x = kotlin.math.abs(a)
        var y = kotlin.math.abs(b)
        while (y != 0) {
            val t = x % y
            x = y
            y = t
        }
        return x
    }

    private fun lcm(a: Int, b: Int): Int = (a / gcd(a, b)) * b

    fun buildAll(): List<Question> = buildSubtopic1() + buildSubtopic2() + buildSubtopic3()

    // t5_s1: Tek-Çift ve Ardışık Sayılar (42 Qs: 14 Easy, 14 Medium, 14 Advanced)
    private fun buildSubtopic1(): List<Question> {
        val list = mutableListOf<Question>()

        // 14 EASY: 1 + 2 + ... + n
        val easyNs = listOf(5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15, 16, 18, 20)
        easyNs.forEachIndexed { idx, n ->
            val ans = n * (n + 1) / 2
            list.add(
                QuestionBuilder.buildIntQuestion(
                    id = "t5_s1_e${idx + 1}",
                    topicId = 5,
                    subtopicId = "t5_s1",
                    difficulty = Difficulty.EASY,
                    prompt = "1 + 2 + 3 + … + $n toplamının sonucu kaçtır?",
                    correctValue = ans,
                    distractorCandidates = listOf(ans + n, ans - n, ans + 5, ans - 1, n * n / 2),
                    hint1 = "Ardışık toplam formülü: n × (n + 1) ÷ 2.",
                    hint2 = "$n × ${n + 1} = ${n * (n + 1)}, şimdi 2'ye böl.",
                    solutionSteps = listOf("n = $n alınır.", "n × (n + 1) = $n × ${n + 1} = ${n * (n + 1)}.", "İkiye böl: ${n * (n + 1)} ÷ 2 = $ans."),
                    simplerExplanation = "Baştan ve sondan eşleştir: 1 + $n = ${n + 1}. Bu çiftlerden ${n / 2.0} tane var → $ans.",
                )
            )
        }

        // 14 MEDIUM: Ardışık 3 tek/çift/normal sayının toplamından ortanca veya en büyük
        for (idx in 0 until 14) {
            val middle = 11 + idx * 2
            val isLargest = idx % 2 == 1
            val isEvenStep = idx % 3 == 0
            val step = if (isEvenStep) 2 else 1
            val first = middle - step
            val last = middle + step
            val sum = first + middle + last
            val kind = if (isEvenStep) "ardışık 3 tek" else "ardışık 3"
            val askWhat = if (isLargest) "en büyük" else "ortanca"
            val ans = if (isLargest) last else middle

            list.add(
                QuestionBuilder.buildIntQuestion(
                    id = "t5_s1_m${idx + 1}",
                    topicId = 5,
                    subtopicId = "t5_s1",
                    difficulty = Difficulty.MEDIUM,
                    prompt = "${kind.replaceFirstChar { it.uppercase() }} sayının toplamı $sum ise $askWhat sayı kaçtır?",
                    correctValue = ans,
                    distractorCandidates = listOf(first, middle, last, middle + 1, middle - 2, last + 2),
                    hint1 = "3 ardışık sayının toplamını 3'e bölersen ortanca sayıyı bulursun.",
                    hint2 = "$sum ÷ 3 = $middle (ortanca sayı).",
                    solutionSteps = listOf(
                        "Ortanca sayı = Toplam ÷ Adet = $sum ÷ 3 = $middle.",
                        "Sayılar: $first, $middle, $last.",
                        "İstenen $askWhat sayı = $ans.",
                    ),
                    simplerExplanation = "Toplamı sayı adedine bölünce tam ortadaki sayıyı buluruz: $middle. Sonra adım kadar ileri/geri git!",
                )
            )
        }

        // 14 ADVANCED: Terim sayısı ve terimler toplamı
        for (idx in 0 until 14) {
            val first = 4 + idx
            val step = 2 + (idx % 4)
            val terms = 8 + (idx % 7)
            val last = first + (terms - 1) * step
            val askSum = idx % 2 == 1
            val ans = if (askSum) ((first + last) * terms) / 2 else terms
            val prompt = if (askSum) {
                "$first + ${first + step} + … + $last toplamı kaçtır?"
            } else {
                "$first, ${first + step}, ${first + 2 * step}, …, $last dizisinde kaç terim vardır?"
            }
            list.add(
                QuestionBuilder.buildIntQuestion(
                    id = "t5_s1_k${idx + 1}",
                    topicId = 5,
                    subtopicId = "t5_s1",
                    difficulty = Difficulty.KPSS,
                    prompt = prompt,
                    correctValue = ans,
                    distractorCandidates = listOf(ans + 1, ans - 1, ans + step, ans - step, ans + 10),
                    hint1 = "Terim sayısı = (Son − İlk) ÷ Artış + 1.",
                    hint2 = if (askSum) "Önce terim sayısını ($terms) bul, sonra ((İlk+Son)÷2) × $terms yap." else "($last − $first) ÷ $step + 1 işlemini yap.",
                    solutionSteps = if (askSum) {
                        listOf(
                            "Terim sayısı = ($last − $first) ÷ $step + 1 = $terms.",
                            "Ortalama = ($first + $last) ÷ 2.",
                            "Toplam = (($first + $last) × $terms) ÷ 2 = $ans.",
                        )
                    } else {
                        listOf(
                            "Son − İlk = $last − $first = ${last - first}.",
                            "Artışa böl: ${last - first} ÷ $step = ${(last - first) / step}.",
                            "1 ekle: ${(last - first) / step} + 1 = $terms.",
                        )
                    },
                    simplerExplanation = "Farkı artış miktarına bölüp 1 eklemeyi unutma (başlangıç terimi için +1!).",
                )
            )
        }
        return list
    }

    // t5_s2: Bölünebilme Kuralları (42 Qs)
    private fun buildSubtopic2(): List<Question> {
        val list = mutableListOf<Question>()

        // 14 EASY: Remainder with 3 or 9
        for (idx in 0 until 14) {
            val d = if (idx % 2 == 0) 3 else 9
            val num = 142 + idx * 37
            val sumDigits = num.toString().sumOf { it.digitToInt() }
            val rem = sumDigits % d
            list.add(
                QuestionBuilder.buildIntQuestion(
                    id = "t5_s2_e${idx + 1}",
                    topicId = 5,
                    subtopicId = "t5_s2",
                    difficulty = Difficulty.EASY,
                    prompt = "$num sayısının $d ile bölümünden kalan kaçtır?",
                    correctValue = rem,
                    distractorCandidates = listOf((rem + 1) % d, (rem + 2) % d, (rem + 3) % 10, (rem + 4) % 10, 0, 1, 2),
                    hint1 = "$d ile bölünebilmede sayının rakamlarını toplamak yeterlidir.",
                    hint2 = "Rakamlar toplamı = $sumDigits. Şimdi $sumDigits sayısını $d'e böl.",
                    solutionSteps = listOf(
                        "Rakamları topla: $sumDigits.",
                        "$sumDigits sayısının $d ile bölümünden kalan = $rem.",
                        "Cevap: $rem.",
                    ),
                    simplerExplanation = "Büyük sayıyı bölme! Sadece rakamlarını topla ($sumDigits) ve kalanı bul.",
                )
            )
        }

        // 14 MEDIUM: Remainder with 4 or 5 or 11
        for (idx in 0 until 14) {
            val divisor = when (idx % 3) {
                0 -> 4
                1 -> 5
                else -> 11
            }
            val num = 2315 + idx * 127
            val rem = num % divisor
            list.add(
                QuestionBuilder.buildIntQuestion(
                    id = "t5_s2_m${idx + 1}",
                    topicId = 5,
                    subtopicId = "t5_s2",
                    difficulty = Difficulty.MEDIUM,
                    prompt = "$num sayısının $divisor ile bölümünden kalan kaçtır?",
                    correctValue = rem,
                    distractorCandidates = listOf((rem + 1) % divisor, (rem + 2) % divisor, (rem + 3) % divisor, rem + 1, rem + 2, 0),
                    hint1 = when (divisor) {
                        4 -> "Sadece son iki basamağa bak: ${num % 100}."
                        5 -> "Sadece son rakama bak: ${num % 10}."
                        else -> "Sağdan sola + , − , + , − işaretleriyle rakamları topla."
                    },
                    hint2 = when (divisor) {
                        4 -> "${num % 100} ÷ 4 işleminden kalanı bul."
                        5 -> "${num % 10} ÷ 5 işleminden kalanı bul."
                        else -> "$num = $divisor × ${num / divisor} + $rem."
                    },
                    solutionSteps = when (divisor) {
                        4 -> listOf("Son iki basamak = ${num % 100}.", "${num % 100} = 4 × ${(num % 100) / 4} + $rem.", "Kalan = $rem.")
                        5 -> listOf("Son basamak = ${num % 10}.", "${num % 10} sayısının 5'e bölümünden kalan = $rem.")
                        else -> {
                            val ds = num.toString().reversed().mapIndexed { i, c -> if (i % 2 == 0) c.digitToInt() else -c.digitToInt() }.sum()
                            listOf("Sağdan +, −, +, − toplamı = $ds.", "11'e göre kalan (0–10 arası) = $rem.")
                        }
                    },
                    simplerExplanation = "Kuralı bildiğinde $divisor ile kalanı bulmak 2 saniyeden kısa sürer!",
                )
            )
        }

        // 14 ADVANCED: Find missing digit a in "4a7" or "32a" divisible by 3, 9, or 15
        val advCases = listOf(
            Triple("2a5", 3, true), Triple("4a1", 9, true), Triple("52a", 6, true),
            Triple("7a2", 3, false), Triple("3a6", 9, true), Triple("8a4", 3, true),
            Triple("1a5", 15, false), Triple("6a0", 9, false), Triple("2a8", 3, true),
            Triple("9a2", 4, false), Triple("4a5", 15, true), Triple("3a2", 6, false),
            Triple("7a8", 9, true), Triple("5a6", 3, false),
        )
        advCases.forEachIndexed { idx, (pattern, div, findMax) ->
            val validDigits = (0..9).filter { d ->
                pattern.replace("a", d.toString()).toInt() % div == 0
            }
            val ans = if (findMax) validDigits.max() else validDigits.min()
            val modeLabel = if (findMax) "en büyük" else "en küçük"
            list.add(
                QuestionBuilder.buildIntQuestion(
                    id = "t5_s2_k${idx + 1}",
                    topicId = 5,
                    subtopicId = "t5_s2",
                    difficulty = Difficulty.KPSS,
                    prompt = "Üç basamaklı $pattern sayısı $div ile tam bölünüyorsa a rakamı $modeLabel kaç olabilir?",
                    correctValue = ans,
                    distractorCandidates = listOf((ans + 1) % 10, (ans + 2) % 10, (ans + 3) % 10, (ans + 9) % 10, 5),
                    hint1 = "$div ile bölünebilme şartını kontrol et.",
                    hint2 = "Uygun rakamlar: ${validDigits.joinToString(", ")}.",
                    solutionSteps = listOf(
                        "a yerine 0'dan 9'a rakamlar denenip $div ile tam bölünme kontrol edilir.",
                        "Tam bölünen değerler: ${validDigits.joinToString(", ")}.",
                        "İstenen $modeLabel rakam = $ans.",
                    ),
                    simplerExplanation = "Tüm rakamları yerine koyarak dene; şartı sağlayanların ${modeLabel} olanı $ans!",
                )
            )
        }
        return list
    }

    // t5_s3: Asal Çarpanlar, EBOB ve EKOK (42 Qs)
    private fun buildSubtopic3(): List<Question> {
        val list = mutableListOf<Question>()

        val pairsEasy = listOf(
            6 to 9, 8 to 12, 10 to 15, 12 to 18, 14 to 21, 15 to 20, 16 to 24,
            18 to 27, 20 to 30, 12 to 16, 18 to 24, 24 to 36, 9 to 12, 15 to 25,
        )
        pairsEasy.forEachIndexed { idx, (a, b) ->
            val ans = gcd(a, b)
            list.add(
                QuestionBuilder.buildIntQuestion(
                    id = "t5_s3_e${idx + 1}",
                    topicId = 5,
                    subtopicId = "t5_s3",
                    difficulty = Difficulty.EASY,
                    prompt = "EBOB($a, $b) değeri kaçtır?",
                    correctValue = ans,
                    distractorCandidates = listOf(ans * 2, (ans - 1).coerceAtLeast(1), ans + 1, ans + 2, lcm(a, b)),
                    hint1 = "Hem $a hem de $b sayısını kalansız bölen en büyük sayıyı ara.",
                    hint2 = "$a = $ans × ${a / ans} ve $b = $ans × ${b / ans}.",
                    solutionSteps = listOf("$a ve $b ortak bölenleri bulunur.", "En büyük ortak bölen = $ans."),
                    simplerExplanation = "İkisini de bölebilen en büyük ortak sayı $ans'dir.",
                )
            )
        }

        val pairsMed = listOf(
            4 to 6, 6 to 8, 6 to 10, 8 to 10, 8 to 12, 9 to 12, 10 to 12,
            12 to 15, 12 to 18, 14 to 21, 15 to 20, 6 to 9, 9 to 15, 10 to 15,
        )
        pairsMed.forEachIndexed { idx, (a, b) ->
            val ans = lcm(a, b)
            list.add(
                QuestionBuilder.buildIntQuestion(
                    id = "t5_s3_m${idx + 1}",
                    topicId = 5,
                    subtopicId = "t5_s3",
                    difficulty = Difficulty.MEDIUM,
                    prompt = "EKOK($a, $b) değeri kaçtır?",
                    correctValue = ans,
                    distractorCandidates = listOf(gcd(a, b), a * b, ans + a, ans - b, ans + 6),
                    hint1 = "İkisinin ortak katlarından en küçüğünü bul.",
                    hint2 = "Formül: ($a × $b) ÷ EBOB($a, $b).",
                    solutionSteps = listOf(
                        "EBOB($a, $b) = ${gcd(a, b)}.",
                        "EKOK = ($a × $b) ÷ ${gcd(a, b)} = $ans.",
                    ),
                    simplerExplanation = "Büyük olanın ($b) katlarını say: $a'ya tam bölünen ilk kat $ans!",
                )
            )
        }

        // 14 ADVANCED: Real-world EBOB/EKOK & a*b = EBOB*EKOK
        for (idx in 0 until 14) {
            if (idx % 2 == 0) {
                val p = 4 + (idx % 5)
                val q = p + 2
                val ans = lcm(p, q)
                list.add(
                    QuestionBuilder.buildIntQuestion(
                        id = "t5_s3_k${idx + 1}",
                        topicId = 5,
                        subtopicId = "t5_s3",
                        difficulty = Difficulty.KPSS,
                        prompt = "İki farklı zil $p ve $q dakikada bir çalıyor. Aynı anda çaldıktan en az kaç dakika sonra tekrar birlikte çalarlar?",
                        correctValue = ans,
                        distractorCandidates = listOf(p + q, gcd(p, q), ans + p, ans - 2, ans + 4),
                        hint1 = "Aynı anda denk gelme sorularında EKOK kullanılır.",
                        hint2 = "EKOK($p, $q) değerini hesapla.",
                        solutionSteps = listOf("EBOB($p, $q) = ${gcd(p, q)}.", "EKOK($p, $q) = $ans dakika."),
                        simplerExplanation = "Zillerin dakikalarının ortak katını buluyoruz → $ans dakika!",
                        unitSuffix = " dk",
                    )
                )
            } else {
                val g = 2 + (idx % 5)
                val x = g * (2 + (idx % 3))
                val y = g * (3 + ((idx + 1) % 4))
                val l = lcm(x, y)
                val actualG = gcd(x, y)
                list.add(
                    QuestionBuilder.buildIntQuestion(
                        id = "t5_s3_k${idx + 1}",
                        topicId = 5,
                        subtopicId = "t5_s3",
                        difficulty = Difficulty.KPSS,
                        prompt = "EBOB(a, b) = $actualG ve EKOK(a, b) = $l'dir. Sayılardan biri $x olduğuna göre diğer sayı kaçtır?",
                        correctValue = y,
                        distractorCandidates = listOf(y + actualG, (y - actualG).coerceAtLeast(1), x + actualG, actualG * 2, y + 1),
                        hint1 = "a × b = EBOB × EKOK kuralını hatırla.",
                        hint2 = "$x × b = $actualG × $l = ${actualG * l}.",
                        solutionSteps = listOf(
                            "a × b = $actualG × $l = ${actualG * l}.",
                            "b = ${actualG * l} ÷ $x = $y.",
                        ),
                        simplerExplanation = "İki sayının çarpımı her zaman EBOB ile EKOK'un çarpımına eşittir!",
                    )
                )
            }
        }
        return list
    }
}
