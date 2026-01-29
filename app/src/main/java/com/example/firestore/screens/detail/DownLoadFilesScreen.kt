package com.example.firestore.screens.detail


import android.content.Intent
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.material3.DatePicker
import androidx.compose.material3.DatePickerDialog
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.rememberDatePickerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight

import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.firestore.R
import com.example.firestore.defautComponents.AlertDialogDefault
import com.example.firestore.defautComponents.BottomAppDefault
import com.example.firestore.defautComponents.CardDefault
import com.example.firestore.defautComponents.TopAppBarDefault
import com.example.firestore.domain.TypeMovement
import com.example.firestore.viewModels.detail.DownLoadFileViewModel


@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DownLoadFilesScreen(viewModel: DownLoadFileViewModel= hiltViewModel(),
                        navigateToBack:()->Unit,
                        navigateToHome:()->Unit,
                        navigateToAccount:()->Unit,
                        navigateToLogin:()->Unit) {

    val context = LocalContext.current

    val uiState by viewModel.uiState.collectAsState()
    // Estado interno del DatePicker de Material 3
    val datePickerState = rememberDatePickerState()
    Scaffold(
        topBar = {
            TopAppBarDefault(
                title = uiState.user.name,
                showActions = false,
                onIconDownload = {},
                onIconShare = {})
        },
        bottomBar = {
            BottomAppDefault(
                navigateToBack = {navigateToBack()},
                navigateToHome = {navigateToHome()},
                navigateToAccount = {navigateToAccount()},
                permissionNavigateManageAccount = uiState.user.credentials=="admin") {
                viewModel.logOut {
                    navigateToLogin()
                }
            }
        }) { paddingValues ->
        Box(
            modifier = Modifier.fillMaxSize().padding(paddingValues)
                .background(color = Color.White),
            contentAlignment = Alignment.Center
        ) {
            AlertDialogDefault(visibility = uiState.showAlertDialog,
                onDismissRequest = {viewModel.hideDialogs()},
                text = uiState.textAlertDialog)

            Image(
                painter = painterResource(R.drawable.logo_isotron), contentDescription = "",
                modifier = Modifier.fillMaxSize()
                    .alpha(0.35f))
            Text("DESCARGA DE ARCHIVOS", fontSize = 20.sp, modifier = Modifier.padding(top = 40.dp))
            Column(modifier = Modifier.fillMaxSize()) {

                Spacer(modifier = Modifier.weight(1f))
                CardDefault(color = Color.LightGray, height = 420) {
                    Column(modifier = Modifier.fillMaxSize()) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(20.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(20.dp)
                        ) {
                            IconButton(onClick = { viewModel.showCategoriesMenu() }) {
                                Icon(
                                    imageVector = ImageVector.vectorResource(R.drawable.outline_menu_24),
                                    contentDescription = "",
                                    tint = Color.Black,
                                    modifier = Modifier.padding(end = 10.dp))
                            }
                            DropdownMenu(
                                expanded = uiState.expandMenuCategory,
                                onDismissRequest = { viewModel.hideMenuCategories() },
                                modifier = Modifier.background(Color.White)
                            ) {
                                uiState.listProductCategory.forEach { option ->
                                    DropdownMenuItem(
                                        modifier = Modifier.wrapContentWidth()
                                            .background(Color.White),
                                        text = { Text(text = option) },
                                        onClick = {
                                            viewModel.categorySelected(option)
                                            viewModel.hideMenuCategories()
                                        })
                                }
                            }
                            Text("PRODUCTO:${uiState.categorySelected}",
                                fontWeight = FontWeight.Bold)

                        }
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(20.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            IconButton(onClick = { viewModel.showDataPicker() }) {
                                Icon(
                                    imageVector = ImageVector.vectorResource(R.drawable.outline_date_range_24),
                                    contentDescription = "",
                                    tint = Color.Black,
                                    modifier = Modifier.padding(end = 10.dp))
                            }
                            if (uiState.showDataPicker){
                                DatePickerDialog(onDismissRequest = {viewModel.hideDataPicker()},
                                    confirmButton = {
                                        TextButton(onClick = {
                                            viewModel.onChangeValueDate(datePickerState.selectedDateMillis)
                                            viewModel.hideDataPicker()}) {
                                            Text("OK")
                                        }
                                    },
                                    dismissButton = {
                                        TextButton(onClick ={viewModel.hideDataPicker()} ) {
                                            Text("CANCEL")
                                        }
                                    }) {
                                    DatePicker(state =datePickerState, modifier = Modifier.background(Color.White) )

                                }
                            }
                            Text(text = uiState.dateSelectedString, fontWeight = FontWeight.Bold)
                            OutlinedButton(onClick = {viewModel.getListOfReceiveAndDispatchByDateAndCategory(
                                TypeMovement.RECEIVE)}) {
                                Text("ENTRADAS", fontSize = 10.sp, color =Color.Black )
                            }
                            OutlinedButton(onClick = {viewModel.getListOfReceiveAndDispatchByDateAndCategory(
                                TypeMovement.DISPATCH)}) {
                                Text("SALIDAS",fontSize = 10.sp, color = Color.Black)
                            }
                        }
                        OutlinedButton(onClick = {viewModel.getListOfProductByCategory()}, modifier = Modifier.fillMaxWidth().padding(20.dp)) {
                            Text("LISTADO DE ARTICULOS POR CATEGORIA", fontSize = 12.sp, color =Color.Black )
                        }
                        OutlinedButton(onClick = {viewModel.getListAllProducts()}, modifier = Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp)) {
                            Text("LISTADO DE TODOS LOS ARTICULOS", fontSize = 12.sp, color =Color.Black )
                        }
                        OutlinedButton(onClick = {viewModel.getListAllMovements()}, modifier = Modifier.fillMaxWidth().padding(start = 20.dp, end = 20.dp,top=20.dp)) {
                            Text("LISTADO DE TODAS ENTRADAS/SALIDAS", fontSize = 12.sp, color =Color.Black )
                        }
                    }

                }
            }
        }
    }
}

