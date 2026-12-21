package com.furkansay.kitapligim

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.furkansay.kitapligim.databinding.ItemKitapBinding

class KitapAdapter(
    private val kitaplar: MutableList<Kitap>,
    private val onKitapTiklandi: (Kitap) -> Unit
) : RecyclerView.Adapter<KitapAdapter.KitapViewHolder>() {

    inner class KitapViewHolder(val binding: ItemKitapBinding) : RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): KitapViewHolder {
        val binding = ItemKitapBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return KitapViewHolder(binding)
    }

    override fun onBindViewHolder(holder: KitapViewHolder, position: Int) {
        val kitap = kitaplar[position]
        val context = holder.itemView.context

        holder.binding.txtKitapAdi.text = kitap.ad
        holder.binding.txtYazarTur.text = "${kitap.yazar} · ${kitap.tur}"

        if (kitap.okunduMu()) {
            holder.binding.satirKapsayici.setBackgroundColor(
                ContextCompat.getColor(context, R.color.durum_bitti)
            )
            holder.binding.txtOkumaDurumu.setTextColor(
                ContextCompat.getColor(context, R.color.durum_bitti_yazi)
            )
            val yildizMetni = kitap.puan?.let { puan ->
                " " + context.getString(R.string.yildiz).repeat(puan)
            } ?: ""
            holder.binding.txtOkumaDurumu.text =
                context.getString(R.string.durum_okundu) + yildizMetni
        } else if (kitap.okunanSayfa == 0) {
            holder.binding.satirKapsayici.setBackgroundColor(
                ContextCompat.getColor(context, R.color.kart_normal)
            )
            holder.binding.txtOkumaDurumu.setTextColor(
                ContextCompat.getColor(context, R.color.durum_baslanmadi)
            )
            holder.binding.txtOkumaDurumu.text = context.getString(R.string.durum_baslanmadi)
        } else {
            holder.binding.satirKapsayici.setBackgroundColor(
                ContextCompat.getColor(context, R.color.kart_normal)
            )
            holder.binding.txtOkumaDurumu.setTextColor(
                ContextCompat.getColor(context, R.color.durum_yarim)
            )
            val yuzde = (kitap.okunanSayfa * 100) / kitap.sayfaSayisi
            holder.binding.txtOkumaDurumu.text = context.getString(
                R.string.sayfa_durumu,
                kitap.okunanSayfa,
                kitap.sayfaSayisi,
                yuzde
            )
        }

        holder.itemView.setOnClickListener {
            onKitapTiklandi(kitap)
        }
    }

    override fun getItemCount(): Int {
        return kitaplar.size
    }

    fun listeyiGuncelle(yeniListe: List<Kitap>) {
        kitaplar.clear()
        kitaplar.addAll(yeniListe)
        notifyDataSetChanged()
    }

    fun kitapEkleGuncelle(yeniKitap: Kitap) {
        kitaplar.add(yeniKitap)
        notifyItemInserted(kitaplar.size - 1)
    }

    fun kitapDegistiGuncelle(kitapId: Int) {
        val index = kitaplar.indexOfFirst { it.id == kitapId }
        if (index != -1) {
            val guncelKitap = KitapDeposu.kitapBul(kitapId)
            if (guncelKitap != null) {
                kitaplar[index] = guncelKitap
                notifyItemChanged(index)
            }
        }
    }

    fun kitapSilindiGuncelle(kitapId: Int) {
        val index = kitaplar.indexOfFirst { it.id == kitapId }
        if (index != -1) {
            kitaplar.removeAt(index)
            notifyItemRemoved(index)
        }
    }
}
