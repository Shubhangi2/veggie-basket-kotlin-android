package com.example.veggiebasket.util

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class languageViewModel: ViewModel() {

    val type = MutableLiveData<String>()

    fun setLanguage(language: String){
        type.value = language
    }
}