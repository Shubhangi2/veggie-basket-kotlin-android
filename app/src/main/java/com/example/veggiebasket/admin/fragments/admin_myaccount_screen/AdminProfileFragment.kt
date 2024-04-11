package com.example.veggiebasket.admin.fragments.admin_myaccount_screen

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.activityViewModels
import androidx.fragment.app.viewModels
import androidx.lifecycle.Observer
import androidx.navigation.fragment.findNavController
import com.example.veggiebasket.R
import com.example.veggiebasket.authentication.presentation.AuthActivity
import com.example.veggiebasket.authentication.presentation.viewmodel.AuthViewModel
import com.example.veggiebasket.databinding.FragmentAdminProfileBinding
import com.example.veggiebasket.user.shopping.presentation.fragment.homescreen.domain.util.CategoryResource
import com.example.veggiebasket.user.shopping.presentation.fragment.profilescreen.data.PersonalData
import com.example.veggiebasket.user.shopping.presentation.fragment.profilescreen.viewmodels.LogoutViewmodel
import com.example.veggiebasket.user.shopping.presentation.fragment.profilescreen.viewmodels.PersonalDetailViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class AdminProfileFragment : Fragment() {
    private lateinit var binding: FragmentAdminProfileBinding
    private val viewmodel: PersonalDetailViewModel by activityViewModels()
    private lateinit var sharedPreferences: SharedPreferences
    private val authVM: AuthViewModel by activityViewModels()




    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        // Inflate the layout for this fragment
       binding = FragmentAdminProfileBinding.inflate(inflater)


        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        sharedPreferences = requireActivity().getSharedPreferences("MyPrefs", Context.MODE_PRIVATE)

        (requireActivity() as AppCompatActivity).supportActionBar?.title = getString(R.string.myaccount)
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



            binding.apply {
                editPersonalDetails11.setOnClickListener{
                    findNavController().navigate(R.id.action_adminProfileFragment2_to_adminnPersonalDetailsFragment)
                }

                privacypolicy11.setOnClickListener{
                    findNavController().navigate(R.id.action_adminProfileFragment2_to_privacyPolicyFragment2)
                }

                termsandconditions11.setOnClickListener{
                    findNavController().navigate(R.id.action_adminProfileFragment2_to_termsFragment2)
                }
                consMyorders11.setOnClickListener{
                    showLanguageSelectionDialog()
                }
                consMyaddress11.setOnClickListener{
                    findNavController().navigate(R.id.action_adminProfileFragment2_to_adminMyAddressFragment)
                }
                constLogout11.setOnClickListener{
                   showLogoutDialog()
                }
            }
        }
    }


    @SuppressLint("SetTextI18n")
    private fun updateUi(details: PersonalData){
        binding.apply {
            profileName11.text=  "${getString(R.string.hello)}, ${details.name}"
            profileEmail11.text = "${getString(R.string.email)} : ${details.email}"
            profileNumber11.text = "${getString(R.string.phone)} : ${details.phone}"
            editPersonalDetails11.text = getString(R.string.edit)
        }
    }


    private fun showLogoutDialog() {
        AlertDialog.Builder(requireContext())
            .setTitle("${getString(R.string.logout)}")
            .setMessage("${getString(R.string.reallylogout)}")
            .setPositiveButton("${getString(R.string.yes)}") { dialog, _ ->
                // Handle logout
               authVM.logout()
                dialog.dismiss()
                startActivity(Intent(requireActivity(), AuthActivity::class.java))
                requireActivity().finish()

            }
            .setNegativeButton("${getString(R.string.no)}") { dialog, _ ->
                // Dismiss the dialog
                dialog.dismiss()
            }
            .setCancelable(false)
            .show()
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

}