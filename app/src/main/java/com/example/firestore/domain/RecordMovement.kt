package com.example.firestore.domain

data class RecordMovement(val date:String="",
                          val userName:String="",
                          val typeMovement:String="",
                          val productId:String="",
                          val productDescription:String="",
                          val managedUnits:Int=0,
                          val initialStock:Int=0,
                          val finalStock:Int=0,
                          val kinOfProduct:String="",
                          val store:String="" ){
    override fun toString(): String {
        return "$date;$finalStock;$initialStock;$kinOfProduct;$managedUnits;$productDescription;$productId;$store;$typeMovement;$userName;"
    }
}
