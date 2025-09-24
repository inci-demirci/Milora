package com.example.milora.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.StaggeredGridLayoutManager
import com.example.milora.R
import com.example.milora.adapter.EtekSortAdapter
import com.example.milora.dataClass.etekSortSınıf
import com.example.milora.databinding.FragmentEtekSortBinding

class etekSortFragment : Fragment() {
    private lateinit var binding: FragmentEtekSortBinding
    private lateinit var etekSortArrayList: ArrayList<etekSortSınıf>
    private lateinit var adapter: EtekSortAdapter


    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        binding = FragmentEtekSortBinding.inflate(inflater, container, false)
        binding.rvEtekSort.setHasFixedSize(true)
        binding.rvEtekSort.layoutManager =
            StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL)
        val e1= etekSortSınıf("Mini Şort Etek","etek1",200)
        val e2=etekSortSınıf("Uzun Yırtmaçlı Etek","etek2",300)
        val e3=etekSortSınıf("Likralı Etek","etek3",150)
        val e4=etekSortSınıf("Saten Etek","etek4",450)
        val e5=etekSortSınıf("Şort Etek","etek5",400)
        val e6=etekSortSınıf("Kot Şort","sort1",600)
        val e7=etekSortSınıf("Yüksek Bel Pileli Şort","sort2",510)
        val e8=etekSortSınıf("Gri Kot Şort","sort3",450)
        val e9=etekSortSınıf("Mom Denim Şort","sort4",700)
        val e10=etekSortSınıf("Kemerli Mom Kalıp Şort","sort5",550)
        etekSortArrayList= ArrayList<etekSortSınıf>()
        etekSortArrayList.add(e1)
        etekSortArrayList.add(e2)
        etekSortArrayList.add(e3)
        etekSortArrayList.add(e4)
        etekSortArrayList.add(e5)
        etekSortArrayList.add(e6)
        etekSortArrayList.add(e7)
        etekSortArrayList.add(e8)
        etekSortArrayList.add(e9)
        etekSortArrayList.add(e10)

        adapter= EtekSortAdapter(this.requireContext(), etekSortArrayList)
        binding.rvEtekSort.adapter=adapter
        return binding.root
    }


}