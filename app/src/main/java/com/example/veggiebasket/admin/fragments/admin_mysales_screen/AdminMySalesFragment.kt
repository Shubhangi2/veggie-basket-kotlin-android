package com.example.veggiebasket.admin.fragments.admin_mysales_screen

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.activityViewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.veggiebasket.R
import com.example.veggiebasket.admin.fragments.admin_mysales_screen.data.MySalesData
import com.example.veggiebasket.admin.fragments.admin_mysales_screen.presentation.MySalesAdapter
import com.example.veggiebasket.databinding.FragmentAdminMySalesBinding
import com.example.veggiebasket.user.shopping.presentation.fragment.homescreen.domain.util.CategoryResource
import com.example.veggiebasket.user.shopping.presentation.fragment.homescreen.presentation.viewmodel.ProductDetailViewModel


class AdminMySalesFragment : Fragment() {
    private lateinit var binding: FragmentAdminMySalesBinding
    private val viewmodel: ProductDetailViewModel by activityViewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding  = FragmentAdminMySalesBinding.inflate(inflater)

        viewmodel.getMySales()
        viewmodel.getMySales.observe(viewLifecycleOwner){
            when(it){
                is CategoryResource.Error ->{

                }
                is CategoryResource.Loading -> {

                }
                is CategoryResource.Success -> {

                    updateUi(it.data)

                }
            }
        }

        return binding.root
    }

    private fun updateUi(data : ArrayList<MySalesData>){
        binding.apply {
            recyclerViewMySalesAdmin.layoutManager = LinearLayoutManager(requireContext())
            recyclerViewMySalesAdmin.adapter = MySalesAdapter(requireContext(), data)
        }
    }

}