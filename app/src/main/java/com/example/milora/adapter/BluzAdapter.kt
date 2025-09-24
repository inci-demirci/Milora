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
import com.example.milora.dataClass.BluzSınıf
import com.example.milora.R
import com.example.milora.database.Favorilerdao
import com.example.milora.database.Sepetdao
import com.example.milora.database.VeriTabaniYardimcisi

class BluzAdapter(private val mContext: Context, private val bluzListesi: MutableList<BluzSınıf>):
    RecyclerView.Adapter<BluzAdapter.cardBluzTasarimTutucu>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): cardBluzTasarimTutucu {
        val tasarim= LayoutInflater.from(mContext).inflate(R.layout.card_bluz_tasarim,parent,false)
        return cardBluzTasarimTutucu(tasarim)
    }

    override fun onBindViewHolder(holder: cardBluzTasarimTutucu, position: Int) {
        val bluz=bluzListesi[position]
        holder.textViewBluzAd.text=bluz.bluzAd
        holder.textViewBluzFiyat.text="${bluz.bluzFiyat} TL"
        holder.imageViewBluzResim.setImageResource(mContext.resources.getIdentifier(bluz.bluzResimAd,"drawable",mContext.packageName))

        val vt= VeriTabaniYardimcisi(mContext)
        holder.buttonBluzSepeteEkle.setOnClickListener{
            val basarili= Sepetdao().sepeteUrunEkle(vt,bluz.bluzAd,bluz.bluzFiyat,bluz.bluzResimAd)
            if (basarili== Sepetdao().sepeteUrunEkle(vt,bluz.bluzAd,bluz.bluzFiyat,bluz.bluzResimAd)){
                Toast.makeText(mContext,"Ürün sepete eklendi", Toast.LENGTH_SHORT).show()
            }
            else{
                Toast.makeText(mContext,"Sepete eklenirken hata oluştu", Toast.LENGTH_SHORT).show()
            }
        }
        holder.imageButtonBluzFav.setOnClickListener{
            val basarili= Favorilerdao().favorilereUrunEkle(vt,bluz.bluzAd,bluz.bluzFiyat,bluz.bluzResimAd)
            if(basarili== Favorilerdao().favorilereUrunEkle(vt,bluz.bluzAd,bluz.bluzFiyat,bluz.bluzResimAd)){
                Toast.makeText(mContext,"Ürün favorilere eklendi", Toast.LENGTH_SHORT).show()
            }
            else{
                Toast.makeText(mContext,"Favorilere eklenirken hata oluştu", Toast.LENGTH_SHORT).show()
            }
        }


    }

    override fun getItemCount(): Int {
        return bluzListesi.size
    }

    inner class cardBluzTasarimTutucu(view: View): RecyclerView.ViewHolder(view){
        var imageViewBluzResim: ImageView
        var textViewBluzAd: TextView
        var textViewBluzFiyat: TextView
        var buttonBluzSepeteEkle: Button
        var imageButtonBluzFav: ImageButton

        init {
            imageViewBluzResim=view.findViewById(R.id.imageViewBluzResim)
            textViewBluzAd=view.findViewById(R.id.textViewBluzAd)
            textViewBluzFiyat=view.findViewById(R.id.textViewBluzFiyat)
            buttonBluzSepeteEkle=view.findViewById(R.id.buttonBluzSepeteEkle)
            imageButtonBluzFav=view.findViewById(R.id.imageButtonBluzFav)
        }


    }
}