package com.example.kreedapreranascoutsports

import com.google.firebase.auth.FirebaseAuth

object FirebaseAuthManager {

    private val auth = FirebaseAuth.getInstance()

    fun register(email: String, password: String, callback: (Boolean, String) -> Unit) {

        auth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener {

                if (it.isSuccessful) {
                    callback(true, "Registered Successfully")
                } else {
                    callback(false, it.exception?.message ?: "Error")
                }
            }
    }

    fun login(email: String, password: String, callback: (Boolean, String) -> Unit) {

        auth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener {

                if (it.isSuccessful) {
                    callback(true, "Login Successful")
                } else {
                    callback(false, it.exception?.message ?: "Error")
                }
            }
    }

    fun logout() {
        auth.signOut()
    }

    fun currentUser() = auth.currentUser
}