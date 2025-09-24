package com.example.milora.fragment

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.StaggeredGridLayoutManager
import com.example.milora.R
import com.example.milora.adapter.TisortAdapter
import com.example.milora.dataClass.TisortSınıf
import com.example.milora.databinding.FragmentTisortBinding

class tisortFragment : Fragment() {
    private lateinit var binding: FragmentTisortBinding
    private lateinit var tisortArrayList: ArrayList<TisortSınıf>
    private lateinit var adapter: TisortAdapter


    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        binding= FragmentTisortBinding.inflate(inflater,container,false)
        binding.rvTisort.setHasFixedSize(true)
        binding.rvTisort.layoutManager = StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL)
        val t1= TisortSınıf("Oversize Basic Tişört", "tisort1", 200)
        val t2=TisortSınıf("Siyah Oversize Tişört","tisort2",240)
        val t3=TisortSınıf("Baskılı Oversize Tişört","tisort3",280)
        val t4=TisortSınıf("Amor Baskılı Tişört","tisort4",300)
        val t5=TisortSınıf("Kare Yaka Tişört","tisort5",130)
        val t6=TisortSınıf("V Yaka Tişört","tisort6",330)
        val t7=TisortSınıf("Vintage Baskılı Tişört","tisort7",260)
        val t8=TisortSınıf("Baskılı Tişört","tisort8",250)
        val t9=TisortSınıf("Sunny Mood Baskılı Tişört","tisort9",220)
        val t10=TisortSınıf("Thousand Baskılı Tişört","tisort10",250)

        tisortArrayList= ArrayList<TisortSınıf>()
        tisortArrayList.add(t1)
        tisortArrayList.add(t2)
        tisortArrayList.add(t3)
        tisortArrayList.add(t4)
        tisortArrayList.add(t5)
        tisortArrayList.add(t6)
        tisortArrayList.add(t7)
        tisortArrayList.add(t8)
        tisortArrayList.add(t9)
        tisortArrayList.add(t10)

        adapter= TisortAdapter(this.requireContext(),tisortArrayList)
        binding.rvTisort.adapter=adapter
        return binding.root
    }


}