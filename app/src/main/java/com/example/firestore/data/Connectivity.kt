package com.example.firestore.data

import android.content.Context
import android.net.ConnectivityManager

object Connectivity {
    lateinit var connectivity: ConnectivityManager

    fun initConnectivity(context: Context){
        val connectivity:ConnectivityManager = context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
        Connectivity.connectivity=connectivity
    }
    fun connectivityOK(): Boolean {
        return connectivity.activeNetworkInfo?.isConnected ?: false
    }

}