package com.example.firestore.screens.products


import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.firestore.R
import com.example.firestore.defautComponents.ButtonDefault
import com.example.firestore.defautComponents.CardDefault
import com.example.firestore.defautComponents.TextFieldDefault
import com.example.firestore.domain.Product


@Composable
fun ReceiveAndDispatchProducts(show:Boolean
                               ,product: Product,
                               units:String,
                               onClickInsertUnits:()->Unit,
                               onHideDialog:()->Unit,
                               onValueChanged:(String)->Unit){

    if(show){
        Column(modifier = Modifier.fillMaxSize()) {
            Spacer(modifier = Modifier.weight(1f))
            CardDefault(color = Color.LightGray,
                opacity = 1f, height = 290) {
                Row(modifier = Modifier.fillMaxWidth()) {
                    Text(text = "ARTICULO: ${product.id}", modifier = Modifier
                        .padding( top = 20.dp, bottom = 3.dp, start = 20.dp, end = 20.dp),
                        color = Color.Black, fontWeight = FontWeight.Bold)
                    Spacer(modifier = Modifier.weight(1f))
                    IconButton(onClick = {onHideDialog()}) {
                        Icon(imageVector = ImageVector.vectorResource(R.drawable.outline_close_24),
                            contentDescription = "")
                    }
                }
                Text(text = "DESCRIPCION: ${product.characteristics}", modifier = Modifier
                    .padding( top = 20.dp, bottom = 3.dp, start = 20.dp, end = 20.dp),
                    color = Color.Black, fontWeight = FontWeight.Bold)
                TextFieldDefault(value = units,
                    onValueChange = {onValueChanged(it)},
                    label="unidades",
                    keyboardType = KeyboardType.Number)
                ButtonDefault(onClick = {onClickInsertUnits()}, buttonText = "ACEPTAR")
            }
        }
    }
}


