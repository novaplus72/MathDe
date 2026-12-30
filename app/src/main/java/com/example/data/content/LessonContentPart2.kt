package com.example.data.content

import com.example.model.CheckQuestion
import com.example.model.CommonMistake
import com.example.model.Difficulty
import com.example.model.LessonChunk
import com.example.model.SummaryCard
import com.example.model.TopicLesson
import com.example.model.VisualDiagramType
import com.example.model.WorkedExample

object LessonContentPart2 {
    fun topic5Lesson() = TopicLesson(
        topicId = 5,
        dailyLifeTitle = "Otobüs Seferleri Ne Zaman Çakışır?",
        dailyLifeQuestion = "Duraktan 1. hat 12 dakikada bir, 2. hat 18 dakikada bir kalkıyor. İkisi saat 08:00'de birlikte kalktıysa tekrar ne zaman birlikte kalkarlar?",
        dailyLifeHook = "Ortak kat (EKOK) mantığını bilirsen bu tip soruları tek bir merdiven çizgisiyle saniyeler içinde çözersin!",
        dailyLifeAnswer = "12 ve 18'in en küçük ortak katı (EKOK) = 36 dakikadır. Yani saat 08:36'da tekrar birlikte kalkarlar!",
        chunks = listOf(
            LessonChunk(
                id = "t5_c1",
                title = "Tek-Çift ve Ardışık Sayılar",
                explanation = "Son rakamı 0, 2, 4, 6, 8 olanlar çift; 1, 3, 5, 7, 9 olanlar tektir. Tek-çift sorularında en rahat taktik: tek sayı yerine 1, çift sayı yerine 2 koyup sonucu kontrol etmektir! Ardışık sayıların toplamında ise ortanca sayı ile terim sayısını çarparız.",
                keyPoint = "Toplam = ((Son + İlk) ÷ 2) × Terim Sayısı   |   1 + 2 + … + n = n(n+1) ÷ 2",
                visualType = VisualDiagramType.PARITY_RULES_VISUAL,
                checkQuestions = listOf(
                    CheckQuestion(
                        prompt = "a tek ve b çift sayı ise aşağıdakilerden hangisi kesinlikle TEKTİR?",
                        options = listOf("a × b", "a + b", "2a + b", "a + a", "b − b"),
                        correctIndex = 1,
                        feedbackCorrect = "Harika! Tek + Çift = Tek (örnek: 1 + 2 = 3).",
                        feedbackWrong = "Değer vererek dene: a = 1, b = 2. 1 + 2 = 3 tektir!",
                    ),
                    CheckQuestion(
                        prompt = "1 + 2 + 3 + … + 10 toplamı kaçtır?",
                        options = listOf("45", "50", "55", "60", "65"),
                        correctIndex = 2,
                        feedbackCorrect = "Süper! 10 × 11 ÷ 2 = 55.",
                        feedbackWrong = "Formülümüz: n(n+1) ÷ 2 = 10 × 11 ÷ 2 = 55.",
                    ),
                ),
            ),
            LessonChunk(
                id = "t5_c2",
                title = "Bölünebilme Kuralları",
                explanation = "Büyük bir sayıyı uzun uzun bölmeden kalanı bulabiliriz! 3 ve 9 için rakamlar toplamına; 4 için son iki basamağa; 5 ve 10 için sadece son basamağa; 11 için ise sağdan başlayarak +, −, +, − işaretleriyle toplama bakarız.",
                keyPoint = "6'ya bölünme = hem 2'ye hem 3'e bölünme.  12'ye = hem 3'e hem 4'e.",
                visualType = VisualDiagramType.DIVISIBILITY_TRICKS_CHART,
                checkQuestions = listOf(
                    CheckQuestion(
                        prompt = "42a sayısı 3 ile tam bölünebiliyorsa a'nın alabileceği en büyük rakam kaçtır?",
                        options = listOf("6", "7", "8", "9", "5"),
                        correctIndex = 3,
                        feedbackCorrect = "Tam isabet! 4 + 2 + 9 = 15, 3'ün katıdır.",
                        feedbackWrong = "4 + 2 = 6. Üstüne 9 eklersen 15 olur (3'ün katı).",
                    ),
                    CheckQuestion(
                        prompt = "537 sayısının 9 ile bölümünden kalan kaçtır?",
                        options = listOf("3", "4", "5", "6", "7"),
                        correctIndex = 3,
                        feedbackCorrect = "Aferin! 5 + 3 + 7 = 15 → 15'i 9'a böl, kalan 6.",
                        feedbackWrong = "Rakamları topla: 5 + 3 + 7 = 15. 15 − 9 = 6.",
                    ),
                ),
            ),
            LessonChunk(
                id = "t5_c3",
                title = "Asal Çarpanlar, EBOB ve EKOK",
                explanation = "Yalnızca 1'e ve kendisine bölünen 1'den büyük sayılara asal sayı denir: 2, 3, 5, 7, 11, 13… (en küçük ve tek çift asal 2'dir!). Büyük parçaları eşit küçük parçalara ayırırken EBOB, küçük parçaları birleştirip aynı anda denk getirirken EKOK kullanılır.",
                keyPoint = "Bütünden parçaya → EBOB  |  Parçadan bütüne / nöbet-sefer → EKOK  |  a × b = EBOB × EKOK",
                visualType = VisualDiagramType.EBOB_EKOK_LADDER,
                checkQuestions = listOf(
                    CheckQuestion(
                        prompt = "Aşağıdakilerden hangisi asal sayı DEĞİLDİR?",
                        options = listOf("2", "7", "11", "15", "19"),
                        correctIndex = 3,
                        feedbackCorrect = "Doğru! 15 = 3 × 5 olduğu için asal değildir.",
                        feedbackWrong = "15 sayısı 3'e ve 5'e bölünür, bu yüzden asal değildir.",
                    ),
                    CheckQuestion(
                        prompt = "12 ve 18 sayılarının EBOB'u kaçtır?",
                        options = listOf("2", "3", "4", "6", "9"),
                        correctIndex = 3,
                        feedbackCorrect = "Harika! Her ikisini de bölen en büyük sayı 6'dır.",
                        feedbackWrong = "12'nin bölenleri: 1,2,3,4,6,12. 18'in: 1,2,3,6,9,18. En büyüğü 6!",
                    ),
                ),
            ),
        ),
        workedExamples = listOf(
            WorkedExample(Difficulty.EASY, "Örnek 1: Tek-Çift Kontrolü", "x tek sayı ise 3x + 5 tek midir, çift midir?", listOf("x yerine 1 koy.", "3 × 1 + 5 = 8.", "8 çifttir."), "Çift"),
            WorkedExample(Difficulty.EASY, "Örnek 2: Ardışık Toplam", "Ardışık 3 tek sayının toplamı 57 ise ortanca sayı kaçtır?", listOf("Toplam ÷ terim sayısı = ortanca sayı.", "57 ÷ 3 = 19."), "19"),
            WorkedExample(Difficulty.EASY, "Örnek 3: 4 ile Bölünebilme", "3.428 sayısı 4'e tam bölünür mü?", listOf("Sadece son iki rakama bak: 28.", "28 ÷ 4 = 7 (tam bölünür)."), "Evet, tam bölünür"),
            WorkedExample(Difficulty.MEDIUM, "Örnek 4: Terim Sayısı", "7, 10, 13, …, 40 dizisinde kaç terim vardır?", listOf("Terim sayısı = (Son − İlk) ÷ Artış + 1.", "(40 − 7) ÷ 3 + 1 = 33 ÷ 3 + 1 = 12."), "12"),
            WorkedExample(Difficulty.MEDIUM, "Örnek 5: 15 ile Bölünebilme", "4a5 sayısı 15'e tam bölünüyorsa a en küçük kaç olur?", listOf("15 = 3 × 5. Son basamak 5 olduğu için 5'e zaten bölünür.", "3'e bölünmesi için 4 + a + 5 = 9 + a üç'ün katı olmalı.", "En küçük rakam a = 0'dır."), "0"),
            WorkedExample(Difficulty.MEDIUM, "Örnek 6: EBOB Paylaştırma", "24 L ve 36 L zeytinyağı hiç artmadan eşit hacimli en büyük bidonlara doldurulacak. Bidon hacmi kaç L olur?", listOf("En büyük eşit hacim = EBOB(24, 36).", "24 = 12 × 2, 36 = 12 × 3 ⇒ EBOB = 12."), "12 L"),
            WorkedExample(Difficulty.KPSS, "Örnek 7: EKOK Nöbet", "İki hemşire 6 ve 8 günde bir nöbet tutuyor. Birlikte tuttuktan en az kaç gün sonra yine birlikte tutarlar?", listOf("EKOK(6, 8) hesaplanır.", "6 = 2 × 3, 8 = 2³ ⇒ EKOK = 2³ × 3 = 24 gün."), "24 gün"),
            WorkedExample(Difficulty.KPSS, "Örnek 8: EBOB × EKOK Bağıntısı", "EBOB(a, b) = 5 ve EKOK(a, b) = 60. Sayılardan biri 15 ise diğeri kaçtır?", listOf("a × b = EBOB × EKOK kuralını kullan.", "15 × b = 5 × 60 = 300.", "b = 300 ÷ 15 = 20."), "20"),
        ),
        commonMistakes = listOf(
            CommonMistake("1'i Asal Saymak", "1 asal sayıdır demek", "En küçük asal sayı 2'dir", "Asal sayının tam olarak iki pozitif böleni (1 ve kendisi) olmalıdır."),
            CommonMistake("9 ile Bölünmede Son Rakama Bakmak", "Son rakam 9 ise bölünür sanmak", "Rakamlar toplamı 9'un katı olmalı", "Örneğin 19 bölünmez ama 18 (1+8=9) tam bölünür."),
            CommonMistake("EBOB ve EKOK'u Karıştırmak", "Sefer çakışmasında EBOB almak", "Birlikte denk gelme = EKOK, eşit bölme = EBOB", "Sonuç büyük olmalıysa EKOK, küçük olmalıysa EBOB düşün."),
        ),
        summaryCard = SummaryCard(
            topicId = 5,
            title = "Sayı Teorisi Özet Kartı",
            subtitle = "Tek bakışta tüm kurallar",
            goldenRules = listOf(
                "Tek-çiftte değer ver: Tek = 1, Çift = 2.",
                "En küçük ve tek çift asal sayı 2'dir (1 asal değil!).",
                "Ardışık toplamda önce ortancayı bul: Toplam ÷ Adet.",
                "Eşit bölme = EBOB, aynı anda denk gelme = EKOK.",
            ),
            formulas = listOf(
                "1 + 2 + … + n" to "n × (n + 1) ÷ 2",
                "Terim Sayısı" to "(Son − İlk) ÷ Artış + 1",
                "a × b" to "EBOB(a,b) × EKOK(a,b)",
                "3 ve 9 Kuralı" to "Rakamlar toplamı",
            ),
            quickTip = "İki sayıyı aynı anda çarpanlara ayırırken yıldız koyduğun ortak bölenler EBOB'u verir.",
        ),
    )

