package com.example.firestore.screens.detail

import android.content.Intent
import androidx.compose.foundation.Image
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
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.firestore.R
import com.example.firestore.defautComponents.AlertDialogDefault
import com.example.firestore.defautComponents.BottomAppDefault
import com.example.firestore.defautComponents.KindOfProductItem
import com.example.firestore.defautComponents.TopAppBarDefault
import com.example.firestore.domain.Category
import com.example.firestore.domain.ProductsCategory
import com.example.firestore.viewModels.detail.HomeViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(viewModel: HomeViewModel= hiltViewModel(),
               navigateToNewScreen:(Category)->Unit,
               navigateToBack:()->Unit,
               navigateToHome:()->Unit,
               navigateToAccount:()->Unit,
               navigateToDownLoadFile:()->Unit,
               navigateToLogin:()->Unit){

    val uiState by viewModel.uiState.collectAsState()

 val context = LocalContext.current
    Scaffold(topBar = {
        TopAppBarDefault(title = uiState.user.name,
            showActions = uiState.user.credentials == "admin",
            onIconDownload = {navigateToDownLoadFile()},
            onIconShare = {
                val intent = Intent().apply {
                    action = Intent.ACTION_SEND
                    putExtra(Intent.EXTRA_TEXT, "")
                    putExtra(Intent.EXTRA_EMAIL,uiState.user.email)
                    type = "text/plain"
                }
                context.startActivity(Intent.createChooser(intent, "Compartir con"))
            })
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
        }) {paddingValues ->
        Box(modifier = Modifier.fillMaxSize().padding(paddingValues)
            .background(color = Color.White),
            contentAlignment = Alignment.TopCenter) {

            AlertDialogDefault(visibility = uiState.showAlertDialog,
                onDismissRequest = {viewModel.hideDialogs()},
                text = uiState.textAlertDialog)


            Image(painter = painterResource(R.drawable.logo_isotron), contentDescription = "",
                modifier = Modifier.fillMaxSize()
                    .alpha(0.35f))
            LazyColumn(modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(16.dp)) {
                items(ProductsCategory.listCategoryProducts){
                    KindOfProductItem(kindOfProduct = it) {
                        when(it.category){
                            Category.WIRE ->navigateToNewScreen(Category.WIRE)
                            Category.TUBE ->navigateToNewScreen(Category.TUBE)
                            Category.TRAY->navigateToNewScreen(Category.TRAY)
                            Category.MAGNETOTHERMAL ->navigateToNewScreen(Category.MAGNETOTHERMAL)
                            Category.CIRCUIT_BREAKER ->navigateToNewScreen(Category.CIRCUIT_BREAKER)
                            Category.DIFFERENTIAL ->navigateToNewScreen(Category.DIFFERENTIAL)
                            Category.POWER_SUPPLY ->navigateToNewScreen(Category.POWER_SUPPLY)
                            Category.AUTOMATION ->navigateToNewScreen(Category.AUTOMATION)
                            Category.CABINET ->navigateToNewScreen(Category.CABINET)
                        }
                    }
                }
            }
        }

    }
}
