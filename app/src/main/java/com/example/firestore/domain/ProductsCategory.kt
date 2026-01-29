package com.example.firestore.domain

import com.example.firestore.R

object ProductsCategory {

    val listCategoryProducts  = listOf(KindOfProduct(R.drawable.wire, Category.WIRE),
                                        KindOfProduct(R.drawable.bandeja, Category.TRAY),
                                        KindOfProduct(R.drawable.tubo, Category.TUBE),
                                        KindOfProduct(R.drawable.ias, Category.MAGNETOTHERMAL),
                                        KindOfProduct(R.drawable.disyuntor, Category.CIRCUIT_BREAKER),
                                        KindOfProduct(R.drawable.diferenciales, Category.DIFFERENTIAL),
                                        KindOfProduct(R.drawable.fas, Category.POWER_SUPPLY),
                                        KindOfProduct(R.drawable.automata, Category.AUTOMATION),
                                        KindOfProduct(R.drawable.armarios, Category.CABINET))

}