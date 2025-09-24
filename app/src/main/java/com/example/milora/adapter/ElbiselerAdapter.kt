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
import com.example.milora.dataClass.ElbiseSınıf
import com.example.milora.R
import com.example.milora.database.Favorilerdao
import com.example.milora.database.Sepetdao
import com.example.milora.database.VeriTabaniYardimcisi

class ElbiselerAdapter(private val mContext: Context, private val elbiselerListesi:List<ElbiseSınıf>):
    RecyclerView.Adapter<ElbiselerAdapter.cardElbiselerTasarimTutucu>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): cardElbiselerTasarimTutucu {
        val tasarim= LayoutInflater.from(mContext).inflate(R.layout.card_elbise_tasarim,parent,false)
        return cardElbiselerTasarimTutucu(tasarim)

    }

    override fun onBindViewHolder(holder: cardElbiselerTasarimTutucu, position: Int) {
        val elbise=elbiselerListesi[position]
        holder.textViewElbiseAd.text=elbise.elbiseAd
        holder.textViewElbiseFiyat.text="${elbise.elbiseFiyat} TL"
        holder.imageViewElbiseResim.setImageResource(mContext.resources.getIdentifier(elbise.elbiseResimAd,"drawable",mContext.packageName))

        val vt= VeriTabaniYardimcisi(mContext)
        holder.buttonElbiseSepeteEkle.setOnClickListener{
            val basarili=Sepetdao().sepeteUrunEkle(vt,elbise.elbiseAd,elbise.elbiseFiyat,elbise.elbiseResimAd)
            if (basarili== Sepetdao().sepeteUrunEkle(vt,elbise.elbiseAd,elbise.elbiseFiyat,elbise.elbiseResimAd)){
                Toast.makeText(mContext,"Ürün sepete eklendi",Toast.LENGTH_SHORT).show()
            }
            else{
                Toast.makeText(mContext,"Sepete eklenirken hata oluştu",Toast.LENGTH_SHORT).show()
            }
        }
        holder.imageButtonElbiseFav.setOnClickListener{
            val basarili= Favorilerdao().favorilereUrunEkle(vt,elbise.elbiseAd,elbise.elbiseFiyat,elbise.elbiseResimAd)
            if (basarili== Favorilerdao().favorilereUrunEkle(vt,elbise.elbiseAd,elbise.elbiseFiyat,elbise.elbiseResimAd)){
                Toast.makeText(mContext,"Ürün favorilere eklendi",Toast.LENGTH_SHORT).show()
            }
            else{
                Toast.makeText(mContext,"Favorilere eklenirken hata oluştu",Toast.LENGTH_SHORT).show()

            }

        }


    }

    override fun getItemCount(): Int {
        return elbiselerListesi.size


    }

    inner class cardElbiselerTasarimTutucu(view: View): RecyclerView.ViewHolder(view){
        var imageViewElbiseResim: ImageView
        var textViewElbiseAd: TextView
        var textViewElbiseFiyat: TextView
        var buttonElbiseSepeteEkle: Button
        var imageButtonElbiseFav: ImageButton

        init {
            imageViewElbiseResim=view.findViewById(R.id.imageViewElbiseResim)
            textViewElbiseAd=view.findViewById(R.id.textViewElbiseAd)
            textViewElbiseFiyat=view.findViewById(R.id.textViewElbiseFiyat)
            buttonElbiseSepeteEkle=view.findViewById(R.id.buttonElbiseSepeteEkle)
            imageButtonElbiseFav=view.findViewById(R.id.imageButtonElbiseFav)
        }
    }


}