package com.example.milora.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.StaggeredGridLayoutManager
import com.example.milora.R
import com.example.milora.adapter.BluzAdapter
import com.example.milora.dataClass.BluzSınıf
import com.example.milora.databinding.FragmentBluzBinding

class bluzFragment : Fragment() {
    private lateinit var binding: FragmentBluzBinding
    private lateinit var bluzArrayList: ArrayList<BluzSınıf>
    private lateinit var adapter: BluzAdapter

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        binding = FragmentBluzBinding.inflate(inflater, container, false)
        binding.rvBluz.setHasFixedSize(true)
        binding.rvBluz.layoutManager = StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL)

        val b1= BluzSınıf("Omzu Açık Büzgülü Bluz","bluz1",500)
        val b2=BluzSınıf("Beyaz Askılı Bluz","bluz2",280)
        val b3=BluzSınıf("Fiyonklu Likralı Crop","bluz3",300)
        val b4=BluzSınıf("Ön Büküm Askılı Crop","bluz4",230)
        val b5=BluzSınıf("Straplez Bluz","bluz5",250)
        val b6=BluzSınıf("Kare Yaka Kısa Kollu Bluz","bluz6",130)
        val b7=BluzSınıf("Gold Detaylı Bluz","bluz7",260)
        val b8=BluzSınıf("Yan Büzgülü Bluz","bluz8",320)
        val b9=BluzSınıf("Kolları Tül Detaylı Bluz","bluz9",280)
        val b10=BluzSınıf("Boyundan Bağlamalı Bluz","bluz10",480)
        bluzArrayList= ArrayList<BluzSınıf>()
        bluzArrayList.add(b1)
        bluzArrayList.add(b2)
        bluzArrayList.add(b3)
        bluzArrayList.add(b4)
        bluzArrayList.add(b5)
        bluzArrayList.add(b6)
        bluzArrayList.add(b7)
        bluzArrayList.add(b8)
        bluzArrayList.add(b9)
        bluzArrayList.add(b10)
        adapter= BluzAdapter(this.requireContext(),bluzArrayList)
        binding.rvBluz.adapter=adapter
        return binding.root
    }


}