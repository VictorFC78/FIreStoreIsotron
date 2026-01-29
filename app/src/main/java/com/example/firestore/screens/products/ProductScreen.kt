package com.example.firestore.screens.products

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.firestore.defautComponents.AlertDialogDefault
import com.example.firestore.defautComponents.BottomAppDefault
import com.example.firestore.defautComponents.ProductItem
import com.example.firestore.defautComponents.TopAppBarDefault
import com.example.firestore.domain.Category
import com.example.firestore.viewModels.products.ProductsViewModel

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductScreen(category: Category,
                  viewModel: ProductsViewModel= hiltViewModel(),
                  navigateToBack:()->Unit,
                  navigateToHome:()->Unit,
                  navigateToAccount:()->Unit,
                  navigateToLogin:()->Unit){
    val uiState by viewModel.uiState.collectAsState()
    viewModel.getFlowListOfProductsByCollection(category.name)

    Scaffold(topBar = {
        TopAppBarDefault(title = uiState.user.name,
            showActions = false,
            onIconDownload = {},
            onIconShare = {})
    },
        bottomBar = {
            BottomAppDefault(navigateToBack = {navigateToBack()},
                navigateToHome = {navigateToHome()},
                navigateToAccount={navigateToAccount()},
                permissionNavigateManageAccount = uiState.user.credentials=="admin") {
                viewModel.logOut {
                    navigateToLogin()
                }
            }
        }){paddingValues ->
        Box(modifier = Modifier.fillMaxSize().padding(paddingValues).
        background(Color.White)) {
            LazyColumn(modifier = Modifier.fillMaxSize(),verticalArrangement = Arrangement.spacedBy(16.dp)) {
                items(uiState.listOfProducts){
                    val image = viewModel.chooseCorrectImage(it.kind)
                    ProductItem(product = it,image = image, zonePermission = uiState.user.zonePermission){pr,rc->
                        viewModel.showDialogInsertUnits(pr,rc)
                    }
                }
            }

            //funcion para mostrar card para insertar unidades
            ReceiveAndDispatchProducts(show = uiState.showInputOutputUnits,
                product = uiState.productSelected,
                units = uiState.units,
                onClickInsertUnits = {viewModel.onClickInsertUnits()},
                onHideDialog ={viewModel.hideDialogs()} ){
                viewModel.onValueChanged(it)
            }
            AlertDialogDefault(visibility = uiState.showAlertDialog,
                onDismissRequest = {viewModel.hideDialogs()},
                text = uiState.textAlertDialog)

        }

    }
}