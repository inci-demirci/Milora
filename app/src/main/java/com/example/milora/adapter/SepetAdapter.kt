package com.example.milora.adapter

import android.app.Activity
import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.milora.database.SepetDataClass
import com.example.milora.R
import com.example.milora.database.Sepetdao
import com.example.milora.database.VeriTabaniYardimcisi
import com.example.milora.databinding.FragmentSepetBinding

class SepetAdapter(private val mContext: Context, private val sepetListesi:MutableList<SepetDataClass>):
    RecyclerView.Adapter<SepetAdapter.cardSepetTasarimTutucu>() {

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): cardSepetTasarimTutucu {
            val tasarim= LayoutInflater.from(mContext).inflate(R.layout.card_sepet_tasarim,parent,false)
            return cardSepetTasarimTutucu(tasarim)


    }

    override fun onBindViewHolder(holder: cardSepetTasarimTutucu, position: Int) {
        val sepet=sepetListesi[position]
        holder.textViewSepetAd.text=sepet.sepet_urun_ad
        holder.textViewSepetFiyat.text="${sepet.sepet_urun_fiyat} TL"
        holder.imageViewSepetResim.setImageResource(mContext.resources.getIdentifier(sepet.sepet_urun_resim,"drawable",mContext.packageName))
        holder.imageButtonSepetSil.setOnClickListener{
            val sepet=sepetListesi[position]
            val vt= VeriTabaniYardimcisi(mContext)
            val dao= Sepetdao()
            val silindiMi=dao.sepetUrunSil(vt,sepet.sepet_urun_id)
            if (silindiMi){
                ürünSil(position)
                Toast.makeText(mContext,"Ürün sepetten silindi",Toast.LENGTH_SHORT).show()

            }

        }




    }

    override fun getItemCount(): Int {
        return sepetListesi.size
    }

    fun ürünSil(position: Int){
        sepetListesi.removeAt(position)
        notifyItemRemoved(position)
        notifyItemRangeChanged(position,sepetListesi.size)

    }

    inner class cardSepetTasarimTutucu(view: View): RecyclerView.ViewHolder(view){
        var textViewSepetAd: TextView
        var textViewSepetFiyat: TextView
        var imageViewSepetResim: ImageView
        var imageButtonSepetSil: ImageButton


        init {
            textViewSepetAd=view.findViewById(R.id.textViewSepetAd)
            textViewSepetFiyat=view.findViewById(R.id.textViewSepetFiyat)
            imageViewSepetResim=view.findViewById(R.id.imageViewSepetResim)
            imageButtonSepetSil=view.findViewById(R.id.imageButtonSepetSil)


        }

    }
}