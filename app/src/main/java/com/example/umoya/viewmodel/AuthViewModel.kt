package com.example.umoya.viewmodel

import android.content.Context
import android.widget.Toast
import androidx.navigation.NavHostController
import com.example.umoya.models.User
import com.example.umoya.navigate.ROUTE_DASHBOARD
import com.example.umoya.navigate.ROUTE_LOGIN
import com.example.umoya.navigate.ROUTE_REGISTER
import com.example.umoya.navigate.ROUTE_USERDASHBOARD
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import com.google.firebase.firestore.FirebaseFirestore

class AuthViewModel(var navController: NavHostController, var context: Context) {
    val mAuth: FirebaseAuth by lazy { FirebaseAuth.getInstance() }

    //register function
    fun signup(fullname: String, email: String, password: String, confirmpassword: String) {
        //validation
        if (email.isBlank() || password.isBlank() || confirmpassword.isBlank()) {
            Toast.makeText(context, "Email and password  cannot be blank", Toast.LENGTH_LONG).show()
            return
        } else if (password != confirmpassword) {
            Toast.makeText(context, "passwords do not match", Toast.LENGTH_LONG).show()
        } else {
            mAuth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener { task ->
                    if (task.isSuccessful) {
                        val userdata = User(
                            fullname,
                            email,
                            password,
                            mAuth.currentUser!!.uid,
                            profileImage = "",
                            "user"
                        )
                        //save  user in realtime database
                        val regRef = FirebaseDatabase.getInstance().getReference()
                            .child("Users/" + mAuth.currentUser!!.uid)
                        regRef.setValue(userdata).addOnCompleteListener { dbTask ->
                            if (dbTask.isSuccessful) {
                                //save to firestore
                                FirebaseFirestore.getInstance()
                                    .collection("Users")
                                    .document(mAuth.currentUser!!.uid)
                                    .set(userdata)
                                    .addOnCompleteListener { firestoreTask ->
                                        if (firestoreTask.isSuccessful) {
                                            Toast.makeText(
                                                context,
                                                "User registered successfully",
                                                Toast.LENGTH_LONG
                                            ).show()
                                            navController.navigate(ROUTE_LOGIN)
                                        }
                                    }
                            } else {
                                Toast.makeText(
                                    context,
                                    "${dbTask.exception!!.message}",
                                    Toast.LENGTH_LONG
                                ).show()
                            }
                        }
                    } else {
                        navController.navigate(ROUTE_REGISTER)
                    }
                }
        }
    }

    //login function
    fun login(email: String, password: String) {
        mAuth.signInWithEmailAndPassword(email, password).addOnCompleteListener { task ->
            if (task.isSuccessful) {
                val userId = mAuth.currentUser?.uid
                //fetch user role
                FirebaseDatabase.getInstance().reference.child("Users")
                    .child(userId!!).get().addOnSuccessListener { snapshot ->
                        val role = snapshot.child("role").value.toString()
                        Toast.makeText(context, "successfully login in", Toast.LENGTH_LONG).show()
                        //role based  navigation
                        if (role == "admin") {
                            navController.navigate(ROUTE_DASHBOARD)
                        } else {
                            navController.navigate(ROUTE_USERDASHBOARD)
                        }
                    }.addOnFailureListener {
                        Toast.makeText(context, "failed to retrieve user role", Toast.LENGTH_LONG)
                            .show()
                    }
            } else {
                val errorMessage = task.exception?.message ?: "Unknown error"
                Toast.makeText(context, "Error logging in: $errorMessage", Toast.LENGTH_LONG).show()
            }
        }
    }

    //logout function
    fun logout() {
        mAuth.signOut()
        navController.navigate(ROUTE_LOGIN)
        { popUpTo(0) }
    }

    //get currentusername function
    fun getCurrentUserName(onResult: (String) -> Unit) {
        val userId = mAuth.currentUser?.uid ?: run {
            onResult("user")
            return
        }
        FirebaseDatabase.getInstance().getReference("Users/$userId")
            .get()
            .addOnSuccessListener { snapshot ->
                onResult(snapshot.child("fullname").getValue(String::class.java) ?: "User")
            }
            .addOnFailureListener {
                onResult("user")
            }
    }

    //get user role function
    fun getUserRole(onResult: (String) -> Unit) {
        val userId = mAuth.currentUser?.uid ?: run {
            onResult("user")
            return
        }
        FirebaseDatabase.getInstance().getReference("Users/$userId")
            .get()
            .addOnSuccessListener { snapshot ->
                onResult(snapshot.child("role").getValue(String::class.java) ?: "user")
            }
            .addOnFailureListener {
                onResult("user")
            }
    }

}
