package com.example.milora.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.StaggeredGridLayoutManager
import com.example.milora.dataClass.ElbiseSınıf
import com.example.milora.adapter.ElbiselerAdapter
import com.example.milora.databinding.FragmentElbiseBinding

class elbiseFragment : Fragment() {
    private lateinit var binding: FragmentElbiseBinding
    private lateinit var elbiselerArrayList: ArrayList<ElbiseSınıf>
    private lateinit var adapter: ElbiselerAdapter



    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        binding = FragmentElbiseBinding.inflate(inflater, container, false)
        binding.rvElbise.setHasFixedSize(true)
        binding.rvElbise.layoutManager =
            StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL)
        val e1= ElbiseSınıf("Siyah Tül Detaylı Elbise", "elbise1", 200)
        val e2= ElbiseSınıf("Çiçekli Yırtmaçlı Elbise", "elbise2", 300)
        val e3= ElbiseSınıf("Kalın Askılı Beyaz Elbise", "elbise3", 250)
        val e4= ElbiseSınıf("Kare Yaka Mini Elbise", "elbise4", 150)
        val e5= ElbiseSınıf("Askılı Midi Boy Elbise", "elbise5", 450)
        val e6= ElbiseSınıf("Askılı Mini Elbise", "elbise6", 400)
        val e7= ElbiseSınıf("Eteği Kat Detaylı Elbise", "elbise7", 450)
        val e8= ElbiseSınıf("Polo Yaka Elbise", "elbise8", 220)
        val e9= ElbiseSınıf("Sırt İpli Askılı Elbise", "elbise9", 500)
        val e10= ElbiseSınıf("Bisiklet Yaka Elbise", "elbise10", 180)

        elbiselerArrayList= ArrayList<ElbiseSınıf>()
        elbiselerArrayList.add(e1)
        elbiselerArrayList.add(e2)
        elbiselerArrayList.add(e3)
        elbiselerArrayList.add(e4)
        elbiselerArrayList.add(e5)
        elbiselerArrayList.add(e6)
        elbiselerArrayList.add(e7)
        elbiselerArrayList.add(e8)
        elbiselerArrayList.add(e9)
        elbiselerArrayList.add(e10)


        adapter= ElbiselerAdapter(this.requireContext(), elbiselerArrayList)
        binding.rvElbise.adapter=adapter
        return binding.root


    }


}