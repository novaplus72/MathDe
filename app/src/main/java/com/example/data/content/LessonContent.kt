package com.example.data.content

import com.example.model.CheckQuestion
import com.example.model.CommonMistake
import com.example.model.Difficulty
import com.example.model.LessonChunk
import com.example.model.SummaryCard
import com.example.model.TopicLesson
import com.example.model.VisualDiagramType
import com.example.model.WorkedExample

object LessonContent {
    val lessonsByTopic: Map<Int, TopicLesson> = mapOf(
        1 to topic1Lesson(),
        2 to topic2Lesson(),
        3 to topic3Lesson(),
        4 to topic4Lesson(),
        5 to LessonContentPart2.topic5Lesson(),
        6 to LessonContentPart2.topic6Lesson(),
        7 to LessonContentPart2.topic7Lesson(),
        8 to LessonContentPart2.topic8Lesson(),
    )

    fun lessonFor(topicId: Int): TopicLesson? = lessonsByTopic[topicId]

    private fun topic1Lesson() = TopicLesson(
        topicId = 1,
        dailyLifeTitle = "Markette Para Üstü Hesabı",
        dailyLifeQuestion = "Cebinde 200 TL var. 68 TL'ye ekmek-peynir, 57 TL'ye meyve aldın. Kasiyer sana 65 TL verdi. Doğru mu verdi?",
        dailyLifeHook = "Sayıları tek parça gibi değil, onluk ve birlik olarak ayırarak düşünürsek kalem bile kullanmadan cevabı 3 saniyede buluruz!",
        dailyLifeAnswer = "68 + 57: önce 60 + 50 = 110, sonra 8 + 7 = 15. Toplam 125 TL. 200 − 125 = 75 TL olmalı. Kasiyer 10 TL eksik vermiş!",
        chunks = listOf(
            LessonChunk(
                id = "t1_c1",
                title = "Basamak Değeri Nedir?",
                explanation = "Bir rakamın durduğu yer onun gerçek değerini belirler. Örneğin 347 sayısındaki 3, aslında 3 tane değil 300'dür! En sağdaki basamak 'birler', bir solu 'onlar', bir solu 'yüzler', onun solu 'binler' basamağıdır.",
                keyPoint = "ab iki basamaklı sayısı = 10a + b  |  abc üç basamaklı sayısı = 100a + 10b + c",
                visualType = VisualDiagramType.PLACE_VALUE_BLOCKS,
                checkQuestions = listOf(
                    CheckQuestion(
                        prompt = "5.482 sayısındaki 4 rakamının basamak değeri kaçtır?",
                        options = listOf("4", "40", "400", "4.000", "48"),
                        correctIndex = 2,
                        feedbackCorrect = "Harika! 4 yüzler basamağında olduğu için değeri 400'dür.",
                        feedbackWrong = "Rakamın kendisi 4 ama sağında iki rakam (8 ve 2) var; bu yüzden 400 olur.",
                    ),
                    CheckQuestion(
                        prompt = "İki basamaklı ab ve ba sayılarının toplamı hangisine daima eşittir?",
                        options = listOf("10(a+b)", "11(a+b)", "9(a+b)", "a+b", "20(a+b)"),
                        correctIndex = 1,
                        feedbackCorrect = "Süper! (10a + b) + (10b + a) = 11a + 11b = 11(a+b).",
                        feedbackWrong = "Açarak toplayalım: ab = 10a + b ve ba = 10b + a. Toplarsak 11a + 11b olur.",
                    ),
                ),
            ),
            LessonChunk(
                id = "t1_c2",
                title = "Zihinden Toplama ve Çıkarma",
                explanation = "Zihinden işlem yapmak için sayıları 10, 50, 100 gibi rahat sayılara tamamlarız. 39 + 26 yaparken 39'u 40 yap (+1 al), 26'dan 1 çıkar (25): 40 + 25 = 65! Çıkarmada ise ileri saymak çok kolaydır: 82 − 57 için 57'den 60'a (+3), 60'tan 82'ye (+22). Toplam 25!",
                keyPoint = "Yuvarla ve dengele: Birinden ne eklersen diğerinden aynısını çıkar (toplamada).",
                visualType = VisualDiagramType.ADDITION_MAKE_TEN,
                checkQuestions = listOf(
                    CheckQuestion(
                        prompt = "48 + 37 işlemini zihinden yaparken 48'i 50 yapmak için 37'den kaç alırız?",
                        options = listOf("1", "2", "3", "5", "7"),
                        correctIndex = 1,
                        feedbackCorrect = "Aynen! 50 + 35 = 85. Ne kadar temiz, değil mi?",
                        feedbackWrong = "48'in 50 olması için 2 lazım; o 2'yi 37'den ödünç alırız → 50 + 35 = 85.",
                    ),
                    CheckQuestion(
                        prompt = "100 − 63 işleminin sonucu kaçtır?",
                        options = listOf("33", "37", "43", "47", "27"),
                        correctIndex = 1,
                        feedbackCorrect = "Tam isabet! 63 + 7 = 70, 70 + 30 = 100 → 37.",
                        feedbackWrong = "İleri sayarak dene: 63'ten 70'e 7 adım, 70'ten 100'e 30 adım. Toplam 37.",
                    ),
                ),
            ),
            LessonChunk(
                id = "t1_c3",
                title = "Köprü Kurarak Hızlı Hesap",
                explanation = "Üç veya dört sayı toplanırken sırayla toplamak yerine birbirini 10'a ya da 100'e tamamlayan ikilileri eşleştirmek müthiş hız kazandırır. Mesela 37 + 58 + 63 işleminde 37 ile 63'ü eşleştir: hemen 100! Üstüne 58 koy → 158!",
                keyPoint = "Toplamada sıra değişmez: Birbirini 100'e tamamlayan sayıları önce birleştir.",
                visualType = VisualDiagramType.MENTAL_MATH_BRIDGES,
                checkQuestions = listOf(
                    CheckQuestion(
                        prompt = "24 + 69 + 76 işleminin sonucu kaçtır?",
                        options = listOf("159", "169", "179", "163", "171"),
                        correctIndex = 1,
                        feedbackCorrect = "Müthiş! 24 + 76 = 100, üstüne 69 ekle → 169.",
                        feedbackWrong = "Önce 24 ile 76'yı birleştir (100). Sonra 100 + 69 = 169.",
                    ),
                    CheckQuestion(
                        prompt = "145 + 39 + 55 işlemini köprü kurarak bulalım:",
                        options = listOf("229", "235", "239", "249", "245"),
                        correctIndex = 2,
                        feedbackCorrect = "Harikasın! 145 + 55 = 200, 200 + 39 = 239.",
                        feedbackWrong = "145 ve 55'in toplamı tam 200 eder. Üstüne 39 ekle: 239.",
                    ),
                ),
            ),
        ),
        workedExamples = listOf(
            WorkedExample(Difficulty.EASY, "Örnek 1: Basamak Çözümleme", "345 sayısını basamak değerlerinin toplamı olarak yazalım.", listOf("3 yüzler basamağında → 300", "4 onlar basamağında → 40", "5 birler basamağında → 5", "Toplam: 300 + 40 + 5 = 345"), "300 + 40 + 5"),
            WorkedExample(Difficulty.EASY, "Örnek 2: Zihinden Toplama", "67 + 29 işleminin sonucunu bulalım.", listOf("29'u 30'a yuvarla (+1 ekledik).", "67 + 30 = 97.", "Başta 1 fazla eklediğimiz için 1 çıkar: 97 − 1 = 96."), "96"),
            WorkedExample(Difficulty.EASY, "Örnek 3: Köprü Kurma", "38 + 47 + 62 toplamını kalemsiz bulalım.", listOf("Birler basamağı 8 ve 2 olanları eşleştir: 38 + 62 = 100.", "Kalan sayıyı ekle: 100 + 47 = 147."), "147"),
            WorkedExample(Difficulty.MEDIUM, "Örnek 4: İleri Sayarak Çıkarma", "142 − 88 kaçtır?", listOf("88'den 100'e gitmek için +12 gerekir.", "100'den 142'ye gitmek için +42 gerekir.", "Toplam fark: 12 + 42 = 54."), "54"),
            WorkedExample(Difficulty.MEDIUM, "Örnek 5: ab − ba Farkı", "İki basamaklı ab ve ba sayıları için ab − ba = 36 ise a − b kaçtır?", listOf("ab = 10a + b ve ba = 10b + a.", "Çıkarınca: (10a + b) − (10b + a) = 9a − 9b = 9(a − b).", "9(a − b) = 36 olduğundan a − b = 36 ÷ 9 = 4."), "4"),
            WorkedExample(Difficulty.MEDIUM, "Örnek 6: Eşit Sayıda Artırma", "Bir toplama işleminde birinci sayı 25 artırılır, ikinci sayı 12 azaltılırsa sonuç nasıl değişir?", listOf("Birinci sayı +25 etkiler.", "İkinci sayı −12 etkiler.", "Net değişim: +25 − 12 = +13 (sonuç 13 artar)."), "13 artar"),
            WorkedExample(Difficulty.KPSS, "Örnek 7: Rakamları Yer Değişen Sayı", "İki basamaklı bir sayının rakamları toplamı 11'dir. Sayının rakamları yer değiştirirse sayı 27 artıyor. İlk sayı kaçtır?", listOf("Sayı ab olsun. Yeni sayı ba = ab + 27.", "ba − ab = 9(b − a) = 27 ⇒ b − a = 3.", "a + b = 11 ve b − a = 3 değerlerini dene: b = 7, a = 4.", "İlk sayı 47'dir. Sağlama: 74 − 47 = 27 ✓"), "47"),
            WorkedExample(Difficulty.KPSS, "Örnek 8: Yüzler Basamağı Değişimi", "Üç basamaklı bir sayıda yüzler basamağı 2 artırılıp onlar basamağı 3 azaltılırsa sayı nasıl değişir?", listOf("Yüzler basamağı +2 ⇒ sayı 200 artar.", "Onlar basamağı −3 ⇒ sayı 30 azalır.", "Net değişim: +200 − 30 = +170 (170 artar)."), "170 artar"),
        ),
        commonMistakes = listOf(
            CommonMistake("Sayı Değeri ile Basamak Değerini Karıştırmak", "648'de 6'nın basamak değerine 6 demek", "6'nın basamak değeri 600'dür (sayı değeri 6'dır)", "Soruda 'basamak değeri' mi yoksa 'sayı değeri' mi dendiğini mutlaka kontrol et."),
            CommonMistake("Onluk Bozmada Acele Etmek", "100 − 47 = 63 bulmak", "100 − 47 = 53 (47 + 53 = 100)", "Sonucu zihninde toplayarak 2 saniyede sağlama yap: 47 + 63 = 110 olurdu!"),
            CommonMistake("ab + ba'yı 2ab Sanmak", "ab + ba = 2(ab) yazmak", "ab + ba = 11(a + b)", "Sayıda a ve b çarpım halinde değil, yan yana basamaklardır."),
            CommonMistake("Baş Basamağa Sıfır Yazmak", "05 sayısını iki basamaklı saymak", "En baştaki rakam asla 0 olamaz", "Sıfır başta olursa sayı küçülür; 05 aslında bir basamaklı 5'tir."),
        ),
        summaryCard = SummaryCard(
            topicId = 1,
            title = "Sayı Hissi Özet Kartı",
            subtitle = "Tek bakışta tüm kurallar",
            goldenRules = listOf(
                "Basamak değeri = Rakam × Bulunduğu basamak (1, 10, 100, 1000...)",
                "Toplamada bir sayıya +k ekleyip diğerinden −k çıkarırsan sonuç değişmez.",
                "Birbirini 10 veya 100'e tamamlayan sayıları önce grupla.",
                "Çıkarmada sonucu geri toplayarak mutlaka sağlama yap.",
                "a, b rakam ise: 0 ≤ a ≤ 9 (en baştaki rakam 0 olamaz!).",
            ),
            formulas = listOf(
                "ab" to "10a + b",
                "ab + ba" to "11(a + b)",
                "ab − ba" to "9(a − b)",
                "abc" to "100a + 10b + c",
                "a + b" to "(a + k) + (b − k)",
            ),
            quickTip = "Rakamları yer değiştirme sorularında 9'un ve 11'in katlarını hemen hatırla!",
        ),
    )

