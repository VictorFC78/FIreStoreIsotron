package com.example.firestore.defautComponents

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun ButtonDefault(onClick:()->Unit={},
                  height:Int=70,
                  paddingTop:Int=20,
                  paddingBottom:Int=0,
                  paddingLeft:Int=20,
                  paddingRight:Int=20,
                  enable:Boolean=true,
                  color:Color=Color.Gray,
                  buttonShape: Shape = RectangleShape,
                  buttonText:String,
                  fontSize:Int=14,
                  colorText:Color=Color.Black

){
    Button(onClick = {onClick()},
        modifier=Modifier.fillMaxWidth()
            .height(height.dp)
            .padding(paddingLeft.dp,paddingTop.dp,paddingRight.dp,paddingBottom.dp)
            , enabled = enable,
            colors = ButtonDefaults.buttonColors(containerColor = color),
            shape = buttonShape) {
        Text(text = buttonText,
            fontSize =fontSize.sp,
            color = colorText)
    }
}
@Preview
@Composable
fun PreviewButtonDefault(){
    ButtonDefault(buttonText = "APRIETA")
}