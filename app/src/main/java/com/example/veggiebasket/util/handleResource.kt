package com.example.veggiebasket.util

import com.example.veggiebasket.user.shopping.presentation.fragment.homescreen.domain.util.CategoryResource


fun handleResource(resource: CategoryResource<*>, onSuccess: (data: Any) -> Unit) {
    when (resource) {
        is CategoryResource.Error -> {
            // Handle error state
        }
        is CategoryResource.Loading -> {
            // Handle loading state
        }
        is CategoryResource.Success<*> -> {
            resource.data?.let { onSuccess(it) }
        }
    }
}