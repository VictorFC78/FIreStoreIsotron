package com.example.firestore.screens.login

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.firestore.R
import com.example.firestore.defautComponents.AlertDialogDefault
import com.example.firestore.defautComponents.BottomAppDefault
import com.example.firestore.defautComponents.ButtonDefault
import com.example.firestore.defautComponents.CardDefault
import com.example.firestore.defautComponents.TextFieldDefault
import com.example.firestore.defautComponents.TopAppBarDefault
import com.example.firestore.viewModels.login.ManageAccountViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ManageAccountScreen(viewModel: ManageAccountViewModel= hiltViewModel(),
                        navigateToBack:()->Unit,
                        navigateToHome:()->Unit,
                        navigateToLogin:()->Unit){

    val uiState by viewModel.uiState.collectAsState()

    Scaffold(topBar = {
        TopAppBarDefault(title = "", showActions = false,
            onIconShare = {}, onIconDownload = {})
    },
        bottomBar = {
            BottomAppDefault(navigateToBack = {navigateToBack()},
                navigateToAccount = {},
                navigateToHome = {navigateToHome()},
                permissionNavigateManageAccount = uiState.user.credentials=="admin") {
                viewModel.logOut { navigateToLogin() }
            }
        }) {paddingValues ->
        Box(modifier = Modifier.fillMaxSize().padding(paddingValues)
            .background(Color.White), contentAlignment = Alignment.Center) {

            AlertDialogDefault(visibility = uiState.showAlertDialog, text = uiState.textAlertDialog,
                onDismissRequest = {viewModel.hideAlertDialog()})



            Image(painter = painterResource(R.drawable.logo_isotron),
                contentDescription = "", modifier = Modifier.fillMaxSize().alpha(0.55f))
            Column(modifier = Modifier.fillMaxWidth()) {
                Spacer(modifier = Modifier.weight(1f))
                CardDefault(height = 270, color = Color.LightGray) {
                    TextFieldDefault(value = uiState.newPassword,
                        onValueChange = {viewModel.onValueChanged(it,uiState.repeatPassword)},
                        label="new password",
                        keyboardType = KeyboardType.Password,
                        visualTransformation =if(uiState.newPasswordVisibility) VisualTransformation.None
                        else PasswordVisualTransformation(),
                        trailingIcon = {

                            IconButton(onClick = {viewModel.changeVisibilityNewPassword()}) {
                                Icon(imageVector = ImageVector.vectorResource(R.drawable.outline_visibility_24)
                                    , contentDescription = "") } })

                    TextFieldDefault(value = uiState.repeatPassword,
                        onValueChange = {viewModel.onValueChanged(uiState.newPassword,it)},
                        label="repeat password",
                        keyboardType = KeyboardType.Password,
                        visualTransformation =if(uiState.repeatPasswordVisibility) VisualTransformation.None
                        else PasswordVisualTransformation(),
                        trailingIcon = {

                            IconButton(onClick = {viewModel.changeVisibilityRepeatPassword()}) {
                                Icon(imageVector = ImageVector.vectorResource(R.drawable.outline_visibility_24)
                                    , contentDescription = "") } })

                    ButtonDefault(onClick = {viewModel.onClickChangePassword()
                    }, buttonText = "ACEPTAR")

                }
            }
        }
    }
}

