package com.example.firestore.defautComponents

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import com.example.firestore.domain.Category
import com.example.firestore.domain.KindOfProduct


@Composable
fun KindOfProductItem(kindOfProduct: KindOfProduct,
    navigateToNewScreen: () -> Unit,
){
    Box(modifier = Modifier.fillMaxSize()
        .alpha(0.75f)
        .clickable{navigateToNewScreen()}
        , contentAlignment = Alignment.Center){
        Image(painter = painterResource(kindOfProduct.image), contentDescription = "",
            modifier = Modifier.fillMaxWidth(),
            contentScale = ContentScale.Crop)
    }
}

