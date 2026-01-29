package com.example.firestore.defautComponents

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun CardDefault(height:Int=340,
                opacity:Float=0.75f,
                color: Color=Color.White,
                content:@Composable (ColumnScope.()->Unit)){
    Card(modifier = Modifier.fillMaxWidth()
        .height(height.dp)
        .alpha(opacity)
        , shape =  RoundedCornerShape(topStart = 30.dp, topEnd = 30.dp)
        ,colors = CardDefaults.cardColors(containerColor = color)){
        content()
    }

}

@Preview(showBackground = true)
@Composable
fun PreviewCardDefault(){
CardDefault(){

}
}