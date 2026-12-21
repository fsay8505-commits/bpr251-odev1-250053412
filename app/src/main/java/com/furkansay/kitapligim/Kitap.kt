package com.furkansay.kitapligim

data class Kitap(
    val id: Int,
    val ad: String,
    val yazar: String,
    val tur: String,
    val sayfaSayisi: Int,
    var okunanSayfa: Int,
    var puan: Int? = null
) {
    fun okunduMu(): Boolean {
        return okunanSayfa == sayfaSayisi
    }
}
