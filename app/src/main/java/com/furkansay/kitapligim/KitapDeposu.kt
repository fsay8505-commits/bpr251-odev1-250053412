package com.furkansay.kitapligim

object KitapDeposu {
    private val kitapListesi = mutableListOf(
        Kitap(1, "Suç ve Ceza", "Fyodor Dostoyevski", "Roman", 687, 687, 5),
        Kitap(2, "Kürk Mantolu Madonna", "Sabahattin Ali", "Roman", 160, 160, 4),
        Kitap(3, "Kozmos", "Carl Sagan", "Bilim", 384, 150, null),
        Kitap(4, "Zamanın Kısa Tarihi", "Stephen Hawking", "Bilim", 256, 120, null),
        Kitap(5, "Sapiens", "Yuval Noah Harari", "Tarih", 412, 0, null),
        Kitap(6, "Nutuk", "Mustafa Kemal Atatürk", "Tarih", 650, 0, null),
        Kitap(7, "Simyacı", "Paulo Coelho", "Roman", 184, 184, 5),
        Kitap(8, "Türlerin Kökeni", "Charles Darwin", "Bilim", 500, 240, null)
    )

    private var sonId = 8

    fun tumKitaplar(): List<Kitap> {
        return kitapListesi.toList()
    }

    fun kitapBul(id: Int): Kitap? {
        return kitapListesi.find { it.id == id }
    }

    fun kitapEkle(ad: String, yazar: String, tur: String, sayfaSayisi: Int): Kitap {
        sonId++
        val yeniKitap = Kitap(
            id = sonId,
            ad = ad,
            yazar = yazar,
            tur = tur,
            sayfaSayisi = sayfaSayisi,
            okunanSayfa = 0,
            puan = null
        )
        kitapListesi.add(yeniKitap)
        return yeniKitap
    }

    fun okunanSayfaGuncelle(id: Int, yeniOkunanSayfa: Int): Boolean {
        val kitap = kitapBul(id) ?: return false
        if (yeniOkunanSayfa < 0 || yeniOkunanSayfa > kitap.sayfaSayisi) {
            return false
        }
        kitap.okunanSayfa = yeniOkunanSayfa
        if (!kitap.okunduMu()) {
            kitap.puan = null
        }
        return true
    }

    fun puanVer(id: Int, yeniPuan: Int): Boolean {
        val kitap = kitapBul(id) ?: return false
        if (!kitap.okunduMu() || yeniPuan !in 1..5) {
            return false
        }
        kitap.puan = yeniPuan
        return true
    }

    fun kitapSil(id: Int): Boolean {
        val kitap = kitapBul(id) ?: return false
        return kitapListesi.remove(kitap)
    }
}