    fun topic6Lesson() = TopicLesson(
        topicId = 6,
        dailyLifeTitle = "Pizzayı Adil Paylaşmak",
        dailyLifeQuestion = "Bir pizzanın 1/2'sini Ali, 1/3'ünü Ayşe yedi. Geriye pizzanın kaçta kaçı kaldı?",
        dailyLifeHook = "Paydaları eşit olmayan parçalar farklı boyuttadır; onları aynı boyuta getirirsek toplamak çocuk oyuncağı!",
        dailyLifeAnswer = "1/2 = 3/6 ve 1/3 = 2/6. Toplam yenilen = 5/6. Geriye 1 − 5/6 = 1/6 pizza kaldı!",
        chunks = listOf(
            LessonChunk(
                id = "t6_c1",
                title = "Denk Kesirler ve Sadeleştirme",
                explanation = "Bir bütünün yarısı 1/2 de olsa, 2/4 de olsa, 5/10 da olsa aynı miktardır! Pay ve paydayı aynı sayıyla çarpmaya 'genişletme', bölmeye 'sadeleştirme' deriz. Payı paydasından küçük olana basit, büyük/eşit olana bileşik kesir denir.",
                keyPoint = "En sade hal: Pay ve paydanın 1 dışında ortak böleni kalmadığı haldir.",
                visualType = VisualDiagramType.FRACTION_BARS,
                checkQuestions = listOf(
                    CheckQuestion(
                        prompt = "12/18 kesrinin en sade hali aşağıdakilerden hangisidir?",
                        options = listOf("6/9", "4/6", "2/3", "3/4", "1/3"),
                        correctIndex = 2,
                        feedbackCorrect = "Süper! Hem 12'yi hem 18'i 6'ya bölerek 2/3 bulduk.",
                        feedbackWrong = "En büyük ortak bölen 6'dır: 12÷6 = 2, 18÷6 = 3 → 2/3.",
                    ),
                    CheckQuestion(
                        prompt = "2 tam 3/4 sayısı bileşik kesir olarak hangisine eşittir?",
                        options = listOf("9/4", "10/4", "11/4", "12/4", "7/4"),
                        correctIndex = 2,
                        feedbackCorrect = "Tam isabet! (2 × 4 + 3) / 4 = 11/4.",
                        feedbackWrong = "Tam kısmı payda ile çarpıp payı ekle: (2 × 4) + 3 = 11 → 11/4.",
                    ),
                ),
            ),
            LessonChunk(
                id = "t6_c2",
                title = "Kesirlerle Dört İşlem",
                explanation = "Toplama ve çıkarmada paydalar mutlaka eşitlenir, sonra sadece paylar işlem görür. Çarpmada ise payda eşitlemeye GEREK YOKTUR; pay payla, payda paydayla çarpılır. Bölmede birinciyi aynen yaz, ikinciyi ters çevirip çarp!",
                keyPoint = "Çarpmadan önce çapraz sadeleştirme yaparsan sayılar çok küçülür!",
                visualType = VisualDiagramType.FRACTION_OPERATIONS,
                checkQuestions = listOf(
                    CheckQuestion(
                        prompt = "1/3 + 1/6 işleminin sonucu kaçtır?",
                        options = listOf("2/9", "1/2", "2/3", "1/9", "5/6"),
                        correctIndex = 1,
                        feedbackCorrect = "Harika! 1/3 = 2/6. 2/6 + 1/6 = 3/6 = 1/2.",
                        feedbackWrong = "Paydaları toplayamayız! 1/3'ü 2 ile genişlet: 2/6 + 1/6 = 3/6 = 1/2.",
                    ),
                    CheckQuestion(
                        prompt = "2/5 ÷ 4/5 işleminin sonucu kaçtır?",
                        options = listOf("8/25", "1/2", "2", "1/5", "4/5"),
                        correctIndex = 1,
                        feedbackCorrect = "Süper! 2/5 × 5/4 = 2/4 = 1/2.",
                        feedbackWrong = "İkinciyi ters çevirip çarp: 2/5 × 5/4. 5'ler gider → 2/4 = 1/2.",
                    ),
                ),
            ),
            LessonChunk(
                id = "t6_c3",
                title = "Merdivenli Kesirler",
                explanation = "İç içe kesirlerde panik yapma! Aynı iç içe parantezler gibi en alt basamaktan başla. Bir sayının altında tek bir kesir varsa yukarı takla attırıp çarp.",
                keyPoint = "Merdivende en alttan yukarı doğru adım adım ilerle.",
                visualType = VisualDiagramType.NESTED_PARENTHESES,
                checkQuestions = listOf(
                    CheckQuestion(
                        prompt = "1 + 1/(1 + 1) işleminin sonucu kaçtır?",
                        options = listOf("1", "3/2", "2", "5/2", "1/2"),
                        correctIndex = 1,
                        feedbackCorrect = "Aferin! Alt kısım 1 + 1 = 2 → 1 + 1/2 = 3/2.",
                        feedbackWrong = "Önce en alt: 1 + 1 = 2. Sonra 1 + 1/2 = 3/2.",
                    ),
                    CheckQuestion(
                        prompt = "4 ÷ (1/2) işleminin sonucu kaçtır?",
                        options = listOf("2", "4", "6", "8", "1/2"),
                        correctIndex = 3,
                        feedbackCorrect = "Harikasın! 4'ün içinde 8 tane yarım vardır: 4 × 2 = 8.",
                        feedbackWrong = "İkinci kesri ters çevirip çarp: 4 × (2/1) = 8.",
                    ),
                ),
            ),
        ),
        workedExamples = listOf(
            WorkedExample(Difficulty.EASY, "Örnek 1: Toplama", "2/5 + 1/5 kaçtır?", listOf("Paydalar eşit (5).", "Payları topla: 2 + 1 = 3.", "Sonuç: 3/5."), "3/5"),
            WorkedExample(Difficulty.EASY, "Örnek 2: Çarpma", "3/4 × 2/9 işlemini sadeleştirerek bul.", listOf("3 ve 9'u 3'e böl: 1 ve 3.", "2 ve 4'ü 2'ye böl: 1 ve 2.", "(1×1)/(2×3) = 1/6."), "1/6"),
            WorkedExample(Difficulty.EASY, "Örnek 3: Bütünden Çıkarma", "1 − 3/8 işleminin sonucu nedir?", listOf("1 yerine 8/8 yaz.", "8/8 − 3/8 = 5/8."), "5/8"),
            WorkedExample(Difficulty.MEDIUM, "Örnek 4: Farklı Payda", "3/4 − 1/6 kaçtır?", listOf("EKOK(4, 6) = 12.", "9/12 − 2/12 = 7/12."), "7/12"),
            WorkedExample(Difficulty.MEDIUM, "Örnek 5: Sayının Kesri", "60'ın 2/5'i kaçtır?", listOf("Önce 60'ı 5'e böl = 12.", "Sonra 2 ile çarp: 12 × 2 = 24."), "24"),
            WorkedExample(Difficulty.MEDIUM, "Örnek 6: Kesir Sıralama", "2/3 ve 3/5 kesirlerinden hangisi büyüktür?", listOf("Paydaları 15'te eşitle: 10/15 ve 9/15.", "10/15 > 9/15 olduğundan 2/3 büyüktür."), "2/3"),
            WorkedExample(Difficulty.KPSS, "Örnek 7: Kalanın Kesri", "Bir paranın önce 1/3'ü, kalanın 1/2'si harcanırsa geriye 40 TL kalıyor. Başta kaç TL vardı?", listOf("1/3 harcandı → 2/3 kaldı.", "Kalanın yarısı harcandı → (2/3) × (1/2) = 1/3 kaldı.", "1/3 = 40 TL ise tamamı 40 × 3 = 120 TL."), "120 TL"),
            WorkedExample(Difficulty.KPSS, "Örnek 8: Merdivenli Kesir", "2 + 3/(1 + 1/2) sonucu kaçtır?", listOf("Alt kısım: 1 + 1/2 = 3/2.", "3 ÷ (3/2) = 3 × (2/3) = 2.", "2 + 2 = 4."), "4"),
        ),
        commonMistakes = listOf(
            CommonMistake("Paydaları da Toplamak", "1/2 + 1/3 = 2/5 yazmak", "Payda eşitlenir: 3/6 + 2/6 = 5/6", "Payda parçanın adını (boyutunu) gösterir, toplanmaz!"),
            CommonMistake("Bölmede İlkini Ters Çevirmek", "a/b ÷ c/d = b/a × c/d yapmak", "Birinci aynen kalır, İKİNCİ ters çevrilir", "Sadece bölme işaretinden hemen sonraki kesir ters çevrilir."),
            CommonMistake("Sadeleştirirken Birini Unutmak", "6/8 = 3/8 yazmak", "Hem pay hem payda aynı sayıya bölünür: 3/4", "Üstü böldüysen altı da mutlaka aynı sayıya böl."),
        ),
        summaryCard = SummaryCard(
            topicId = 6,
            title = "Kesirler Özet Kartı",
            subtitle = "Tek bakışta tüm kurallar",
            goldenRules = listOf(
                "Toplama/çıkarmada önce payda eşitle, sadece payları topla/çıkar.",
                "Çarpmada önce çapraz sadeleştir, sonra düz çarp.",
                "Bölmede: ilkini koru, ikinciyi ters çevir, çarp.",
                "Merdivenli kesirlerde daima en alttan yukarı çık.",
            ),
            formulas = listOf(
                "a/b + c/d" to "(ad + bc) / bd",
                "a/b × c/d" to "(a × c) / (b × d)",
                "a/b ÷ c/d" to "(a/b) × (d/c)",
                "Tam Sayılı" to "t a/b = (t·b + a) / b",
            ),
            quickTip = "İki kesri hızlı karşılaştırmak için çapraz çarpım yapabilirsin: a/b ? c/d için ad ? bc.",
        ),
    )

