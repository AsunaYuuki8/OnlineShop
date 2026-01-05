package com.example.onlineshop.data

import com.google.firebase.database.*
import android.util.Log

object FirebaseDataSource {

    private val database = FirebaseDatabase.getInstance().reference

    fun listenProducts(onUpdate: (List<Product>) -> Unit) {
        database.child("products").addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val productList = mutableListOf<Product>()
                for (child in snapshot.children) {
                    val product = child.getValue(Product::class.java)
                    product?.let { productList.add(it) }
                }
                onUpdate(productList)
            }

            override fun onCancelled(error: DatabaseError) {
                Log.e("Firebase", "Database error: ${error.message}")
            }
        })
    }
}
