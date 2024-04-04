package com.example.veggiebasket.admin.fragments.admin_myaccount_screen

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.viewModels
import androidx.navigation.fragment.findNavController
import com.example.veggiebasket.R
import com.example.veggiebasket.databinding.FragmentAdminEditAddressBinding
import com.example.veggiebasket.databinding.FragmentEditAddressBinding
import com.example.veggiebasket.user.shopping.presentation.fragment.profilescreen.data.AddressData
import com.example.veggiebasket.user.shopping.presentation.fragment.profilescreen.viewmodels.EditAddressViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class AdminEditAddressFragment : Fragment() {
    private lateinit var binding: FragmentAdminEditAddressBinding

    private val viewmodel by viewModels<EditAddressViewModel>()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
        binding = FragmentAdminEditAddressBinding.inflate(inflater)

        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.buttonSubmitEditAddressq.setOnClickListener{

            val name = binding.editTextNameq.text.toString()
            val addressLine1 = binding.editTextAddressLine1q.text.toString()
            val addressLine2 = binding.editTextAddressLine2q.text.toString()
            val city = binding.editTextCityq.text.toString()
            val state = binding.editTextStateq.text.toString()
            val postalCode = binding.editTextPostalCodeq.text.toString()
            val country = binding.editTextCountryq.text.toString()

            if(name.isEmpty() || addressLine1.isEmpty() || addressLine2.isEmpty() || city.isEmpty() || state.isEmpty() || postalCode.isEmpty() || country.isEmpty()){
                Toast.makeText(requireContext(), "Please fill all input filedss", Toast.LENGTH_SHORT).show()
            }else{
                val addressData = AddressData(
                    name,
                    addressLine1,
                    addressLine2,
                    city,
                    state,
                    postalCode,
                    country
                )

                viewmodel.saveAddressToFirebaseAdmin(
                    addressData,
                    onSuccess = {
                        Toast.makeText(requireContext(), "Address updated successfully", Toast.LENGTH_SHORT).show()
                        findNavController().popBackStack()
                    },
                    onFailure = {
                        Toast.makeText(requireContext(), "Failed to upload", Toast.LENGTH_SHORT).show()
                        findNavController().popBackStack()
                    }
                )


            }




        }
    }

}