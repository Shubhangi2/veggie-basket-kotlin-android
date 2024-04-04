package com.example.veggiebasket.admin.fragments.admin_myproduct_screen.presentation.viewmodel

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.veggiebasket.admin.fragments.admin_myproduct_screen.domain.AdminMyproductRepository
import com.example.veggiebasket.authentication.domain.utils.Resource
import com.example.veggiebasket.user.shopping.presentation.fragment.homescreen.data.FetchProduct
import com.example.veggiebasket.user.shopping.presentation.fragment.homescreen.domain.util.CategoryResource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AdminMyProductViewModel @Inject constructor(
    private val repository: AdminMyproductRepository
): ViewModel() {
    private val _adminProduct= MutableLiveData<CategoryResource<ArrayList<FetchProduct>>>()
    val adminProduct : LiveData<CategoryResource<ArrayList<FetchProduct>>> = _adminProduct


    private val _removeData = MutableLiveData<CategoryResource<String>>()
    val removeData : MutableLiveData<CategoryResource<String>> = _removeData



    fun getProductDetails(){
        Log.d("abcc", "get product detail called ")
        _adminProduct.value = CategoryResource.Loading
        repository.getMyProducts().observeForever{
            _adminProduct.value = it
            Log.d("bacc", _adminProduct.value.toString())
        }
    }

    fun removeProduct(id: String){
        repository.removeDetails(id).observeForever{
            _removeData.value = it
        }
    }
}