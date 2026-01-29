package com.example.firestore.defautComponents

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.AlertDialogDefaults
import androidx.compose.material3.BasicAlertDialog
import androidx.compose.material3.Card
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp


@ExperimentalMaterial3Api
@Composable
fun AlertDialogDefault(visibility:Boolean,
                       onDismissRequest:()->Unit,
                       text:String) {
    if(visibility){
        BasicAlertDialog(
            onDismissRequest = {}) {
            Surface(
                color = Color.White,
                modifier = Modifier.wrapContentWidth().wrapContentHeight(),
                shape = MaterialTheme.shapes.large,
                tonalElevation = AlertDialogDefaults.TonalElevation
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text =text
                    )
                    Spacer(modifier = Modifier.height(24.dp))
                    TextButton(
                        onClick = { onDismissRequest()},
                        modifier = Modifier.align(Alignment.End)
                    ) {
                        Text("Aceptar")
                    }
                }
            }
        }
    }

}
@Composable
@Preview
fun AlertDialogPreview(){

}