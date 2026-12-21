package com.furkansay.kitapligim

import android.content.ActivityNotFoundException
import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.furkansay.kitapligim.databinding.ActivityKitapDetayBinding

class KitapDetayActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_KITAP_ID = "extra_kitap_id"
        const val EXTRA_SONUC_KITAP_ID = "extra_sonuc_kitap_id"
        const val EXTRA_SILINDI = "extra_silindi"
        private const val TAG_YASAM = "YasamDongusu"
    }

    private lateinit var binding: ActivityKitapDetayBinding
    private var mevcutKitapId: Int = -1
    private var puanDinleyiciAktif = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d(TAG_YASAM, "KitapDetayActivity - onCreate")
        binding = ActivityKitapDetayBinding.inflate(layoutInflater)
        setContentView(binding.root)

        mevcutKitapId = intent.getIntExtra(EXTRA_KITAP_ID, -1)
        val kitap = KitapDeposu.kitapBul(mevcutKitapId)

        if (kitap == null) {
            Toast.makeText(this, getString(R.string.kitap_bulunamadi), Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        ekraniDoldur(kitap)
        olaylariAyarla()
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG_YASAM, "KitapDetayActivity - onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG_YASAM, "KitapDetayActivity - onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG_YASAM, "KitapDetayActivity - onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG_YASAM, "KitapDetayActivity - onStop")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG_YASAM, "KitapDetayActivity - onDestroy")
    }

    private fun ekraniDoldur(kitap: Kitap) {
        binding.txtDetayAd.text = kitap.ad
        binding.txtDetayYazar.text = getString(R.string.etiket_yazar, kitap.yazar)
        binding.txtDetayTur.text = getString(R.string.etiket_tur, kitap.tur)

        val yuzde = (kitap.okunanSayfa * 100) / kitap.sayfaSayisi
        binding.txtDetaySayfa.text = getString(
            R.string.etiket_sayfa_bilgisi,
            kitap.okunanSayfa,
            kitap.sayfaSayisi,
            yuzde
        )

        binding.txtDurumMesaji.text = when (yuzde) {
            0 -> getString(R.string.mesaj_yuzde_0)
            in 1..49 -> getString(R.string.mesaj_yuzde_1_49)
            in 50..99 -> getString(R.string.mesaj_yuzde_50_99)
            else -> getString(R.string.mesaj_yuzde_100)
        }

        binding.edtOkunanSayfa.setText(kitap.okunanSayfa.toString())

        val bittiMi = kitap.okunduMu()
        binding.rbPuan1.isEnabled = bittiMi
        binding.rbPuan2.isEnabled = bittiMi
        binding.rbPuan3.isEnabled = bittiMi
        binding.rbPuan4.isEnabled = bittiMi
        binding.rbPuan5.isEnabled = bittiMi

        puanDinleyiciAktif = false
        when (kitap.puan) {
            1 -> binding.rbPuan1.isChecked = true
            2 -> binding.rbPuan2.isChecked = true
            3 -> binding.rbPuan3.isChecked = true
            4 -> binding.rbPuan4.isChecked = true
            5 -> binding.rbPuan5.isChecked = true
            else -> binding.rgPuan.clearCheck()
        }
        puanDinleyiciAktif = true
    }

    private fun olaylariAyarla() {
        binding.btnSayfaGuncelle.setOnClickListener {
            val kitap = KitapDeposu.kitapBul(mevcutKitapId) ?: return@setOnClickListener
            val girilenSayi = binding.edtOkunanSayfa.text.toString().toIntOrNull()

            if (girilenSayi == null || girilenSayi < 0 || girilenSayi > kitap.sayfaSayisi) {
                binding.edtOkunanSayfa.error = getString(R.string.hata_gecersiz_sayfa, kitap.sayfaSayisi)
                return@setOnClickListener
            }

            binding.edtOkunanSayfa.error = null
            KitapDeposu.okunanSayfaGuncelle(mevcutKitapId, girilenSayi)
            ekraniDoldur(kitap)
            sonucHazirla(silindi = false)
        }

        binding.rgPuan.setOnCheckedChangeListener { _, checkedId ->
            if (!puanDinleyiciAktif) return@setOnCheckedChangeListener
            val secilenPuan = when (checkedId) {
                R.id.rbPuan1 -> 1
                R.id.rbPuan2 -> 2
                R.id.rbPuan3 -> 3
                R.id.rbPuan4 -> 4
                R.id.rbPuan5 -> 5
                else -> null
            }
            if (secilenPuan != null) {
                KitapDeposu.puanVer(mevcutKitapId, secilenPuan)
                sonucHazirla(silindi = false)
            }
        }

        binding.btnPaylas.setOnClickListener {
            val kitap = KitapDeposu.kitapBul(mevcutKitapId) ?: return@setOnClickListener
            val metin = getString(R.string.paylas_metni, kitap.ad, kitap.yazar)
            val paylasIntent = Intent(Intent.ACTION_SEND).apply {
                type = "text/plain"
                putExtra(Intent.EXTRA_TEXT, metin)
            }
            try {
                startActivity(Intent.createChooser(paylasIntent, getString(R.string.paylas_secici)))
            } catch (e: ActivityNotFoundException) {
                Toast.makeText(this, getString(R.string.hata_uygulama_yok), Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnInternetteAra.setOnClickListener {
            val kitap = KitapDeposu.kitapBul(mevcutKitapId) ?: return@setOnClickListener
            val aramaAdresi = Uri.parse("https://google.com" + Uri.encode(kitap.ad))
            val webIntent = Intent(Intent.ACTION_VIEW, aramaAdresi)
            try {
                startActivity(webIntent)
            } catch (e: ActivityNotFoundException) {
                Toast.makeText(this, getString(R.string.hata_uygulama_yok), Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnKitabiSil.setOnClickListener {
            if (KitapDeposu.kitapSil(mevcutKitapId)) {
                sonucHazirla(silindi = true)
                finish()
            }
        }
    }

    private fun sonucHazirla(silindi: Boolean) {
        val cevap = Intent().apply {
            putExtra(EXTRA_SONUC_KITAP_ID, mevcutKitapId)
            putExtra(EXTRA_SILINDI, silindi)
        }
        setResult(RESULT_OK, cevap)
    }
}
