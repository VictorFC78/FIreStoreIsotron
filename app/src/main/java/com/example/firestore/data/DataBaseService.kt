package com.example.firestore.data

import com.example.firestore.domain.Product
import com.example.firestore.domain.RecordMovement
import com.example.firestore.domain.TypeMovement
import com.example.firestore.domain.User
import com.example.firestore.domain.ZonePermission
import com.google.android.play.core.integrity.p
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.snapshots
import com.google.firebase.firestore.toObject
import com.google.firebase.firestore.toObjects
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.mapNotNull
import kotlinx.coroutines.tasks.await
import javax.inject.Inject

class DataBaseService @Inject constructor(private val dataBase: FirebaseFirestore) {

    //retorna los datos del usuario actualmente logeado
    suspend fun getActualUserDates(uidUser:String): User? {
       return dataBase.collection("USERS")
            .document(uidUser)
            .get()
            .await()
            .toObject<User>()

    }
    //retorna la lista de productos segun coleccion elegida
    fun getFlowListOfProductsByCollection(collection:String): Flow<List<Product>> {
        return dataBase.collection(collection)
            .snapshots()
            .mapNotNull {
                it.toObjects(Product::class.java)
            }
    }
    //actualizar stock de un producto por su ID
    suspend fun updateProductStockById(product: Product, action: Boolean, units:Int,zonePermission:String) {
        var field = ""
        var amount = 0
        when(zonePermission){
            ZonePermission.AVILES.name -> {
                field = "stockAviles"
                amount = if (action) product.stockAviles + units else product.stockAviles - units
                dataBase.collection(product.kind).document(product.id).update(field,amount).await()
            }
            ZonePermission.GIJON.name -> {
                field = "stockGijon"
                amount = if (action) product.stockGijon + units else product.stockGijon - units
                dataBase.collection(product.kind).document(product.id).update(field,amount).await()
            }
            else -> {
                field = "stockAzsa"
                amount = if (action) product.stockAzsa + units else product.stockAzsa - units
                dataBase.collection(product.kind).document(product.id).update(field,amount).await()
            }
        }

    }

    //realiza una escritura en la base de datos cuando sereliza un movimiento
    suspend fun writeRecordMovement(recordMovement: RecordMovement){

        dataBase.collection("MOVEMENTS").add(recordMovement).await()

        }

//retorna toda la lista de movimientos de material
    suspend fun getListMovement(): List<RecordMovement> {
        return dataBase.collection("MOVEMENTS").get().await().toObjects<RecordMovement>()

    }
    //retorna la lista de todos los articulos por su categoria
    suspend fun getListProductByCategory(category:String): List<Product> {
        return dataBase.collection(category).get().await().toObjects<Product>()
    }
}