    private fun topic2Lesson() = TopicLesson(
        topicId = 2,
        dailyLifeTitle = "Atölyede Kutu Paketleme",
        dailyLifeQuestion = "78 tane parçayı 12'şerli kutulara koyacaksın. Kaç kutu tamamen dolar, kaç parça dışarıda kalır?",
        dailyLifeHook = "Çarpma aslında hızlı toplama, bölme ise eşit gruplara ayırmadır. Kalan ise 'grubu dolduramayan artan parça'dır.",
        dailyLifeAnswer = "6 × 12 = 72 parça 6 kutuyu doldurur. 78 − 72 = 6 parça artar! (Kalan 6, bölen 12'den küçüktür.)",
        chunks = listOf(
            LessonChunk(
                id = "t2_c1",
                title = "Çarpmanın Mantığı ve Kısa Yolları",
                explanation = "6 × 4 demek '6 tane 4'ü topla' demektir (4+4+4+4+4+4 = 24). 5 ile çarparken önce 10 ile çarpıp yarıya böl! (14 × 5 = 140 ÷ 2 = 70). 9 ile çarparken 10 ile çarpıp kendisini çıkar! (14 × 9 = 140 − 14 = 126). 11 ile çarparken 10 katına kendisini ekle!",
                keyPoint = "9×a = 10a − a  |  5×a = (10a) ÷ 2  |  11×a = 10a + a",
                visualType = VisualDiagramType.MULTIPLICATION_GROUPS,
                checkQuestions = listOf(
                    CheckQuestion(
                        prompt = "16 × 5 işlemini kısa yoldan bulalım:",
                        options = listOf("70", "75", "80", "85", "90"),
                        correctIndex = 2,
                        feedbackCorrect = "Harika! 16 × 10 = 160, yarısı 80.",
                        feedbackWrong = "16'nın 10 katı 160, yarısını alırsak 80 olur.",
                    ),
                    CheckQuestion(
                        prompt = "12 × 9 kaç eder?",
                        options = listOf("98", "106", "108", "112", "118"),
                        correctIndex = 2,
                        feedbackCorrect = "Aferin! 120 − 12 = 108.",
                        feedbackWrong = "12 × 10 = 120. Bir tane 12 çıkarırsan 120 − 12 = 108.",
                    ),
                ),
            ),
            LessonChunk(
                id = "t2_c2",
                title = "Bölme İşlemi ve Sağlama",
                explanation = "Bölme, 'Büyük sayının içinde küçük sayıdan kaç tane var?' sorusudur. 84 ÷ 4 yaparken parçalayabilirsin: 80 ÷ 4 = 20 ve 4 ÷ 4 = 1 → toplam 21! Her bölmenin sağlaması çarpmadır: 21 × 4 = 84!",
                keyPoint = "Parçala-böl: 84 ÷ 4 = (80 ÷ 4) + (4 ÷ 4) = 20 + 1 = 21",
                visualType = VisualDiagramType.BALANCE_CHECK_SCALE,
                checkQuestions = listOf(
                    CheckQuestion(
                        prompt = "96 ÷ 3 işleminin sonucu kaçtır?",
                        options = listOf("22", "31", "32", "33", "36"),
                        correctIndex = 2,
                        feedbackCorrect = "Tertemiz! 90 ÷ 3 = 30 ve 6 ÷ 3 = 2 → 32.",
                        feedbackWrong = "96'yı 90 + 6 olarak ayır: 90 ÷ 3 = 30, 6 ÷ 3 = 2. Toplam 32.",
                    ),
                    CheckQuestion(
                        prompt = "408 ÷ 4 işleminin sonucu kaçtır?",
                        options = listOf("12", "102", "112", "120", "104"),
                        correctIndex = 1,
                        feedbackCorrect = "Harika dikkat! Ortadaki sıfırı atlamadın: 102 × 4 = 408.",
                        feedbackWrong = "400 ÷ 4 = 100 ve 8 ÷ 4 = 2 → toplam 102 (12 × 4 sadece 48 eder!).",
                    ),
                ),
            ),
            LessonChunk(
                id = "t2_c3",
                title = "Kalanlı Bölmenin Altın Kuralı",
                explanation = "Bu kural matematiğin en çok işe yarayan eşitliğidir: Bölünen = Bölen × Bölüm + Kalan. Ayrıca kalan her zaman bölen sayıdan KÜÇÜK olmalıdır (Kalan < Bölen). Kalan 0 ise 'kalansız / tam bölünüyor' deriz.",
                keyPoint = "A = B × C + K   ve mutlaka   0 ≤ K < B",
                visualType = VisualDiagramType.DIVISION_REMAINDER,
                checkQuestions = listOf(
                    CheckQuestion(
                        prompt = "Bir sayıyı 7'ye böldüğümüzde kalan EN FAZLA kaç olabilir?",
                        options = listOf("5", "6", "7", "8", "0"),
                        correctIndex = 1,
                        feedbackCorrect = "Mükemmel! Kalan her zaman bölenden küçük olduğu için en fazla 6 olur.",
                        feedbackWrong = "Eğer kalan 7 olsaydı bir kere daha bölünürdü! Bu yüzden en fazla 7 − 1 = 6 olur.",
                    ),
                    CheckQuestion(
                        prompt = "A sayısını 6'ya bölünce bölüm 5, kalan 4 oluyor. A kaçtır?",
                        options = listOf("29", "30", "34", "35", "26"),
                        correctIndex = 2,
                        feedbackCorrect = "Tam isabet! 6 × 5 + 4 = 30 + 4 = 34.",
                        feedbackWrong = "Formül: Bölünen = Bölen × Bölüm + Kalan = 6 × 5 + 4 = 34.",
                    ),
                ),
            ),
        ),
        workedExamples = listOf(
            WorkedExample(Difficulty.EASY, "Örnek 1: 11 ile Pratik Çarpma", "15 × 11 kaçtır?", listOf("15 × 10 = 150", "15 × 1 = 15", "150 + 15 = 165"), "165"),
            WorkedExample(Difficulty.EASY, "Örnek 2: 5 ile Pratik Çarpma", "24 × 5 kaçtır?", listOf("24'ü ikiye böl: 24 ÷ 2 = 12.", "Sonuna bir sıfır ekle: 120."), "120"),
            WorkedExample(Difficulty.EASY, "Örnek 3: Parçalayarak Bölme", "135 ÷ 5 işlemini yapalım.", listOf("135 = 100 + 35", "100 ÷ 5 = 20", "35 ÷ 5 = 7", "20 + 7 = 27"), "27"),
            WorkedExample(Difficulty.MEDIUM, "Örnek 4: Sıfır Atlamadan Bölme", "618 ÷ 6 kaçtır?", listOf("600 ÷ 6 = 100.", "18 ÷ 6 = 3.", "100 + 3 = 103. Sağlama: 103 × 6 = 618 ✓"), "103"),
            WorkedExample(Difficulty.MEDIUM, "Örnek 5: Bölüneni Bulma", "Bir doğal sayı 8'e bölündüğünde bölüm 11, kalan 5 oluyor. Bu sayı kaçtır?", listOf("A = B × C + K", "A = 8 × 11 + 5", "A = 88 + 5 = 93"), "93"),
            WorkedExample(Difficulty.MEDIUM, "Örnek 6: Kalanın Alabileceği Değerler", "A ÷ 6 işleminde kalan en çok kaç olur ve kaç farklı kalan vardır?", listOf("0 ≤ K < 6 olduğundan K ∈ {0, 1, 2, 3, 4, 5}.", "En büyük kalan 5'tir.", "Toplam 6 farklı kalan olabilir."), "En çok 5 (6 farklı)"),
            WorkedExample(Difficulty.KPSS, "Örnek 7: En Büyük Bölünen", "A sayısını 9'a böldüğümüzde bölüm 7 oluyor. A en fazla kaç olabilir?", listOf("A = 9 × 7 + K = 63 + K.", "A'nın en büyük olması için kalan K en büyük seçilmeli.", "K < 9 olduğundan K en fazla 8 olur.", "A = 63 + 8 = 71."), "71"),
            WorkedExample(Difficulty.KPSS, "Örnek 8: İki Aşamalı Kalanlı Bölme", "A'yı 5'e bölünce bölüm B, kalan 3'tür. B'yi 4'e bölünce bölüm 2, kalan 1'dir. A kaçtır?", listOf("Sondan başla: B = 4 × 2 + 1 = 9.", "Şimdi A'yı bul: A = 5 × B + 3.", "A = 5 × 9 + 3 = 45 + 3 = 48."), "48"),
        ),
        commonMistakes = listOf(
            CommonMistake("Kalanı Bölenle Eşit veya Büyük Seçmek", "8'e bölünce kalan 8 veya 9 olabilir sanmak", "8'e bölünce kalan en fazla 7 olabilir (0..7 arası)", "Kalan, bölen kadar olursa bir tane daha grup oluşurdu."),
            CommonMistake("Bölme İşleminde Sıfırı Unutmak", "408 ÷ 4 = 12 yazmak", "408 ÷ 4 = 102", "Sağlama yap: 12 × 4 = 48 (yanlış!), 102 × 4 = 408 (doğru!)."),
            CommonMistake("Kalanı Çarpmaya Eklemeyi Unutmak", "A = 6 × 4 + 3 için 24 demek", "Önce çarp, sonra kalanı ekle: 24 + 3 = 27", "Kalan, kutudan artan parçalardır; mutlaka toplama eklenir."),
            CommonMistake("1 ile Çarpmada Karışıklık", "12 × 0 = 12 demek", "12 × 0 = 0 ve 12 × 1 = 12", "Sıfır tane 12 demek hiç yok, yani 0 demektir."),
        ),
        summaryCard = SummaryCard(
            topicId = 2,
            title = "Çarpma & Kalanlı Bölme Özet",
            subtitle = "Pratik kısayollar ve altın kural",
            goldenRules = listOf(
                "5 ile çarp → ikiye böl, sıfır ekle (veya 10 ile çarp, ikiye böl).",
                "9 ile çarp → 10 ile çarp, sayının kendisini çıkar.",
                "11 ile çarp → 10 ile çarp, sayının kendisini ekle.",
                "Bölmede her zaman Bölüm × Bölen + Kalan ile sağlamayı kontrol et.",
                "Kalan asla negatif olamaz ve daima bölenden küçüktür.",
            ),
            formulas = listOf(
                "Bölünen" to "Bölen × Bölüm + Kalan",
                "Kalan Şartı" to "0 ≤ Kalan < Bölen",
                "En büyük Kalan" to "Bölen − 1",
                "a × 11" to "10a + a",
                "a × 9" to "10a − a",
            ),
            quickTip = "İki aşamalı bölme sorularında her zaman en sondaki bölmeden geriye doğru çöz!",
        ),
    )

