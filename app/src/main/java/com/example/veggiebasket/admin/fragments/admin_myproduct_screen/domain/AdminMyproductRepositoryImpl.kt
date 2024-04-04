package com.example.veggiebasket.admin.fragments.admin_myproduct_screen.domain

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.veggiebasket.user.shopping.presentation.fragment.homescreen.data.FetchProduct
import com.example.veggiebasket.user.shopping.presentation.fragment.homescreen.data.MyOrderData
import com.example.veggiebasket.user.shopping.presentation.fragment.homescreen.domain.util.CategoryResource
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.DatabaseReference
import com.google.firebase.database.ValueEventListener
import javax.inject.Inject
import kotlin.coroutines.resume

class AdminMyproductRepositoryImpl @Inject constructor(
    private val dbref: DatabaseReference,
    private val auth: FirebaseAuth
) : AdminMyproductRepository {

    val currentUser= auth.currentUser?.email.toString()
    val emailkey = emailKey(currentUser)

    override fun getMyProducts(): LiveData<CategoryResource<ArrayList<FetchProduct>>> {
        val resultLiveData = MutableLiveData<CategoryResource<ArrayList<FetchProduct>>>()
        resultLiveData.value = CategoryResource.Loading

        dbref.child("Admin").child(emailkey).child("MyProducts")
            .addValueEventListener(object: ValueEventListener{
                override fun onDataChange(snapshot: DataSnapshot) {
                    val arraylist: ArrayList<FetchProduct> = arrayListOf()
                    if(snapshot.exists()){
                        for (det in snapshot.children){
                            val detail = det.getValue(FetchProduct::class.java)
                            arraylist.add(detail!!)
                        }

                        resultLiveData.value = CategoryResource.Success(arraylist)
                    }else{
                        resultLiveData.value = CategoryResource.Success(arraylist)
                    }
                }

                override fun onCancelled(error: DatabaseError) {
                    resultLiveData.value  = CategoryResource.Error(error.toString())
                }

            })

        return resultLiveData
    }

    override fun removeDetails(id: String): LiveData<CategoryResource<String>> {
        val resultLiveData = MutableLiveData<CategoryResource<String>>()
        // Use a suspendCoroutine to convert the Firebase API callback to a suspend function
        dbref.child("Admin").child(emailkey).child("MyProducts").child(id)
            .removeValue()
            .addOnCompleteListener { task ->
                if (task.isSuccessful) {

                    Log.d("cart", "item removed succesfully")
                    resultLiveData.value = CategoryResource.Success("product remove successfully")
                } else {
                    task.exception?.let { exception ->
                       resultLiveData.value = CategoryResource.Error(exception.message.toString())
                    }
                }
            }

        return resultLiveData
    }


    private fun emailKey(emailAddress: String): String {
        val parts = emailAddress.split("@")
        return parts[0]
    }
}