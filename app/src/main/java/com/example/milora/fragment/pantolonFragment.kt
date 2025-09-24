package com.example.milora.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.StaggeredGridLayoutManager
import com.example.milora.R
import com.example.milora.adapter.PantolonAdapter
import com.example.milora.dataClass.PantolonSınıf
import com.example.milora.databinding.FragmentPantolonBinding

class pantolonFragment : Fragment() {
    private lateinit var binding: FragmentPantolonBinding
    private lateinit var pantolonArrayList: ArrayList<PantolonSınıf>
    private lateinit var adapter: PantolonAdapter


    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        binding = FragmentPantolonBinding.inflate(inflater, container, false)
        binding.rvPantolon.setHasFixedSize(true)
        binding.rvPantolon.layoutManager = StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL)

        val p1= PantolonSınıf("İspanyol Paça Pantolon","pantolon1",460)
        val p2=PantolonSınıf("Palazzo Pantolon","pantolon2",390)
        val p3=PantolonSınıf("Kemerli Kumaş Pantolon","pantolon3",400)
        val p4=PantolonSınıf("Yüksek Bel Salaş Pantolon","pantolon4",650)
        val p5=PantolonSınıf("Yüksek Bel Pantolon","pantolon5",480)
        val p6=PantolonSınıf("Yüksek Bel Salaş Pantolon","pantolon6",680)
        val p7=PantolonSınıf("Beyaz Keten Pantolon","pantolon7",350)
        val p8=PantolonSınıf("Bol Paça Pantolon","pantolon8",500)
        val p9=PantolonSınıf("Dar Paça Pantolon","pantolon9",550)
        val p10=PantolonSınıf("Mom Jean","pantolon10",700)

        pantolonArrayList= ArrayList<PantolonSınıf>()
        pantolonArrayList.add(p1)
        pantolonArrayList.add(p2)
        pantolonArrayList.add(p3)
        pantolonArrayList.add(p4)
        pantolonArrayList.add(p5)
        pantolonArrayList.add(p6)
        pantolonArrayList.add(p7)
        pantolonArrayList.add(p8)
        pantolonArrayList.add(p9)
        pantolonArrayList.add(p10)
        adapter= PantolonAdapter(this.requireContext(),pantolonArrayList)
        binding.rvPantolon.adapter=adapter
        return binding.root

    }


}