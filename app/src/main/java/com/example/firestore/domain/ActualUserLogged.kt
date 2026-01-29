package com.example.firestore.domain

object ActualUserLogged {
   val user = User("","","","")

    fun setActualUser(newUser:User){
        user.name = newUser.name
        user.credentials = newUser.credentials
        user.email = newUser.email
        user.zonePermission = newUser.zonePermission
    }

    fun resetActualUser(){
        user.name = ""
        user.credentials = ""
        user.email = ""
        user.zonePermission = ""
    }
    fun getActualUser() = user
}