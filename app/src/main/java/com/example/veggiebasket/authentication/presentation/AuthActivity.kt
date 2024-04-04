package com.example.veggiebasket.authentication.presentation

import android.content.Context
import android.content.res.Configuration
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.veggiebasket.databinding.ActivityAuthBinding
import com.example.veggiebasket.util.LanguageUtils
import dagger.hilt.android.AndroidEntryPoint
;
import java.util.Locale

@AndroidEntryPoint
class AuthActivity : AppCompatActivity() {
    val binding : ActivityAuthBinding by lazy {
        ActivityAuthBinding.inflate(layoutInflater)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(binding.root)

        val language = LanguageUtils.getSavedLanguage(this)
        LanguageUtils.setLocale(this, language)

    }
//
//    private fun getSavedLanguage(): String {
//        val sharedPreferences = getSharedPreferences("MyPrefs", Context.MODE_PRIVATE)
//        return sharedPreferences.getString("language", "en") ?: "en"
//    }
//
//    private fun setLocale(languageCode: String) {
//        val locale = Locale(languageCode)
//        Locale.setDefault(locale)
//
//        val resources = resources
//        val configuration = Configuration(resources.configuration)
//        configuration.setLocale(locale)
//        resources.updateConfiguration(configuration, resources.displayMetrics)
//    }
}