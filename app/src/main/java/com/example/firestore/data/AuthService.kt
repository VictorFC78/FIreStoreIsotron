package com.example.firestore.data

import com.google.android.gms.tasks.Task
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import kotlinx.coroutines.tasks.await
import javax.inject.Inject


class AuthService @Inject constructor(private val firebaseAuth: FirebaseAuth) {

    //login con email y password
    suspend fun login(email:String,password:String): FirebaseUser? {
        return firebaseAuth.signInWithEmailAndPassword(email,password).await().user
    }
    fun userIsLogged():Boolean{
        return getCurrentUser()!=null
    }

    //cerra sesion
    fun logout(): Boolean {
        if(userIsLogged()){
            firebaseAuth.signOut()
            return true
        }
        return false
    }
    //usuario actual
    fun getCurrentUser()=firebaseAuth.currentUser

    fun changePassword(newPassword:String): Task<Void?> {
        return getCurrentUser()!!.updatePassword(newPassword)
    }
    suspend fun sendEmailWithNewPassword(email:String) : Boolean {
        firebaseAuth.setLanguageCode("es")
        return try{
            firebaseAuth.sendPasswordResetEmail(email).await()
            true
        }catch (e: Exception){
            false
        }




    }
}