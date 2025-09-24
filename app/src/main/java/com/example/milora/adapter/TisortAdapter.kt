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
import com.example.milora.dataClass.TisortSınıf
import com.example.milora.R
import com.example.milora.database.Favorilerdao
import com.example.milora.database.Sepetdao
import com.example.milora.database.VeriTabaniYardimcisi

class TisortAdapter(private val mContext: Context, private val tisortListesi:List<TisortSınıf>):
    RecyclerView.Adapter<TisortAdapter.cardTisortTasarimTutucu>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): cardTisortTasarimTutucu {
        val tasarim= LayoutInflater.from(mContext).inflate(R.layout.card_tisort_tasarim,parent,false)
        return cardTisortTasarimTutucu(tasarim)

    }

    override fun onBindViewHolder(holder: cardTisortTasarimTutucu, position: Int) {
        val tisort=tisortListesi[position]
        holder.textViewTisortAd.text=tisort.tisortAd
        holder.textViewTisortFiyat.text="${tisort.tisortFiyat} TL"
        holder.imageViewTisortResim.setImageResource(mContext.resources.getIdentifier(tisort.tisortResimAd,"drawable",mContext.packageName))
        val vt= VeriTabaniYardimcisi(mContext)
        holder.buttonTisortSepeteEkle.setOnClickListener{
            val basarili= Sepetdao().sepeteUrunEkle(vt,tisort.tisortAd,tisort.tisortFiyat,tisort.tisortResimAd)
            if(basarili==Sepetdao().sepeteUrunEkle(vt,tisort.tisortAd,tisort.tisortFiyat,tisort.tisortResimAd)){
                Toast.makeText(mContext,"Ürün sepete eklendi",Toast.LENGTH_SHORT).show()
            }
            else{
                Toast.makeText(mContext,"Sepete eklenirken hata oluştu",Toast.LENGTH_SHORT).show()
            }
        }
        holder.imageButtonTisortFav.setOnClickListener{
            val basarili= Favorilerdao().favorilereUrunEkle(vt,tisort.tisortAd,tisort.tisortFiyat,tisort.tisortResimAd)
            if (basarili== Favorilerdao().favorilereUrunEkle(vt,tisort.tisortAd,tisort.tisortFiyat,tisort.tisortResimAd)){
                Toast.makeText(mContext,"Ürün favorilere eklendi",Toast.LENGTH_SHORT).show()
            }
            else{
                Toast.makeText(mContext,"Favorilere eklenirken hata oluştu",Toast.LENGTH_SHORT).show()

            }
        }
    }

    override fun getItemCount(): Int {
        return tisortListesi.size
    }

    inner class cardTisortTasarimTutucu(view: View): RecyclerView.ViewHolder(view){
        var imageViewTisortResim: ImageView
        var textViewTisortAd: TextView
        var textViewTisortFiyat: TextView
        var buttonTisortSepeteEkle: Button
        var imageButtonTisortFav: ImageButton

        init {
            imageViewTisortResim=view.findViewById(R.id.imageViewTisortResim)
            textViewTisortAd=view.findViewById(R.id.textViewTisortAd)
            textViewTisortFiyat=view.findViewById(R.id.textViewTisortFiyat)
            buttonTisortSepeteEkle=view.findViewById(R.id.buttonTisortSepeteEkle)
            imageButtonTisortFav=view.findViewById(R.id.imageButtonTisortFav)

        }

    }
}