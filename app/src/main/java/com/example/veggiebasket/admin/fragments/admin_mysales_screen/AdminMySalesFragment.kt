package com.example.veggiebasket.admin.fragments.admin_mysales_screen

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import com.example.veggiebasket.R
import com.example.veggiebasket.databinding.FragmentAdminMySalesBinding


class AdminMySalesFragment : Fragment() {
    private lateinit var binding: FragmentAdminMySalesBinding

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding  = FragmentAdminMySalesBinding.inflate(inflater)



        return binding.root
    }

}