package com.example.data.content

data class DailyMathTip(
    val title: String,
    val body: String,
    val example: String,
)

object DailyTips {
    val all: List<DailyMathTip> = listOf(
        DailyMathTip(
            "10'a Tamamla, Rahatla",
            "Toplama yaparken büyük sayıyı hemen 10'un katına tamamla; eklediğini küçük sayıdan al.",
            "48 + 27 = (48 + 2) + (27 − 2) = 50 + 25 = 75",
        ),
        DailyMathTip(
            "5 ile Çarpmanın Sihri",
            "Bir sayıyı 5 ile çarpmak için önce ikiye böl, sonra sonuna bir sıfır ekle!",
            "28 × 5 = 14 × 10 = 140",
        ),
        DailyMathTip(
            "9 ile Çarpma Kısayolu",
            "9 yerine 10 ile çarp, sonra sayının kendisini bir kez çıkar. Asla şaşmaz!",
            "16 × 9 = 160 − 16 = 144",
        ),
        DailyMathTip(
            "Çıkarmayı İleri Sayarak Yap",
            "Büyük sayıdan geri gitmek yerine küçük sayıdan büyüğe doğru zıplayarak topla.",
            "100 − 63 → 63'ten 70'e (+7), 70'ten 100'e (+30) = 37",
        ),
        DailyMathTip(
            "11 ile Pratik Çarpma",
            "İki basamaklı bir sayıyı 11 ile çarparken 10 katına kendisini ekle.",
            "23 × 11 = 230 + 23 = 253",
        ),
        DailyMathTip(
            "Artı ve Eksi Duvar Gibidir",
            "Uzun bir işlemde + ve − işaretleri arasına duvar çiz; çarpma ve bölmeyi kendi odasında çöz.",
            "12 + 3 × 4 − 10 ÷ 2 = 12 + 12 − 5 = 19",
        ),
        DailyMathTip(
            "Borç-Alacak Pusulası",
            "Negatif sayılarda toplama yaparken parayı (+), borcu (−) düşün. Eksi eksi her zaman daha fazla borçtur!",
            "(−6) + (−4) = −10  |  (−6) + 9 = +3",
        ),
        DailyMathTip(
            "Yan Yana İki Eksi = Artı",
            "İki eksi yan yana gelince birbirini artıya çevirir: 'borcum silindi = kazandım!'",
            "7 − (−5) = 7 + 5 = 12",
        ),
        DailyMathTip(
            "Sağlama Yapmak Süper Güçtür",
            "Çıkarma veya bölme yaptıktan sonra ters işlemle 2 saniyede kontrol etmek hatayı yarıya indirir.",
            "84 ÷ 4 = 21 → 21 × 4 = 84 ✓",
        ),
        DailyMathTip(
            "Çarpma Sırası Önemli Değildir",
            "Zor bir çarpım gördüğünde sayıları yer değiştir; belki tersi sana çok daha tanıdık gelir.",
            "4 × 9 zor geldiyse 9 × 4 = 36",
        ),
    )

    fun tipForDay(epochDay: Long): DailyMathTip {
        val idx = ((epochDay % all.size) + all.size).toInt() % all.size
        return all[idx]
    }
}
