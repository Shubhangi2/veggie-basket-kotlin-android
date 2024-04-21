package com.example.veggiebasket.admin.fragments.admin_mysales_screen.presentation

import android.content.Context
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.veggiebasket.R
import com.example.veggiebasket.admin.fragments.admin_mysales_screen.data.MySalesData
import com.example.veggiebasket.databinding.MySalesSinglerowBinding
import com.example.veggiebasket.databinding.SingleOrderLayoutBinding
import com.example.veggiebasket.user.shopping.presentation.fragment.homescreen.data.MyOrderData
import com.example.veggiebasket.user.shopping.presentation.fragment.orderscreen.MyOrderMainAdapter

class MySalesAdapter(
    private val context: Context,
    val list: ArrayList<MySalesData>
): RecyclerView.Adapter<MySalesAdapter.myViewHolder>()  {


    inner class myViewHolder(itemView: View): RecyclerView.ViewHolder(itemView){
        private val binding = MySalesSinglerowBinding.bind(itemView)
        fun bind(product: MySalesData){
            binding.apply {
                date5.text = "${context.getString(R.string.productOrderedOn)} ${product.date}"
                name5.text = product.name
                price5.text = "${context.getString(R.string.price)} : ₹${product.price}"
                quantity5.text = "${context.getString(R.string.quantity)}: ${product.qty}"
                totalAmount5.text = "₹${product.qty.toInt() * product.price.toInt()}"
                DeliveryAt.text = "${context.getString(R.string.soldby)}: ${product.sellerName}"


                val imageUrlMap = product.imageUrl

                // Load the first image URL if it exists
                val firstImageUrl = imageUrlMap.values.firstOrNull()
                if (firstImageUrl != null) {
                    Glide.with(itemView)
                        .load(firstImageUrl)
                        .into(binding.imageView25)
                }

            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): myViewHolder {
        val binding = MySalesSinglerowBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return myViewHolder(binding.root)
    }

    override fun getItemCount(): Int {
       return list.size
    }

    override fun onBindViewHolder(holder: myViewHolder, position: Int) {
        val product = list.get(position)
        holder.bind(product)
    }


}