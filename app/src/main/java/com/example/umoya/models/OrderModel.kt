package com.example.umoya.models

data class Order(
    var orderID: String = "",
    var customerID: String = "",
    var customerName: String = "",
    var customerPhone: String = "",
    var liters: String = "",
    var amount: String = "",
    var status: String = "Pending", // Pending, In Transit, Delivered, Cancelled
    var latitude: Double = 0.0,
    var longitude: Double = 0.0,
    var timestamp: Long = System.currentTimeMillis()
)
