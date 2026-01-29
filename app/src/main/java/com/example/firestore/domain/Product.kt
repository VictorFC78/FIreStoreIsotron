package com.example.firestore.domain

data class Product(val id: String="",
                   val kind:String="",
                    val characteristics:String="",
                    val stockAviles:Int=0,
                    val stockGijon:Int=0,
                    val stockAzsa:Int=0,
                    val stockMin:Int=0){
    override fun toString(): String {
        return "$characteristics;$id;$kind;$stockAviles;$stockAzsa;$stockGijon;"
    }
}
