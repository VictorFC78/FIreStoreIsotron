package com.example.firestore.domain

data class User(var name:String="",
                var credentials:String="",
                var email:String="",
                var zonePermission:String="")
//se añade la zone permission para filtrar los stocks segun zona