    fun topic7Lesson() = TopicLesson(
        topicId = 7,
        dailyLifeTitle = "Akaryakıt ve Fiş Hesabı",
        dailyLifeQuestion = "Litresi 42,50 TL olan benzinden 4 litre alırsan kaç TL ödersin?",
        dailyLifeHook = "Virgülü görmezden gelip normal çarp, sonra virgülü yerine koy — işte bu kadar basit!",
        dailyLifeAnswer = "425 × 4 = 1700. Bir virgül basamağı olduğu için 170,0 TL ödersin!",
        chunks = listOf(
            LessonChunk(
                id = "t7_c1",
                title = "Ondalık Dört İşlem ve Virgül Kaydırma",
                explanation = "Toplama ve çıkarmada virgüller alt alta hizalanır; eksik basamaklara 0 konur. Çarpmada virgüller yokmuş gibi çarpılır, sonra toplam ondalık basamak sayısı kadar sağdan sola virgül konur. Bölmede ise pay ve paydayı aynı sayıda basamak sağa kaydırarak virgülden kurtuluruz!",
                keyPoint = "0,6 ÷ 0,2 = (0,6 × 10) ÷ (0,2 × 10) = 6 ÷ 2 = 3",
                visualType = VisualDiagramType.DECIMAL_SHIFT_ARROW,
                checkQuestions = listOf(
                    CheckQuestion(
                        prompt = "1,2 + 0,45 işleminin sonucu kaçtır?",
                        options = listOf("1,47", "1,57", "1,65", "0,57", "1,75"),
                        correctIndex = 2,
                        feedbackCorrect = "Harika! 1,20 + 0,45 = 1,65.",
                        feedbackWrong = "Virgülleri hizala: 1,2 yerine 1,20 yaz → 1,20 + 0,45 = 1,65.",
                    ),
                    CheckQuestion(
                        prompt = "0,8 ÷ 0,04 işleminin sonucu kaçtır?",
                        options = listOf("2", "20", "0,2", "200", "4"),
                        correctIndex = 1,
                        feedbackCorrect = "Süper! 2 basamak kaydır: 80 ÷ 4 = 20.",
                        feedbackWrong = "Paydayı kurtarmak için ikisini de 100'le çarp: 80 ÷ 4 = 20.",
                    ),
                ),
            ),
            LessonChunk(
                id = "t7_c2",
                title = "Kesir-Ondalık Dönüşümü ve Devirli Sayılar",
                explanation = "Virgülden sonra 1 basamak varsa paydaya 10, 2 basamak varsa 100 yazıp sadeleştiririz: 0,25 = 25/100 = 1/4. Sonsuza dek tekrar eden devirli sayılarda ise kısa yol: (Tüm sayı − Devretmeyen) / (Devreden kadar 9, devretmeyen kadar 0).",
                keyPoint = "0,3̄ = 3/9 = 1/3   |   0,7̄ = 7/9   |   0,9̄ = 9/9 = 1!",
                visualType = VisualDiagramType.FRACTION_BARS,
                checkQuestions = listOf(
                    CheckQuestion(
                        prompt = "0,75 ondalık sayısının en sade kesir hali nedir?",
                        options = listOf("1/2", "2/3", "3/4", "4/5", "3/5"),
                        correctIndex = 2,
                        feedbackCorrect = "Tam isabet! 75/100 → 25 ile sadeleştir → 3/4.",
                        feedbackWrong = "75/100 kesrini 25'e böl: 3/4.",
                    ),
                    CheckQuestion(
                        prompt = "0,6̄ (6 devirli) sayısının kesir hali nedir?",
                        options = listOf("6/10", "2/3", "3/4", "1/6", "5/9"),
                        correctIndex = 1,
                        feedbackCorrect = "Aferin! 6/9 = 2/3.",
                        feedbackWrong = "Virgülden sonra 1 devreden rakam olduğu için payda 9 olur: 6/9 = 2/3.",
                    ),
                ),
            ),
        ),
        workedExamples = listOf(
            WorkedExample(Difficulty.EASY, "Örnek 1: Hizalı Toplama", "2,4 + 1,35 kaçtır?", listOf("2,4'ü 2,40 yaz.", "2,40 + 1,35 = 3,75."), "3,75"),
            WorkedExample(Difficulty.EASY, "Örnek 2: Çarpma", "0,4 × 0,5 kaçtır?", listOf("4 × 5 = 20.", "Toplam 2 virgül basamağı var → 0,20 = 0,2."), "0,2"),
            WorkedExample(Difficulty.EASY, "Örnek 3: Kesri Ondalığa Çevirme", "3/4 kesrini ondalık yaz.", listOf("Paydayı 100 yap: 25 ile genişlet.", "(3×25)/(4×25) = 75/100 = 0,75."), "0,75"),
            WorkedExample(Difficulty.MEDIUM, "Örnek 4: Virgül Kaydırma", "1,5 ÷ 0,3 + 0,8 ÷ 0,4 kaçtır?", listOf("1,5 ÷ 0,3 = 15 ÷ 3 = 5.", "0,8 ÷ 0,4 = 8 ÷ 4 = 2.", "Toplam: 5 + 2 = 7."), "7"),
            WorkedExample(Difficulty.MEDIUM, "Örnek 5: Devirli Toplama", "0,4̄ + 0,5̄ kaçtır?", listOf("0,4̄ = 4/9 ve 0,5̄ = 5/9.", "4/9 + 5/9 = 9/9 = 1."), "1"),
            WorkedExample(Difficulty.KPSS, "Örnek 6: Karma İşlem", "(0,12 ÷ 0,03) − (0,6 ÷ 0,2) kaçtır?", listOf("12 ÷ 3 = 4.", "6 ÷ 2 = 3.", "4 − 3 = 1."), "1"),
        ),
        commonMistakes = listOf(
            CommonMistake("Son Rakamları Hizalamak", "1,2 + 0,35 = 0,47 yazmak", "Virgüller alt alta gelir: 1,20 + 0,35 = 1,55", "Toplamada sağı değil virgülü hizala."),
            CommonMistake("Bölmede Tek Tarafı Kaydırmak", "0,6 ÷ 0,2 = 0,6 ÷ 2 yapmak", "Pay ve paydayı eşit kaydır: 6 ÷ 2 = 3", "Birine ne yaparsan diğerine de aynısını yap."),
            CommonMistake("Devirli Sayıyı 10'a Bölmek", "0,3̄ = 3/10 sanmak", "Devreden kadar 9: 0,3̄ = 3/9 = 1/3", "Çizgi (devir) varsa payda 10 değil 9'dur."),
        ),
        summaryCard = SummaryCard(
            topicId = 7,
            title = "Ondalık Sayılar Özet Kartı",
            subtitle = "Tek bakışta tüm kurallar",
            goldenRules = listOf(
                "Toplama/çıkarmada virgüller alt alta, boşluğa 0 ekle.",
                "Çarpmada normal çarp, toplam ondalık basamak kadar geri say.",
                "Bölmede pay ve paydayı aynı sayıda basamak kaydır.",
                "Devirli sayıda payda her devreden için 9'dur.",
            ),
            formulas = listOf(
                "0,5 / 0,25 / 0,75" to "1/2  |  1/4  |  3/4",
                "0,ā" to "a / 9",
                "0,ab̄" to "(ab − a) / 90",
                "0,9̄" to "1",
            ),
            quickTip = "1/8 = 0,125 ve 1/5 = 0,2 dönüşümlerini bilmek hesaplamalarını iki kat hızlandırır!",
        ),
    )

