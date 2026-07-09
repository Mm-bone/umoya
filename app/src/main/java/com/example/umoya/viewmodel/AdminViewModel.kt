package com.example.umoya.viewmodel

import android.content.Context
import android.widget.Toast
import com.example.umoya.models.Order
import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.database.ValueEventListener

class AdminViewModel(var context: Context) {
    private val dbRef = FirebaseDatabase.getInstance().getReference("Orders")

    fun getAllOrders(onResult: (List<Order>) -> Unit) {
        dbRef.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(snapshot: DataSnapshot) {
                val ordersList = mutableListOf<Order>()
                for (orderSnapshot in snapshot.children) {
                    val order = orderSnapshot.getValue(Order::class.java)
                    if (order != null) {
                        ordersList.add(order)
                    }
                }
                onResult(ordersList)
            }

            override fun onCancelled(error: DatabaseError) {
                Toast.makeText(context, "Error fetching orders: ${error.message}", Toast.LENGTH_SHORT).show()
            }
        })
    }

    fun updateOrderStatus(orderID: String, newStatus: String) {
        dbRef.child(orderID).child("status").setValue(newStatus)
            .addOnSuccessListener {
                Toast.makeText(context, "Order status updated to $newStatus", Toast.LENGTH_SHORT).show()
            }
            .addOnFailureListener {
                Toast.makeText(context, "Failed to update status", Toast.LENGTH_SHORT).show()
            }
    }
}
