package com.example.firestore.defautComponents

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import com.example.firestore.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopAppBarDefault(
    title: String,
    showActions: Boolean = true,
    onIconDownload: () -> Unit,
    onIconShare: () -> Unit){
    TopAppBar(title = { Text(title) },
        colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.LightGray, titleContentColor = Color.DarkGray),
            actions = {

                if (showActions){

                IconButton(onClick = {onIconDownload()}) {
                    Icon(imageVector = ImageVector.vectorResource(R.drawable.outline_arrow_downward_alt_24),
                        contentDescription = "")
                }
                IconButton(onClick = {onIconShare()}) {
                    Icon(imageVector = ImageVector.vectorResource(R.drawable.outline_share_24),
                        contentDescription = "") }
                }

            })


}
