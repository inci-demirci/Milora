package com.example.milora.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.StaggeredGridLayoutManager
import com.example.milora.adapter.KategorilerAdapter
import com.example.milora.dataClass.KategorilerSınıf
import com.example.milora.databinding.FragmentAnaSayfaBinding

class anaSayfaFragment : Fragment() {
    private lateinit var binding: FragmentAnaSayfaBinding
    private lateinit var kategorilerArrayList:ArrayList<KategorilerSınıf>
    private lateinit var adapter: KategorilerAdapter


    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        binding = FragmentAnaSayfaBinding.inflate(inflater, container, false)
        binding.rv.setHasFixedSize(true)
        binding.rv.layoutManager =
            StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL)
        val k1= KategorilerSınıf("ELBİSE", "elbise")
        val k2= KategorilerSınıf("ETEK VE ŞORT", "etek")
        val k3= KategorilerSınıf("BLUZ", "bluz")
        val k4= KategorilerSınıf("PANTOLON", "pantolon")
        val k5= KategorilerSınıf("TİŞÖRT", "tisort")
        kategorilerArrayList= ArrayList<KategorilerSınıf>()
        kategorilerArrayList.add(k1)
        kategorilerArrayList.add(k2)
        kategorilerArrayList.add(k3)
        kategorilerArrayList.add(k4)
        kategorilerArrayList.add(k5)

        adapter= KategorilerAdapter(this.requireContext(), kategorilerArrayList)
        binding.rv.adapter=adapter

        return binding.root
    }


}