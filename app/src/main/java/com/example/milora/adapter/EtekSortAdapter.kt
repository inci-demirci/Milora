package com.example.milora.adapter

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
import com.example.milora.dataClass.etekSortSınıf
import com.example.milora.R
import com.example.milora.database.Favorilerdao
import com.example.milora.database.Sepetdao
import com.example.milora.database.VeriTabaniYardimcisi

class EtekSortAdapter(private val mContext: Context, private val etekSortListesi:List<etekSortSınıf>):
    RecyclerView.Adapter<EtekSortAdapter.cardEtekSortTasarimTutucu>() {

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): cardEtekSortTasarimTutucu {
        val tasarim= LayoutInflater.from(mContext).inflate(R.layout.card_etek_sort_tasarim,parent,false)
        return cardEtekSortTasarimTutucu(tasarim)
    }

    override fun onBindViewHolder(holder: cardEtekSortTasarimTutucu, position: Int) {
        val etekSort=etekSortListesi[position]
        holder.textViewEtekSortAd.text=etekSort.etekSortAd
        holder.textViewEtekSortFiyat.text="${etekSort.etekSortFiyat} TL"
        holder.imageViewEtekSortResim.setImageResource(mContext.resources.getIdentifier(etekSort.etekSortResimAd,"drawable",mContext.packageName))

        val vt= VeriTabaniYardimcisi(mContext)
        holder.buttonEtekSortSepeteEkle.setOnClickListener{
            val basarili= Sepetdao().sepeteUrunEkle(vt,etekSort.etekSortAd,etekSort.etekSortFiyat,etekSort.etekSortResimAd)
            if (basarili== Sepetdao().sepeteUrunEkle(vt,etekSort.etekSortAd,etekSort.etekSortFiyat,etekSort.etekSortResimAd)){
                Toast.makeText(mContext,"Ürün sepete eklendi", Toast.LENGTH_SHORT).show()
            }
            else{
                Toast.makeText(mContext,"Sepete eklenirken hata oluştu", Toast.LENGTH_SHORT).show()
            }

        }
        holder.imageButtonEtekSortFav.setOnClickListener{
            val basarili= Favorilerdao().favorilereUrunEkle(vt,etekSort.etekSortAd,etekSort.etekSortFiyat,etekSort.etekSortResimAd)
            if (basarili== Favorilerdao().favorilereUrunEkle(vt,etekSort.etekSortAd,etekSort.etekSortFiyat,etekSort.etekSortResimAd)){
                Toast.makeText(mContext,"Ürün favorilere eklendi", Toast.LENGTH_SHORT).show()
            }
            else{
                Toast.makeText(mContext,"Favorilere eklenirken hata oluştu", Toast.LENGTH_SHORT).show()

            }

        }

    }

    override fun getItemCount(): Int {
        return  etekSortListesi.size

    }

    inner class cardEtekSortTasarimTutucu(view: View): RecyclerView.ViewHolder(view){
        var imageViewEtekSortResim: ImageView
        var textViewEtekSortAd: TextView
        var textViewEtekSortFiyat: TextView
        var buttonEtekSortSepeteEkle: Button
        var imageButtonEtekSortFav: ImageButton

        init {
            imageViewEtekSortResim=view.findViewById(R.id.imageViewEtekSortResim)
            textViewEtekSortAd=view.findViewById(R.id.textViewEtekSortAd)
            textViewEtekSortFiyat=view.findViewById(R.id.textViewEtekSortFiyat)
            buttonEtekSortSepeteEkle=view.findViewById(R.id.buttonEtekSortSepeteEkle)
            imageButtonEtekSortFav=view.findViewById(R.id.imageButtonEtekSortFav)

        }

    }
}