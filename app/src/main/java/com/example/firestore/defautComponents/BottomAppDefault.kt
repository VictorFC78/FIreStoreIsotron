package com.example.firestore.defautComponents

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource


@Composable
fun BottomAppDefault(navigateToBack:()->Unit,
                     navigateToHome:()->Unit,
                     navigateToAccount:()->Unit,
                     permissionNavigateManageAccount:Boolean,
                     navigateToLogout:()->Unit){
    BottomAppBar(containerColor =Color.LightGray) {
        Row(modifier = Modifier.fillMaxSize(),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween) {
            IconButton(onClick = {navigateToBack()}){
                Icon(imageVector = ImageVector.vectorResource(com.example.firestore.R.drawable.outline_arrow_back_24),
                    contentDescription = "")
            }
            if(permissionNavigateManageAccount){
                IconButton(onClick = {navigateToAccount()}){
                    Icon(imageVector = ImageVector.vectorResource(com.example.firestore.R.drawable.outline_account_circle_24),
                        contentDescription = "")
                }
            }

            IconButton(onClick = {navigateToHome()}){
                Icon(imageVector = ImageVector.vectorResource(com.example.firestore.R.drawable.outline_home_24),
                    contentDescription = "")
            }
            IconButton(onClick = {navigateToLogout()}){
                Icon(imageVector = ImageVector.vectorResource(com.example.firestore.R.drawable.outline_logout_24),
                    contentDescription = "")
            }
        }
    }
}
