package com.example.milora.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.StaggeredGridLayoutManager
import com.example.milora.R
import com.example.milora.adapter.FavorilerAdapter
import com.example.milora.database.Favorilerdao
import com.example.milora.database.VeriTabaniYardimcisi
import com.example.milora.databinding.FragmentFavorilerBinding

class favorilerFragment : Fragment() {
    private lateinit var binding: FragmentFavorilerBinding
    private lateinit var adapter: FavorilerAdapter


    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        binding = FragmentFavorilerBinding.inflate(inflater, container, false)

        val vt= VeriTabaniYardimcisi(requireContext())
        val favorilerdao= Favorilerdao()
        val favorilerListesi=favorilerdao.favorilerUrunleriniGetir(vt)

        adapter= FavorilerAdapter(requireContext(),favorilerListesi)
        binding.rvFavoriler.layoutManager= StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL)
        binding.rvFavoriler.adapter=adapter


        return binding.root
    }


}