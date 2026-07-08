package com.example.umoya.models

data class User(
    var fullname: String="",
    var email: String="",
    var password: String="",
    var userID:String="",
    var profileImage: String = "",
    var role: String="user"
)
