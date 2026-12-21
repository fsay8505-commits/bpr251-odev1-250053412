package com.furkansay.kitapligim

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.furkansay.kitapligim.databinding.ActivityKitapEkleBinding

class KitapEkleActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_EKLENEN_KITAP_ID = "extra_eklenen_kitap_id"
    }

    private lateinit var binding: ActivityKitapEkleBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityKitapEkleBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnKaydet.setOnClickListener {
            kitabiKaydet()
        }
    }

    private fun kitabiKaydet() {
        val ad = binding.edtKitapAdi.text.toString().trim()
        val yazar = binding.edtYazarAdi.text.toString().trim()
        val sayfaSayisi = binding.edtToplamSayfa.text.toString().toIntOrNull()

        var hataVar = false

        if (ad.isEmpty()) {
            binding.edtKitapAdi.error = getString(R.string.hata_bos_alan)
            hataVar = true
        } else {
            binding.edtKitapAdi.error = null
        }

        if (yazar.isEmpty()) {
            binding.edtYazarAdi.error = getString(R.string.hata_bos_alan)
            hataVar = true
        } else {
            binding.edtYazarAdi.error = null
        }

        if (sayfaSayisi == null || sayfaSayisi !in 1..5000) {
            binding.edtToplamSayfa.error = getString(R.string.hata_sayfa_araligi)
            hataVar = true
        } else {
            binding.edtToplamSayfa.error = null
        }

        if (hataVar || sayfaSayisi == null) {
            return
        }

        val secilenTur = when (binding.rgEkleTur.checkedRadioButtonId) {
            R.id.rbEkleBilim -> "Bilim"
            R.id.rbEkleTarih -> "Tarih"
            else -> "Roman"
        }

        val yeniKitap = KitapDeposu.kitapEkle(ad, yazar, secilenTur, sayfaSayisi)
        val cevap = Intent().apply {
            putExtra(EXTRA_EKLENEN_KITAP_ID, yeniKitap.id)
        }
        setResult(RESULT_OK, cevap)
        finish()
    }
}
