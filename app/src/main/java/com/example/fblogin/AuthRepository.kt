package com.example.fblogin.data


import com.google.firebase.auth.FirebaseAuth

class AuthRepository {

    private val auth = FirebaseAuth.getInstance()

    fun login(email: String, password: String, result: (Boolean, String?) -> Unit) {
        auth.signInWithEmailAndPassword(email, password)
            .addOnCompleteListener {
                if (it.isSuccessful) result(true, null)
                else result(false, it.exception?.message)
            }
    }

    fun register(email: String, password: String, result: (Boolean, String?) -> Unit) {
        auth.createUserWithEmailAndPassword(email, password)
            .addOnCompleteListener {
                if (it.isSuccessful) result(true, null)
                else result(false, it.exception?.message)
            }
    }

    fun logout() = auth.signOut()

    fun isLogged() = auth.currentUser != null
}