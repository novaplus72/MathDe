package com.example.data.content

import com.example.model.Subtopic
import com.example.model.Topic

object CurriculumCatalog {
    val allTopics: List<Topic> = listOf(
        Topic(
            id = 1,
            title = "Sayı Hissi: Basamak Değeri, Toplama-Çıkarma, Zihinden İşlem",
            shortTitle = "Sayı Hissi",
            description = "Sayıları parçalayarak görmeyi, basamak çözümlemeyi ve kalemsiz hızlı toplamayı öğreniyoruz.",
            estimatedMinutes = 45,
            isContentReady = true,
            subtopics = listOf(
                Subtopic("t1_s1", 1, 1, "Basamak Değeri ve Çözümleme", "Birler, onlar, yüzler, binler basamağı ve ab+ba tipi çözümleme kalıpları"),
                Subtopic("t1_s2", 1, 2, "Toplama, Çıkarma ve Zihinden İşlem", "Onluk tamamlama, yuvarlayıp dengeleme ve günlük hayat problemleri"),
            ),
        ),
        Topic(
            id = 2,
            title = "Çarpım Tablosu, Çarpma, Bölme, Kalanlı Bölme",
            shortTitle = "Çarpma & Bölme",
            description = "Çarpımı ezberlemeden mantığıyla kurmayı, hızlı bölmeyi ve kalanlı bölmenin altın kuralını kavrıyoruz.",
            estimatedMinutes = 65,
            isContentReady = true,
            subtopics = listOf(
                Subtopic("t2_s1", 2, 1, "Çarpım Tablosu ve Pratik Çarpma", "Çarpımın mantığı, 5-9-11 kısa yolları ve çok basamaklı çarpma"),
                Subtopic("t2_s2", 2, 2, "Bölme İşlemi", "Eşit paylaşım mantığı, sıfır ekleme kuralı ve sade bölme"),
                Subtopic("t2_s3", 2, 3, "Kalanlı Bölme", "Bölünen = Bölen × Bölüm + Kalan kuralı ve ileri düzey sorular"),
            ),
        ),
        Topic(
            id = 3,
            title = "İşlem Önceliği ve Parantez",
            shortTitle = "İşlem Önceliği",
            description = "Bir ifadede hangi işlemin önce yapılacağını ve iç içe parantezleri hatasız açmayı öğreniyoruz.",
            estimatedMinutes = 45,
            isContentReady = true,
            subtopics = listOf(
                Subtopic("t3_s1", 3, 1, "Temel İşlem Önceliği", "Çarpma ve bölmenin toplama-çıkarmaya üstünlüğü, soldan sağa kuralı"),
                Subtopic("t3_s2", 3, 2, "Parantezli ve İç İçe İşlemler", "Köşeli/yuvarlak parantezler ve eksik işareti bulma soruları"),
            ),
        ),
        Topic(
            id = 4,
            title = "Negatif Sayılarla Dört İşlem",
            shortTitle = "Negatif Sayılar",
            description = "Borç-alacak ve termometre mantığıyla eksi sayılarla rahatça dört işlem yapıyoruz.",
            estimatedMinutes = 55,
            isContentReady = true,
            subtopics = listOf(
                Subtopic("t4_s1", 4, 1, "Sayı Doğrusu, Toplama ve Çıkarma", "Eksi işareti anlamı, iki eksi yan yana gelince ve sayı doğrusu"),
                Subtopic("t4_s2", 4, 2, "Çarpma, Bölme ve Karma İşlemler", "İşaret kuralları, negatif sayılarda işlem önceliği ve karma sorular"),
            ),
        ),
        Topic(
            id = 5,
            title = "Tek-Çift, Ardışık Sayılar, Bölünebilme, Asal Çarpanlar, EBOB-EKOK",
            shortTitle = "Sayı Teorisi",
            description = "Sayıların gizli düzenini, bölünebilme kısayollarını ve EBOB-EKOK problemlerini kolayca çözüyoruz.",
            estimatedMinutes = 75,
            isContentReady = true,
            subtopics = listOf(
                Subtopic("t5_s1", 5, 1, "Tek-Çift ve Ardışık Sayılar", "Tek-çift kuralları, ardışık toplam formülü ve terim sayısı"),
                Subtopic("t5_s2", 5, 2, "Bölünebilme Kuralları", "2, 3, 4, 5, 8, 9, 10 ve 11 ile bölünebilme pratikleri"),
                Subtopic("t5_s3", 5, 3, "Asal Çarpanlar, EBOB ve EKOK", "Asal sayılar, ortak bölen ve ortak kat problemleri"),
            ),
        ),
        Topic(
            id = 6,
            title = "Kesirler: Sadeleştirme, Sıralama, Dört İşlem",
            shortTitle = "Kesirler",
            description = "Payda eşitleme, bileşik-tam sayılı dönüşüm ve merdivenli kesirleri görsellerle kavrıyoruz.",
            estimatedMinutes = 70,
            isContentReady = true,
            subtopics = listOf(
                Subtopic("t6_s1", 6, 1, "Kesir Türleri, Sadeleştirme ve Sıralama", "Denk kesirler, en sade hal ve büyük-küçük karşılaştırma"),
                Subtopic("t6_s2", 6, 2, "Kesirlerle Dört İşlem", "Toplama, çıkarma, çarpma ve ters çevirip bölme"),
                Subtopic("t6_s3", 6, 3, "Merdivenli Kesirler ve Problemler", "Adım adım sadeleştirme ve günlük hayat kesir soruları"),
            ),
        ),
        Topic(
            id = 7,
            title = "Ondalık Sayılar ve Kesre Çevirme",
            shortTitle = "Ondalık Sayılar",
            description = "Virgül hizalama, 10/100 ile kaydırma ve devirli ondalıkları kesre çevirmeyi öğreniyoruz.",
            estimatedMinutes = 50,
            isContentReady = true,
            subtopics = listOf(
                Subtopic("t7_s1", 7, 1, "Ondalık Dört İşlem ve Virgül Kaydırma", "Virgül hizalayarak işlem ve pay/paydayı 10'un katıyla genişletme"),
                Subtopic("t7_s2", 7, 2, "Kesir-Ondalık Dönüşümü ve Devirli Sayılar", "Kesri ondalığa, devirli sayıyı pratik kesre çevirme"),
            ),
        ),
        Topic(
            id = 8,
            title = "Basit Eşitsizlikler ve Mutlak Değer",
            shortTitle = "Eşitsizlik & Mutlak",
            description = "Sayı aralıklarını okumayı, negatifle çarpınca yön değişimini ve sıfıra uzaklık mantığını oturtuyoruz.",
            estimatedMinutes = 60,
            isContentReady = true,
            subtopics = listOf(
                Subtopic("t8_s1", 8, 1, "Basit Eşitsizlikler ve Aralıklar", "Eşitsizlik çözümü, negatifle çarpınca yön değişimi ve en büyük/küçük tam sayı"),
                Subtopic("t8_s2", 8, 2, "Mutlak Değer", "Uzaklık mantığı, içindeki işaret ve basit mutlak değer denklemleri"),
            ),
        ),
        Topic(9, "Üslü Sayılar", "Üslü Sayılar", "Tekrarlı çarpımın kısa yolu, üs kuralları ve denklemler.", 60, false, emptyList(), listOf("Üslü ifadelerde temel kurallar", "Negatif ve sıfır üs", "Üslü denklemler ve sıralama")),
        Topic(10, "Köklü Sayılar", "Köklü Sayılar", "Karekök dışına çıkarma, eşlenik ve pratik kök işlemleri.", 60, false, emptyList(), listOf("Tam kare sayılar ve kök alma", "Köklü sayılarla dört işlem", "Eşlenikle rasyonel yapma")),
        Topic(11, "Çarpanlara Ayırma ve Özdeşlikler", "Çarpanlara Ayırma", "Ortak parantez, iki kare farkı ve tam kare açılımları.", 60, false, emptyList(), listOf("Ortak çarpan parantezi", "İki kare farkı", "Tam kare özdeşlikleri", "Sadeleştirme soruları")),
        Topic(12, "Birinci Dereceden Denklemler ve Sistemler", "Denklemler", "Bilinmeyeni yalnız bırakma ve yok etme metodu.", 65, false, emptyList(), listOf("Bir bilinmeyenli denklemler", "Rasyonel denklemler", "İki bilinmeyenli denklem sistemleri")),
        Topic(13, "Oran - Orantı", "Oran - Orantı", "Doğru ve ters orantı, k sabiti ve ortalama.", 55, false, emptyList(), listOf("Oran ve orantı özellikleri", "Doğru ve ters orantı", "Aritmetik ortalama")),
        Topic(14, "Problemler", "Problemler", "Sayı, kesir, yaş, yüzde, kâr-zarar, karışım, hız ve işçi problemleri.", 140, false, emptyList(), listOf("Sayı ve kesir problemleri", "Yaş problemleri", "Yüzde ve kâr-zarar", "Karışım problemleri", "Hareket (hız) problemleri", "İşçi ve havuz problemleri")),
        Topic(15, "Kümeler ve Fonksiyonlar", "Kümeler & Fonk.", "Venn şeması, birleşim-kesişim ve f(x) mantığı.", 65, false, emptyList(), listOf("Küme kavramı ve Venn şeması", "Küme problemleri", "Fonksiyon kavramı ve değer bulma")),
        Topic(16, "Permütasyon, Kombinasyon ve Olasılık", "Sayma & Olasılık", "Sıralama, seçme ve istenen/tüm durum oranı.", 65, false, emptyList(), listOf("Sayma kuralları ve faktöriyel", "Permütasyon (sıralama)", "Kombinasyon (seçme)", "Temel olasılık")),
        Topic(17, "Tablo - Grafik ve Sayısal Mantık", "Tablo & Mantık", "Günlük hayatta veri okuma, tablo ve grafik yorumlama becerisi.", 70, false, emptyList(), listOf("Sütun ve daire grafikleri", "Tablo okuma", "Sayısal mantık bulmacaları")),
        Topic(18, "Geometri", "Geometri", "Açılar, üçgenler, dörtgenler, çember, alan ve çevre.", 95, false, emptyList(), listOf("Doğruda ve üçgende açılar", "Dik ve özel üçgenler", "Dörtgenler", "Çember ve daire", "Alan ve çevre hesapları")),
    )

    val readyTopics: List<Topic> get() = allTopics.filter { it.isContentReady }

    fun topicById(id: Int): Topic? = allTopics.find { it.id == id }

    fun subtopicById(id: String): Subtopic? = allTopics.flatMap { it.subtopics }.find { it.id == id }
}
