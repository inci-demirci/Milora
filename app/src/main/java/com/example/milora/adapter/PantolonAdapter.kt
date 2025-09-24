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
import com.example.milora.dataClass.PantolonSınıf
import com.example.milora.R
import com.example.milora.database.Favorilerdao
import com.example.milora.database.Sepetdao
import com.example.milora.database.VeriTabaniYardimcisi

class PantolonAdapter(private val mContext: Context, private val PantolonListesi:List<PantolonSınıf>):
    RecyclerView.Adapter<PantolonAdapter.cardPantolonTasarimTutucu>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): cardPantolonTasarimTutucu {
        val tasarim= LayoutInflater.from(mContext).inflate(R.layout.card_pantolon_tasarim,parent,false)
        return cardPantolonTasarimTutucu(tasarim)

    }

    override fun onBindViewHolder(holder: cardPantolonTasarimTutucu, position: Int) {
        val pantolon=PantolonListesi[position]
        holder.textViewPantolonAd.text=pantolon.pantolonAd
        holder.textViewPantolonFiyat.text="${pantolon.pantolonFiyat} TL"
        holder.imageViewPantolonResim.setImageResource(mContext.resources.getIdentifier(pantolon.pantolonResimAd,"drawable",mContext.packageName))
        val vt= VeriTabaniYardimcisi(mContext)
        holder.buttonPantolonSepeteEkle.setOnClickListener{
            val basarili=Sepetdao().sepeteUrunEkle(vt,pantolon.pantolonAd,pantolon.pantolonFiyat,pantolon.pantolonResimAd)
            if(basarili== Sepetdao().sepeteUrunEkle(vt,pantolon.pantolonAd,pantolon.pantolonFiyat,pantolon.pantolonResimAd)){
                Toast.makeText(mContext,"Ürün sepete eklendi",Toast.LENGTH_SHORT).show()
            }
            else{
                Toast.makeText(mContext,"Sepete eklenirken hata oluştu",Toast.LENGTH_SHORT).show()
            }
        }
        holder.imageButtonPantolonFav.setOnClickListener{
            val basarili= Favorilerdao().favorilereUrunEkle(vt,pantolon.pantolonAd,pantolon.pantolonFiyat,pantolon.pantolonResimAd)
            if (basarili== Favorilerdao().favorilereUrunEkle(vt,pantolon.pantolonAd,pantolon.pantolonFiyat,pantolon.pantolonResimAd)){
                Toast.makeText(mContext,"Ürün favorilere eklendi",Toast.LENGTH_SHORT).show()
            }
            else{
                Toast.makeText(mContext,"Favorilere eklenirken hata oluştu",Toast.LENGTH_SHORT).show()

            }

        }


    }

    override fun getItemCount(): Int {
        return PantolonListesi.size
    }

    inner class cardPantolonTasarimTutucu(view: View): RecyclerView.ViewHolder(view){
        var imageViewPantolonResim: ImageView
        var textViewPantolonAd: TextView
        var textViewPantolonFiyat: TextView
        var buttonPantolonSepeteEkle: Button
        var imageButtonPantolonFav: ImageButton

        init {
            imageViewPantolonResim=view.findViewById(R.id.imageViewPantolonResim)
            textViewPantolonAd=view.findViewById(R.id.textViewPantolonAd)
            textViewPantolonFiyat=view.findViewById(R.id.textViewPantolonFiyat)
            buttonPantolonSepeteEkle=view.findViewById(R.id.buttonPantolonSepeteEkle)
            imageButtonPantolonFav=view.findViewById(R.id.imageButtonPantolonFav)
        }

    }

}