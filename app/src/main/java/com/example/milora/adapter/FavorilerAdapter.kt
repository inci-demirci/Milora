package com.example.milora.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.RecyclerView
import com.example.milora.database.FavorilerDataClass
import com.example.milora.R
import com.example.milora.database.Favorilerdao
import com.example.milora.database.VeriTabaniYardimcisi

class FavorilerAdapter(private val mContext: Context, private val favorilerListesi:MutableList<FavorilerDataClass>):
    RecyclerView.Adapter<FavorilerAdapter.cardFavorilerTasarimTutucu>() {

        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): cardFavorilerTasarimTutucu {
            val view = LayoutInflater.from(mContext)
                .inflate(R.layout.card_favoriler_tasarim, parent, false)
            return cardFavorilerTasarimTutucu(view)


        }

    override fun onBindViewHolder(holder: cardFavorilerTasarimTutucu, position: Int) {
        val favoriler=favorilerListesi[position]
        holder.textViewFavorilerAd.text=favoriler.favoriler_urun_ad
        holder.textViewFavorilerFiyat.text="${favoriler.favoriler_urun_fiyat} TL"
        holder.imageViewFavorilerResim.setImageResource(mContext.resources.getIdentifier(favoriler.favoriler_urun_resim,"drawable",mContext.packageName))
        holder.imageButtonFavorilerSil.setOnClickListener{
            val favoriler=favorilerListesi[position]
            val vt= VeriTabaniYardimcisi(mContext)
            val dao= Favorilerdao()
            val silindiMi=dao.favorilerUrunSil(vt,favoriler.favoriler_urun_id)
            if (silindiMi){
                ürünSil(position)
                Toast.makeText(mContext,"Ürün favorilerden silindi", Toast.LENGTH_SHORT).show()


            }

        }

    }

    override fun getItemCount(): Int {
        return favorilerListesi.size
    }
    fun ürünSil(position: Int){
        favorilerListesi.removeAt(position)
        notifyItemRemoved(position)
        notifyItemRangeChanged(position,favorilerListesi.size)
    }

    inner class cardFavorilerTasarimTutucu(view: View) : RecyclerView.ViewHolder(view) {
        var imageViewFavorilerResim: ImageView = itemView.findViewById(R.id.imageViewFavorilerResim)
        var textViewFavorilerAd: TextView = itemView.findViewById(R.id.textViewFavorilerAd)
        var textViewFavorilerFiyat: TextView = itemView.findViewById(R.id.textViewFavorilerFiyat)
        var imageButtonFavorilerSil: ImageButton = itemView.findViewById(R.id.imageButtonFavorilerSil)

        init {
            imageViewFavorilerResim=view.findViewById(R.id.imageViewFavorilerResim)
            textViewFavorilerAd=view.findViewById(R.id.textViewFavorilerAd)
            textViewFavorilerFiyat=view.findViewById(R.id.textViewFavorilerFiyat)
            imageButtonFavorilerSil=view.findViewById(R.id.imageButtonFavorilerSil)

        }


    }
}