    private fun topic3Lesson() = TopicLesson(
        topicId = 3,
        dailyLifeTitle = "Alışveriş Fişi Sırası",
        dailyLifeQuestion = "1 tane çay (10 TL) ve 2 tane simit (15 TL) aldın. Toplam 10 + 2 × 15 TL tuttu. Önce 10+2 mi yapılır, 2×15 mi?",
        dailyLifeHook = "Eğer önce 10+2=12 yapıp 15 ile çarpsaydın 180 TL öderdin! Oysa gerçekte 2 simit 30 TL, üstüne 10 TL çay = 40 TL!",
        dailyLifeAnswer = "Çarpma her zaman toplamadan önce yapılır: 10 + (2 × 15) = 10 + 30 = 40 TL. İşte işlem önceliği tam olarak budur!",
        chunks = listOf(
            LessonChunk(
                id = "t3_c1",
                title = "İşlem Önceliği Merdiveni",
                explanation = "Matematikte herkes aynı sonucu bulsun diye ortak bir sıra belirlenmiştir: 1) Parantez içi, 2) Çarpma ve Bölme, 3) Toplama ve Çıkarma. Aynı öncelikteki işlemler (örneğin hem çarpma hem bölme varsa) her zaman SOLDAN SAĞA yapılır!",
                keyPoint = "Sıra: Parantez → (× ve ÷) → (+ ve −)   |   Eşit güçte: Soldan sağa!",
                visualType = VisualDiagramType.ORDER_OF_OPERATIONS_LADDER,
                checkQuestions = listOf(
                    CheckQuestion(
                        prompt = "6 + 4 × 3 işleminin sonucu kaçtır?",
                        options = listOf("30", "18", "13", "24", "16"),
                        correctIndex = 1,
                        feedbackCorrect = "Harika! Önce 4 × 3 = 12, sonra 6 + 12 = 18.",
                        feedbackWrong = "Önce çarpma! 6 + 4 = 10 yaparsan yanlış olur. Doğrusu: 6 + 12 = 18.",
                    ),
                    CheckQuestion(
                        prompt = "24 ÷ 6 × 2 işleminin sonucu kaçtır?",
                        options = listOf("2", "4", "6", "8", "12"),
                        correctIndex = 3,
                        feedbackCorrect = "Müthiş! Bölme ve çarpma eşit güçte → soldan sağa: (24 ÷ 6) × 2 = 4 × 2 = 8.",
                        feedbackWrong = "Bölme ve çarpma eşit önceliklidir, bu yüzden SOLDAN SAĞA yapılır: 24 ÷ 6 = 4, sonra 4 × 2 = 8.",
                    ),
                ),
            ),
            LessonChunk(
                id = "t3_c2",
                title = "Parantezler ve İç İçe İşlemler",
                explanation = "Parantez 'Önce beni hallet!' diyen kırmızı çizgidir. İç içe parantez varsa en içeridekinden başla, her adımda bulduğun sayıyı yerine yazarak sadeleştir. Böylece hiç karışmaz!",
                keyPoint = "İç içe parantez: En içten dışa doğru katman katman aç.",
                visualType = VisualDiagramType.NESTED_PARENTHESES,
                checkQuestions = listOf(
                    CheckQuestion(
                        prompt = "(6 + 4) × 3 işleminin sonucu kaçtır?",
                        options = listOf("18", "24", "30", "32", "13"),
                        correctIndex = 2,
                        feedbackCorrect = "Aferin! Parantez olduğu için önce 6 + 4 = 10, sonra 10 × 3 = 30.",
                        feedbackWrong = "Bu kez parantez var! Önce parantez içi: 10, sonra 10 × 3 = 30.",
                    ),
                ),
            ),
            LessonChunk(
                id = "t3_c3",
                title = "İfadeyi Odalara Bölme Tekniği",
                explanation = "Uzun bir işlem gördüğünde korkma! Her + ve − işareti bir duvar gibidir. Çarpma ve bölmeleri duvarların içinde ayrı ayrı çöz, sonunda elinde sadece basit toplama-çıkarma kalır.",
                keyPoint = "Uzun işlem = Oda 1  +  Oda 2  −  Oda 3",
                visualType = VisualDiagramType.BALANCE_CHECK_SCALE,
                checkQuestions = listOf(
                    CheckQuestion(
                        prompt = "18 ÷ 3 + 4 × 5 − 2 işlemini odalara bölünce sonuç kaç olur?",
                        options = listOf("22", "24", "26", "48", "18"),
                        correctIndex = 1,
                        feedbackCorrect = "Süper! (6) + (20) − (2) = 24.",
                        feedbackWrong = "Odalar: 18÷3 = 6 ve 4×5 = 20. Birleştir: 6 + 20 − 2 = 24.",
                    ),
                ),
            ),
        ),
        workedExamples = listOf(
            WorkedExample(Difficulty.EASY, "Örnek 1: Çarpma ve Toplama", "15 + 3 × 6 kaçtır?", listOf("Önce çarpma: 3 × 6 = 18", "Sonra toplama: 15 + 18 = 33"), "33"),
            WorkedExample(Difficulty.EASY, "Örnek 2: Bölme ve Çıkarma", "20 − 12 ÷ 4 kaçtır?", listOf("Önce bölme: 12 ÷ 4 = 3", "Sonra çıkarma: 20 − 3 = 17"), "17"),
            WorkedExample(Difficulty.EASY, "Örnek 3: Parantez Farkı", "(15 + 5) ÷ 4 kaçtır?", listOf("Parantez içi: 15 + 5 = 20", "Bölme: 20 ÷ 4 = 5"), "5"),
            WorkedExample(Difficulty.MEDIUM, "Örnek 4: Soldan Sağa Kuralı", "18 − 7 + 4 işlemini çözelim.", listOf("Çıkarma ve toplama eşit güçtedir.", "Soldan sağa git: 18 − 7 = 11.", "11 + 4 = 15."), "15"),
            WorkedExample(Difficulty.MEDIUM, "Örnek 5: Bölme ve Çarpma Birlikte", "30 ÷ 5 × 3 kaçtır?", listOf("Bölme ve çarpma eşit güçtedir, soldan sağa çöz.", "30 ÷ 5 = 6.", "6 × 3 = 18."), "18"),
            WorkedExample(Difficulty.MEDIUM, "Örnek 6: Köşeli Parantez", "2 × [10 − (3 + 2)] kaçtır?", listOf("En iç parantez: 3 + 2 = 5.", "Köşeli parantez: 10 − 5 = 5.", "Dışarıdaki çarpma: 2 × 5 = 10."), "10"),
            WorkedExample(Difficulty.KPSS, "Örnek 7: İki Yanda İşlem", "36 ÷ (4 + 2) + 5 × (8 − 5) kaçtır?", listOf("Parantezler: 4+2=6 ve 8−5=3.", "Bölme ve çarpma: 36÷6=6 ve 5×3=15.", "Toplama: 6 + 15 = 21."), "21"),
            WorkedExample(Difficulty.KPSS, "Örnek 8: Kutu İçine İşaret Koyma", "4 □ 3 □ 2 = 10 eşitliğinde boş kutulara hangi işaretler gelmelidir?", listOf("Deneyelim: 4 + 3 × 2 = 4 + 6 = 10 ✓", "Kontrol: Önce 3 × 2 = 6 yapılır, sonra 4 eklenir."), "+ ve ×"),
        ),
        commonMistakes = listOf(
            CommonMistake("Soldan Sağa Dümdüz Hesaplamak", "2 + 5 × 4 = 7 × 4 = 28 demek", "2 + 20 = 22", "Çarpma/bölme varsa toplama/çıkarmaya hemen dokunma!"),
            CommonMistake("Çıkarma Sonrası Toplamayı Önce Yapmak", "10 − 3 + 2 için 10 − 5 = 5 demek", "(10 − 3) + 2 = 7 + 2 = 9", "Toplama ve çıkarma eşit güçtedir; soldan sağa yapılır!"),
            CommonMistake("Çarpmayı Bölmeden Önce Yapmak", "12 ÷ 3 × 2 için 12 ÷ 6 = 2 demek", "(12 ÷ 3) × 2 = 4 × 2 = 8", "Bölme ve çarpma da eşit güçtedir; soldan sağa yapılır!"),
            CommonMistake("Parantezin Dışındaki Sayıyla Erken Çarpmak", "3 × (2 + 4) için 3 × 2 + 4 = 10 demek", "3 × 6 = 18", "Parantezin tamamını bitirmeden dışarıdaki sayıyla işleme girme."),
        ),
        summaryCard = SummaryCard(
            topicId = 3,
            title = "İşlem Önceliği Özet Kartı",
            subtitle = "Tek hata bile yaptırmayan sıra",
            goldenRules = listOf(
                "1. Adım: Her zaman en içteki parantez içi.",
                "2. Adım: Çarpma (×) ve Bölme (÷) — soldan sağa.",
                "3. Adım: Toplama (+) ve Çıkarma (−) — soldan sağa.",
                "Uzun ifadelerde + ve − işaretlerinden odalara ayır.",
                "Her satırda tek bir adım yap ve kalanı aynen yaz.",
            ),
            formulas = listOf(
                "a + b × c" to "a + (b × c)",
                "a ÷ b × c" to "(a ÷ b) × c",
                "a − b + c" to "(a − b) + c",
                "k × (a + b)" to "önce a + b, sonra × k",
            ),
            quickTip = "Soruyu görür görmez × ve ÷ işaretlerinin etrafına hafifçe yuvarlak/parantez çiz!",
        ),
    )

