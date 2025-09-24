package com.example.milora.adapter

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.navigation.Navigation
import androidx.recyclerview.widget.RecyclerView
import com.example.milora.dataClass.KategorilerSınıf
import com.example.milora.R

class KategorilerAdapter(private val mContext: Context, private val kategorilerListesi:List<KategorilerSınıf>):
    RecyclerView.Adapter<KategorilerAdapter.CardTasarimTutucu>() {
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CardTasarimTutucu {
        val tasarim= LayoutInflater.from(mContext).inflate(R.layout.card_kategori_tasarim,parent,false)
        return CardTasarimTutucu(tasarim)

    }

    override fun onBindViewHolder(holder: CardTasarimTutucu, position: Int) {
        val kategori=kategorilerListesi[position]
        holder.textViewKategoriAd.text=kategori.kategoriAd
        holder.imageViewKategoriResim.setImageResource(mContext.resources.getIdentifier(kategori.kategoriResim,"drawable",mContext.packageName))


    }

    override fun getItemCount(): Int {
        return kategorilerListesi.size

    }

    inner class CardTasarimTutucu(view: View): RecyclerView.ViewHolder(view){
        var imageViewKategoriResim: ImageView
        var textViewKategoriAd: TextView

        init {
            imageViewKategoriResim=view.findViewById(R.id.imageViewKategoriResim)
            textViewKategoriAd=view.findViewById(R.id.textViewKategoriAd)
            itemView.setOnClickListener {
                val position=adapterPosition
                if (position!= RecyclerView.NO_POSITION) {
                    val kategoriler = kategorilerListesi[position]
                    if (kategoriler.kategoriAd == "ELBİSE") {
                        Navigation.findNavController(it).navigate(R.id.action_anaSayfaFragment_to_elbiseFragment)
                    }
                    if (kategoriler.kategoriAd == "ETEK VE ŞORT") {
                        Navigation.findNavController(it).navigate(R.id.action_anaSayfaFragment_to_etekSortFragment)
                    }
                    if (kategoriler.kategoriAd == "BLUZ") {
                        Navigation.findNavController(it).navigate(R.id.action_anaSayfaFragment_to_bluzFragment)
                    }
                    if (kategoriler.kategoriAd == "PANTOLON") {
                        Navigation.findNavController(it).navigate(R.id.action_anaSayfaFragment_to_pantolonFragment)
                    }
                    if (kategoriler.kategoriAd == "TİŞÖRT") {
                        Navigation.findNavController(it).navigate(R.id.action_anaSayfaFragment_to_tisortFragment)
                    }

                }

                else{
                    return@setOnClickListener
                }

            }

        }


    }

}