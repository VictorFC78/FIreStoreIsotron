package com.example.firestore.navigation

import com.example.firestore.domain.Category
import com.example.firestore.domain.ProductsCategory
import kotlinx.serialization.Serializable

@Serializable
object HomeScreen
@Serializable
object LoginScreen
@Serializable
data class ProductScreen(val category: Category)
@Serializable
object ManageAccount
@Serializable
object DownLoadFile