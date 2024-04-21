package com.example.veggiebasket.admin.fragments.admin_mysales_screen.data

data class MySalesData(
    val id: String = "",
    val name: String = "",
    val description: String = "",
    val category: String="",
    val price: String = "",
    val offerPercentage: String = "",
    val imageUrl: Map<String, String> = emptyMap(),
    val sellerName: String = "",
    val date: String = "",
    val qty: String="",
    val weight: String = "",
    val userId: String = "",
    val sellerEmail: String = ""

)