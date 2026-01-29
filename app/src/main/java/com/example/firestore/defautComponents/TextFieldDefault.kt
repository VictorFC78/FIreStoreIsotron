package com.example.firestore.defautComponents

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.BasicSecureTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldColors
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp

@Composable
fun TextFieldDefault(value:String,
                     onValueChange:(String)->Unit,
                     paddingTop:Int=20,
                     paddingBottom:Int=0,
                     paddingLeft:Int=20,
                     paddingRight:Int=20,
                     label:String="",
                     keyboardType: KeyboardType= KeyboardType.Text,
                     visualTransformation: VisualTransformation = VisualTransformation.None,
                     leadingIcon: ImageVector?=null,
                     trailingIcon:@Composable (()->Unit)?=null){

    TextField(onValueChange = onValueChange,
                value =value,
                modifier = Modifier.fillMaxWidth()
                    .padding(paddingLeft.dp,paddingTop.dp,paddingRight.dp,paddingBottom.dp),
                label = {Text(label)},
                keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
                visualTransformation = visualTransformation,
                singleLine = true, maxLines = 1,
                leadingIcon ={if(leadingIcon!=null){
                    Icon(leadingIcon, contentDescription = "") } },
                trailingIcon = trailingIcon,
                colors = TextFieldDefaults.colors(focusedContainerColor = Color.White,
                    unfocusedContainerColor = Color.White))

}