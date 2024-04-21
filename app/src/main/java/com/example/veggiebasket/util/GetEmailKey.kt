package com.example.veggiebasket.util

object GetEmailKey {
    fun emailKey(emailAddress: String): String {
        val parts = emailAddress.split("@")
        return parts[0]
    }
}