    fun topic8Lesson() = TopicLesson(
        topicId = 8,
        dailyLifeTitle = "Klima Sıcaklığı ve Uzaklık",
        dailyLifeQuestion = "Bir odanın ideal sıcaklığı 22°C'den en fazla 3°C sapabilir. Oda sıcaklığı hangi aralıkta olabilir?",
        dailyLifeHook = "Sadece '22'den uzaklık en fazla 3' demek aslında |x − 22| ≤ 3 yazmaktır — mutlak değer tam olarak budur!",
        dailyLifeAnswer = "22 − 3 = 19°C ile 22 + 3 = 25°C arası, yani 19 ≤ x ≤ 25!",
        chunks = listOf(
            LessonChunk(
                id = "t8_c1",
                title = "Basit Eşitsizlikler ve Yön Değiştirme",
                explanation = "Eşitsizlikler denklem gibi çözülür: bir sayıyı karşıya atınca işareti değişir. Tek altın kural şudur: eşitsizliğin iki tarafını NEGATİF bir sayıyla çarpar veya bölersen < işareti > işaretine döner!",
                keyPoint = "−2x < 6  ⇒  (−2'ye böl, YÖN DEĞİŞTİR!)  ⇒  x > −3",
                visualType = VisualDiagramType.INEQUALITY_RANGE,
                checkQuestions = listOf(
                    CheckQuestion(
                        prompt = "2x − 3 < 7 eşitsizliğini sağlayan en büyük tam sayı kaçtır?",
                        options = listOf("3", "4", "5", "6", "7"),
                        correctIndex = 1,
                        feedbackCorrect = "Harika! 2x < 10 ⇒ x < 5. En büyük tam sayı 4'tür.",
                        feedbackWrong = "Önce −3'ü karşıya at: 2x < 10 ⇒ x < 5. 5 dahil olmadığı için cevap 4!",
                    ),
                    CheckQuestion(
                        prompt = "−x > 4 eşitsizliğinin çözümü hangisidir?",
                        options = listOf("x > −4", "x < −4", "x > 4", "x ≤ 4", "x ≥ −4"),
                        correctIndex = 1,
                        feedbackCorrect = "Süper! İki tarafı −1 ile çarpınca yön ters döner: x < −4.",
                        feedbackWrong = "Negatif sayıyla çarpınca/bölünce eşitsizlik yön değiştirir: x < −4.",
                    ),
                ),
            ),
            LessonChunk(
                id = "t8_c2",
                title = "Mutlak Değer = Uzaklık",
                explanation = "Mutlak değer |x|, bir sayının 0'a olan uzaklığıdır ve uzaklık asla negatif olamaz! Yani |−5| = 5 ve |+5| = 5'tir. |x − 3| = 4 demek '3'e uzaklığı 4 birim olan sayılar' demektir: 3 + 4 = 7 ve 3 − 4 = −1.",
                keyPoint = "|a| ≥ 0 her zaman!  |x| = k (k ≥ 0) ise x = k veya x = −k.",
                visualType = VisualDiagramType.ABSOLUTE_VALUE_DISTANCE,
                checkQuestions = listOf(
                    CheckQuestion(
                        prompt = "|−7| + |3| − |−4| işleminin sonucu kaçtır?",
                        options = listOf("0", "6", "8", "14", "−8"),
                        correctIndex = 1,
                        feedbackCorrect = "Tam isabet! 7 + 3 − 4 = 6.",
                        feedbackWrong = "Hepsi pozitif çıkar: |−7|=7, |3|=3, |−4|=4. 7 + 3 − 4 = 6.",
                    ),
                    CheckQuestion(
                        prompt = "|x − 2| = 5 denkleminin çözümündeki x değerlerinin toplamı kaçtır?",
                        options = listOf("0", "2", "4", "6", "10"),
                        correctIndex = 2,
                        feedbackCorrect = "Müthiş! x − 2 = 5 (x=7) ve x − 2 = −5 (x=−3). Toplam: 7 + (−3) = 4.",
                        feedbackWrong = "İki durum var: x = 7 ve x = −3. Toplamları 4'tür.",
                    ),
                ),
            ),
        ),
        workedExamples = listOf(
            WorkedExample(Difficulty.EASY, "Örnek 1: Temel Eşitsizlik", "x + 4 ≤ 9 ise x'in alabileceği en büyük tam sayı nedir?", listOf("x ≤ 9 − 4", "x ≤ 5", "≤ dahil demek → en büyük değer 5."), "5"),
            WorkedExample(Difficulty.EASY, "Örnek 2: Mutlak Değer Hesabı", "|−9| − |−2| kaçtır?", listOf("|−9| = 9 ve |−2| = 2.", "9 − 2 = 7."), "7"),
            WorkedExample(Difficulty.EASY, "Örnek 3: En Küçük Değer", "|x − 6| ifadesinin alabileceği en küçük değer kaçtır?", listOf("Mutlak değer asla negatif olamaz.", "İçi 0 olursa (x=6) en küçük değer 0'dır."), "0"),
            WorkedExample(Difficulty.MEDIUM, "Örnek 4: Negatif Katsayı", "−3x + 2 ≥ 11 ise x için ne söylenebilir?", listOf("−3x ≥ 9", "−3'e böl, YÖN DEĞİŞTİR: x ≤ −3."), "x ≤ −3"),
            WorkedExample(Difficulty.MEDIUM, "Örnek 5: Aralıkta Tam Sayılar", "−2 < x ≤ 2 aralığında kaç tam sayı vardır?", listOf("−2 dahil değil, 2 dahil.", "Sayılar: −1, 0, 1, 2 (4 tane)."), "4"),
            WorkedExample(Difficulty.KPSS, "Örnek 6: Mutlak Eşitsizlik", "|x − 3| < 2 eşitsizliğini sağlayan tam sayıların toplamı?", listOf("−2 < x − 3 < 2", "Her yere +3 ekle: 1 < x < 5.", "Tam sayılar: 2, 3, 4 → Toplam = 9."), "9"),
        ),
        commonMistakes = listOf(
            CommonMistake("Negatifle Çarpınca Yön Değiştirmemek", "−2x < 8 ⇒ x < −4 yazmak", "Yön ters döner: x > −4", "Örnek dene: x = 0 için 0 < 8 doğrudur!"),
            CommonMistake("Dahil Sembolünü Kaçırmak", "x < 5 için en büyük tam sayıyı 5 sanmak", "< dahil değildir, en büyük tam sayı 4'tür", "≤ varsa dahil, < varsa bir küçüğünü al."),
            CommonMistake("Mutlak İçinde İşaret Hata", "|−5 + 2| = 5 + 2 = 7 demek", "Önce içerideki işlemi yap: |−3| = 3", "Mutlak değer içindeki sayıyı tek tek pozitif yapamazsın!"),
        ),
        summaryCard = SummaryCard(
            topicId = 8,
            title = "Eşitsizlik & Mutlak Değer Özet",
            subtitle = "Tek bakışta tüm kurallar",
            goldenRules = listOf(
                "Negatif sayıyla çarpınca/bölünce eşitsizlik yön değiştirir.",
                "< ve > açık aralık (dahil değil); ≤ ve ≥ kapalı (dahil).",
                "|a| her zaman ≥ 0'dır; önce mutlak içindeki işlemi bitir.",
                "|x − a| < b açılımı: −b < x − a < b.",
            ),
            formulas = listOf(
                "|x| = k (k≥0)" to "x = k  veya  x = −k",
                "|x| < k" to "−k < x < k",
                "−ax < b (a>0)" to "x > −b/a",
                "|−a|" to "a  (a > 0)",
            ),
            quickTip = "Bulduğun çözüm aralığını 0 veya 1 gibi kolay bir sayı deneyerek her zaman sağla!",
        ),
    )
}
