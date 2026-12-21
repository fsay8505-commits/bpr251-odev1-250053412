package com.furkansay.kitapligim

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.furkansay.kitapligim.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: KitapAdapter
    private var seciliTurFiltresi: String? = null

    private val detaySonucBaslatici = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { sonuc ->
        if (sonuc.resultCode == RESULT_OK) {
            val veri = sonuc.data
            val kitapId = veri?.getIntExtra(KitapDetayActivity.EXTRA_SONUC_KITAP_ID, -1) ?: -1
            val silindi = veri?.getBooleanExtra(KitapDetayActivity.EXTRA_SILINDI, false) ?: false

            if (kitapId != -1) {
                if (silindi) {
                    adapter.kitapSilindiGuncelle(kitapId)
                } else {
                    adapter.kitapDegistiGuncelle(kitapId)
                }
                guncelListeyiVeOzetiYenile(sadeceOzet = true)
            }
        }
    }

    private val ekleSonucBaslatici = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { sonuc ->
        if (sonuc.resultCode == RESULT_OK) {
            val eklenenId = sonuc.data?.getIntExtra(KitapEkleActivity.EXTRA_EKLENEN_KITAP_ID, -1) ?: -1
            val yeniKitap = KitapDeposu.kitapBul(eklenenId)
            if (yeniKitap != null) {
                val filtreyeUyuyorMu = seciliTurFiltresi == null || yeniKitap.tur == seciliTurFiltresi
                if (filtreyeUyuyorMu) {
                    adapter.kitapEkleGuncelle(yeniKitap)
                }
                guncelListeyiVeOzetiYenile(sadeceOzet = true)
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        Log.d("ODEV", getString(R.string.kimlik_satiri))

        adapter = KitapAdapter(mutableListOf()) { tiklananKitap ->
            val intent = Intent(this, KitapDetayActivity::class.java).apply {
                putExtra(KitapDetayActivity.EXTRA_KITAP_ID, tiklananKitap.id)
            }
            detaySonucBaslatici.launch(intent)
        }

        binding.rvKitaplar.layoutManager = LinearLayoutManager(this)
        binding.rvKitaplar.adapter = adapter

        binding.rgFiltre.setOnCheckedChangeListener { _, checkedId ->
            seciliTurFiltresi = when (checkedId) {
                R.id.rbRoman -> "Roman"
                R.id.rbBilim -> "Bilim"
                R.id.rbTarih -> "Tarih"
                else -> null
            }
            guncelListeyiVeOzetiYenile(sadeceOzet = false)
        }

        binding.btnKitapEkle.setOnClickListener {
            val intent = Intent(this, KitapEkleActivity::class.java)
            ekleSonucBaslatici.launch(intent)
        }

        guncelListeyiVeOzetiYenile(sadeceOzet = false)
    }

    private fun guncelListeyiVeOzetiYenile(sadeceOzet: Boolean) {
        val tumu = KitapDeposu.tumKitaplar()
        val suzulenListe = if (seciliTurFiltresi == null) {
            tumu
        } else {
            tumu.filter { it.tur == seciliTurFiltresi }
        }

        if (!sadeceOzet) {
            adapter.listeyiGuncelle(suzulenListe)
        }

        val toplamKitap = suzulenListe.size
        var okunanKitapSayisi = 0
        var toplamOkunanSayfa = 0

        for (kitap in suzulenListe) {
            if (kitap.okunduMu()) {
                okunanKitapSayisi++
            }
            toplamOkunanSayfa += kitap.okunanSayfa
        }

        binding.txtOzet.text = getString(
            R.string.ozet_metni,
            toplamKitap,
            okunanKitapSayisi,
            toplamOkunanSayfa
        )

        if (suzulenListe.isEmpty()) {
            binding.rvKitaplar.visibility = View.GONE
            binding.txtBosListe.visibility = View.VISIBLE
        } else {
            binding.rvKitaplar.visibility = View.VISIBLE
            binding.txtBosListe.visibility = View.GONE
        }
    }
}
