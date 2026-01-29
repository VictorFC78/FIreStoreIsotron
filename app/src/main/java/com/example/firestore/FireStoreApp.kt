package com.example.firestore

import android.app.Application
import dagger.hilt.android.HiltAndroidApp

@HiltAndroidApp //se necesita esta clase para la inyeccion de dependencias
class FireStoreApp: Application()