    private fun topic4Lesson() = TopicLesson(
        topicId = 4,
        dailyLifeTitle = "Kışın Termometre ve Bakiye",
        dailyLifeQuestion = "Hava gece −4°C idi. Sabah güneş çıktı ve sıcaklık 7°C yükseldi. Şimdi hava kaç derece?",
        dailyLifeHook = "Negatif sayılar korkulacak şeyler değil: '−' sadece borç, sıfırın altı veya geri adım demektir!",
        dailyLifeAnswer = "−4'ten sağa 7 adım git: −4 → 0 (4 adım) ve 0 → +3 (3 adım daha). Cevap: +3°C!",
        chunks = listOf(
            LessonChunk(
                id = "t4_c1",
                title = "Borç-Alacak ve Sayı Doğrusu",
                explanation = "Artı (+) parayı veya sağa gitmeyi, eksi (−) borcu veya sola gitmeyi gösterir. (−5) + (+8) demek '5 TL borcum vardı, 8 TL kazandım' → 3 TL artıdayım (+3)! İki eksi yan yana gelirse −(−a) = +a olur ('borcumu sildiler = kazandım!').",
                keyPoint = "+(+) = +   |   −(−) = +   |   +(−) = −   |   −(+) = −",
                visualType = VisualDiagramType.NUMBER_LINE_NEGATIVE,
                checkQuestions = listOf(
                    CheckQuestion(
                        prompt = "(−6) + (−4) işleminin sonucu kaçtır?",
                        options = listOf("−10", "−2", "2", "10", "−24"),
                        correctIndex = 0,
                        feedbackCorrect = "Harika! 6 TL borç üstüne 4 TL daha borç = 10 TL borç (−10).",
                        feedbackWrong = "İkisi de borç (aynı işaretli). Sayıları topla ve eksiyi koru: −10.",
                    ),
                    CheckQuestion(
                        prompt = "5 − (−3) işleminin sonucu kaçtır?",
                        options = listOf("2", "−2", "8", "−8", "−15"),
                        correctIndex = 2,
                        feedbackCorrect = "Tam isabet! Yan yana iki eksi artı olur: 5 + 3 = 8.",
                        feedbackWrong = "−(−3) demek +3 demektir. Bu yüzden 5 + 3 = 8 olur.",
                    ),
                ),
            ),
            LessonChunk(
                id = "t4_c2",
                title = "Çarpma ve Bölmede İşaret Kuralları",
                explanation = "Aynı işaretli iki sayıyı çarparsan veya bölersen sonuç daima POZİTİF (+), zıt işaretli iki sayıyı çarparsan veya bölersen sonuç daima NEGATİF (−) olur. Çoklu çarpımda eksi sayısını say: çift adet eksi = +, tek adet eksi = −!",
                keyPoint = "(+)×(+) = +   |   (−)×(−) = +   |   (+)×(−) = −   |   (−)×(+) = −",
                visualType = VisualDiagramType.SIGN_RULES_GRID,
                checkQuestions = listOf(
                    CheckQuestion(
                        prompt = "(−4) × (−5) kaçtır?",
                        options = listOf("−20", "20", "−9", "9", "−1"),
                        correctIndex = 1,
                        feedbackCorrect = "Süper! İki eksi aynı işaretli → sonuç +20.",
                        feedbackWrong = "Aynı işaretlerin çarpımı pozitiftir: (−)×(−) = +, yani +20.",
                    ),
                    CheckQuestion(
                        prompt = "(−24) ÷ (+6) kaçtır?",
                        options = listOf("4", "−4", "−18", "18", "−6"),
                        correctIndex = 1,
                        feedbackCorrect = "Aferin! Zıt işaretlerin bölümü negatif: −4.",
                        feedbackWrong = "Biri eksi biri artı (zıt işaret) olduğu için sonuç negatiftir: −4.",
                    ),
                ),
            ),
            LessonChunk(
                id = "t4_c3",
                title = "Negatif Sayılarla İşlem Önceliği",
                explanation = "Negatif sayılarla karma işlem yaparken iki altın adımı birleştir: önce çarpma/bölme ve işaretini bul, sonra parantezleri sadeleştirerek toplama/çıkarma yap. Örnek: −4 − (−2) × 5 → önce (−2)×5 = −10, sonra −4 − (−10) = −4 + 10 = 6!",
                keyPoint = "Adım 1: × ve ÷ işaretiyle birlikte  |  Adım 2: + ve − sadeleştir",
                visualType = VisualDiagramType.ORDER_OF_OPERATIONS_LADDER,
                checkQuestions = listOf(
                    CheckQuestion(
                        prompt = "(−3) + (−2) × 4 işleminin sonucu kaçtır?",
                        options = listOf("−20", "−11", "5", "11", "−5"),
                        correctIndex = 1,
                        feedbackCorrect = "Çok güzel! (−2) × 4 = −8, sonra (−3) + (−8) = −11.",
                        feedbackWrong = "Önce çarpma: (−2) × 4 = −8. Sonra −3 − 8 = −11.",
                    ),
                ),
            ),
        ),
        workedExamples = listOf(
            WorkedExample(Difficulty.EASY, "Örnek 1: Aynı İşaretli Toplama", "(−7) + (−8) kaçtır?", listOf("7 borç + 8 borç = 15 borç.", "Sonuç: −15."), "−15"),
            WorkedExample(Difficulty.EASY, "Örnek 2: Zıt İşaretli Toplama", "(−12) + 5 kaçtır?", listOf("Büyükten küçüğü çıkar: 12 − 5 = 7.", "Büyük olanın (12'nin) işaretini al: −7."), "−7"),
            WorkedExample(Difficulty.EASY, "Örnek 3: İki Negatifi Çarpma", "(−6) × (−4) kaçtır?", listOf("İki eksi aynı işaretli → sonuç pozitif (+).", "6 × 4 = 24 → cevap +24."), "24"),
            WorkedExample(Difficulty.MEDIUM, "Örnek 4: Çift Eksi", "4 − (−6) + (−3) kaçtır?", listOf("−(−6) = +6 ve +(−3) = −3.", "İfade: 4 + 6 − 3 = 10 − 3 = 7."), "7"),
            WorkedExample(Difficulty.MEDIUM, "Örnek 5: Üç Çarpanlı İşaret", "(−3) × (−2) × (−5) kaçtır?", listOf("3 tane eksi var (tek sayı) ⇒ sonuç negatif (−).", "Sayıları çarp: 3 × 2 × 5 = 30.", "Sonuç: −30."), "−30"),
            WorkedExample(Difficulty.MEDIUM, "Örnek 6: Günlük Hayat (Asansör)", "−2. kattaki asansör 6 kat yukarı çıkıp 3 kat aşağı inerse kaçıncı kata gelir?", listOf("−2 + 6 = +4. kat.", "4 − 3 = +1. kat."), "1. kat"),
            WorkedExample(Difficulty.KPSS, "Örnek 7: İşlem Önceliği + Negatif", "−4 − (−2) × 5 kaçtır?", listOf("Önce çarpma: (−2) × 5 = −10.", "İfade: −4 − (−10).", "−(−10) = +10 ⇒ −4 + 10 = 6."), "6"),
            WorkedExample(Difficulty.KPSS, "Örnek 8: Karma Bölme ve Toplama", "(−18) ÷ (−3) + (−4) × 2 kaçtır?", listOf("Bölme: (−18) ÷ (−3) = +6.", "Çarpma: (−4) × 2 = −8.", "Toplama: 6 + (−8) = −2."), "−2"),
        ),
        commonMistakes = listOf(
            CommonMistake("(−5) + (−3) = +8 Yazmak", "Toplamada da 'eksi eksi artı yapar' demek", "(−5) + (−3) = −8", "'Eksi eksi artı' kuralı sadece çarpma, bölme veya yan yana −(−) olduğunda geçerlidir!"),
            CommonMistake("Zıt İşarette Yanlış İşaret Vermek", "−10 + 4 = +6 yazmak", "−10 + 4 = −6", "10 TL borçtan 4 TL ödersen hâlâ 6 TL borcun kalır."),
            CommonMistake("İşaret Değiştirmede Acele Etmek", "6 − (−2) = 4 demek", "6 − (−2) = 6 + 2 = 8", "Yan yana iki eksi gördüğünde kocaman bir + çiz!"),
            CommonMistake("Tek Sayıda Eksi Çarpımını Artı Yapmak", "(−1)×(−1)×(−1) = +1 demek", "Sonuç −1 (3 tane eksi = tek)", "Çift sayıda eksi (+), tek sayıda eksi (−) verir."),
        ),
        summaryCard = SummaryCard(
            topicId = 4,
            title = "Negatif Sayılar Özet Kartı",
            subtitle = "Borç-alacak ve işaret pusulası",
            goldenRules = listOf(
                "Toplamada: Aynı işaretli ise topla, ortak işareti koy.",
                "Toplamada: Zıt işaretli ise çıkar, mutlakça büyük olanın işaretini koy.",
                "Yan yana iki eksi (−(−)) her zaman + olur.",
                "Çarpma/bölmede: Aynı işaretler (+), zıt işaretler (−) verir.",
                "Çoklu çarpımda çift adet eksi (+), tek adet eksi (−) verir.",
            ),
            formulas = listOf(
                "−(−a)" to "+a",
                "(−a) × (−b)" to "+(a × b)",
                "(−a) × (+b)" to "−(a × b)",
                "(−a) ÷ (−b)" to "+(a ÷ b)",
                "−a − b" to "−(a + b)",
            ),
            quickTip = "Toplama yaparken para/borç düşün, çarpma-bölme yaparken 'aynıysa +, farklıysa −' de!",
        ),
    )
}
