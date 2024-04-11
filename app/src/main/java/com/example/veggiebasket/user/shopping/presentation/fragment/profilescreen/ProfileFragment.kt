package com.example.veggiebasket.user.shopping.presentation.fragment.profilescreen

import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.fragment.app.activityViewModels

import androidx.fragment.app.viewModels
import androidx.lifecycle.Observer
import androidx.lifecycle.ViewModelProvider
import androidx.navigation.fragment.findNavController
import com.example.veggiebasket.R
import com.example.veggiebasket.authentication.presentation.AuthActivity
import com.example.veggiebasket.databinding.FragmentProfileBinding
import com.example.veggiebasket.user.shopping.presentation.fragment.homescreen.domain.util.CategoryResource
import com.example.veggiebasket.user.shopping.presentation.fragment.homescreen.presentation.viewmodel.HomeViewModel
import com.example.veggiebasket.user.shopping.presentation.fragment.homescreen.presentation.viewmodel.ProductDetailViewModel
import com.example.veggiebasket.user.shopping.presentation.fragment.profilescreen.data.PersonalData
import com.example.veggiebasket.user.shopping.presentation.fragment.profilescreen.viewmodels.LogoutViewmodel
import com.example.veggiebasket.user.shopping.presentation.fragment.profilescreen.viewmodels.PersonalDetailViewModel
import com.example.veggiebasket.util.languageViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ProfileFragment: Fragment() {

    private lateinit var binding: FragmentProfileBinding
    private val logoutVM by viewModels<LogoutViewmodel>()
    private val viewmodel: PersonalDetailViewModel by activityViewModels()
    private lateinit var sharedPreferences: SharedPreferences



    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        binding = FragmentProfileBinding.inflate(inflater)
        
        
        return binding.root
               
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        (requireActivity() as AppCompatActivity).supportActionBar?.title = getString(R.string.myaccount)

        viewmodel.type.observe(viewLifecycleOwner){
            updateLanguageUi()
        }


        sharedPreferences = requireActivity().getSharedPreferences("MyPrefs", Context.MODE_PRIVATE)
        viewmodel.getProfileData()
        viewmodel.getProfileData.observeForever{resource->
            when(resource){
                is CategoryResource.Error -> {
                    Toast.makeText(requireContext(), resource.message, Toast.LENGTH_SHORT).show()

                }
                is CategoryResource.Loading -> {

                }
                is CategoryResource.Success -> {
                    val details = resource.data
                    updateUi(details)
                }
            }
        }

        logoutVM.showDialogLiveData.observe(viewLifecycleOwner, Observer { showDialog ->
            if (showDialog) {
                showLogoutDialog()
            } else {
                // Handle dialog dismissal if necessary
            }
        })
        
        binding.apply {
            editPersonalDetails.setOnClickListener{
                findNavController().navigate(R.id.action_profileFragment_to_personalDetailsFragment)
            }



            consLanguage.setOnClickListener{
                showLanguageSelectionDialog()
            }
            
            consMyaddress.setOnClickListener{
                findNavController().navigate(R.id.action_profileFragment_to_myAddressFragment)
            }
            
            privacypolicy.setOnClickListener{
                findNavController().navigate(R.id.action_profileFragment_to_privacyPolicyFragment)
            }
            
            termsandconditions.setOnClickListener{
                findNavController().navigate(R.id.action_profileFragment_to_termsFragment)
            }
            
            constLogout.setOnClickListener{
                logoutVM.showDialog()
            }

        }
    }


    private fun showLogoutDialog() {
        AlertDialog.Builder(requireContext())
            .setTitle("${getString(R.string.logout)}")
            .setMessage("${getString(R.string.reallylogout)}")
            .setPositiveButton("${getString(R.string.yes)}") { _, _ ->
                // Handle logout
                logoutVM.logout()
                logoutVM.hideDialog()
                startActivity(Intent(requireActivity(), AuthActivity::class.java))
                requireActivity().finish()
            }
            .setNegativeButton("${getString(R.string.no)}") { dialog, _ ->
                // Dismiss the dialog
                dialog.dismiss()
                logoutVM.hideDialog()
            }
            .setCancelable(false)
            .show()
    }

    private fun updateUi(details: PersonalData){
        binding.apply {
            profileName.text= "${getString(R.string.hello)}, ${details.name}"
            profileEmail.text = "${getString(R.string.email)} : ${details.email}"
            profileNumber.text =  "${getString(R.string.phone)} : ${details.phone}"
        }
    }

    private fun showLanguageSelectionDialog() {
        val languages = arrayOf("English", "Hindi")

        AlertDialog.Builder(requireContext())
            .setTitle("${getString(R.string.selectLanguage)}")
            .setItems(languages) { _, which ->
                val selectedLanguage = if (which == 0) "en" else "hi" // "en" for English, "hi" for Hindi
                changeLanguage(selectedLanguage)
                viewmodel.setLanguage(selectedLanguage)
            }
            .show()
    }


    private fun changeLanguage(languageCode: String) {

        val editor = sharedPreferences.edit()
        editor.putString("language", languageCode)
        editor.apply()

        requireActivity().recreate() // Restart activity to apply language change
    }

    private fun updateLanguageUi(){

        binding.apply {
            text1.text = getString(R.string.languageProfile)
            text2.text = getString(R.string.selectLanguageProfile)
            text12.text = getString(R.string.myaddressProfile)
            text22.text = getString(R.string.manageaddress)
            text13.text = getString(R.string.privacy)
            text23.text = getString(R.string.viewprivacypolicy)
            text51.text = getString(R.string.terms)
            text25.text = getString(R.string.viewterms)
            text14.text= getString(R.string.logout)
            text24.text = getString(R.string.viewlogout)

        }
    }
}