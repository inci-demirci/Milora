package com.example.milora.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.StaggeredGridLayoutManager
import com.example.milora.R
import com.example.milora.adapter.SepetAdapter
import com.example.milora.database.Sepetdao
import com.example.milora.database.VeriTabaniYardimcisi
import com.example.milora.databinding.FragmentSepetBinding

class sepetFragment : Fragment() {
    private lateinit var binding: FragmentSepetBinding
    private lateinit var adapter: SepetAdapter


    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        binding = FragmentSepetBinding.inflate(inflater, container, false)

        val vt= VeriTabaniYardimcisi(requireContext())
        val sepetdao= Sepetdao()
        val sepetListesi=sepetdao.sepetUrunleriniGetir(vt)


        adapter= SepetAdapter(requireContext(),sepetListesi)
        binding.rvSepet.layoutManager= StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL)
        binding.rvSepet.adapter=adapter


        return binding.root
    }

}