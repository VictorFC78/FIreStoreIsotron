package com.example.firestore.screens.login

import androidx.annotation.DrawableRes
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.Icons.Filled
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.firestore.R
import com.example.firestore.defautComponents.AlertDialogDefault
import com.example.firestore.defautComponents.ButtonDefault
import com.example.firestore.defautComponents.CardDefault
import com.example.firestore.defautComponents.TextFieldDefault
import com.example.firestore.viewModels.login.LoginViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LoginScreen(viewModel: LoginViewModel= hiltViewModel(),
                navigateToHome:()->Unit){

    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()
val uiState by viewModel.uiState.collectAsState()

    Box(modifier = Modifier.fillMaxSize()
        .background(color = Color.White),
        contentAlignment = Alignment.Center) {

        AlertDialogDefault(visibility = uiState.alertDialog,
            onDismissRequest = {viewModel.onDismissRequest()},
            text=uiState.textAlertDialog)



        Image(painter = painterResource(R.drawable.logo_isotron),
            contentDescription = "logo isotron",
            modifier = Modifier.fillMaxWidth()
                .padding(horizontal = 20.dp)
                .alpha(0.75f),
            contentScale = ContentScale.FillWidth)

        Column(modifier = Modifier.fillMaxSize()) {
            Spacer(modifier = Modifier.weight(1f))
            CardDefault(color = Color.LightGray,
                opacity = 0.5f, height = 360) {
                TextFieldDefault(value = uiState.email,
                    onValueChange = {viewModel.onValueChange(it,uiState.password)},
                    label="email",
                    leadingIcon = Icons.Default.Email)
                TextFieldDefault(value = uiState.password,
                    onValueChange = {viewModel.onValueChange(uiState.email,it)},
                    label="password",
                    keyboardType = KeyboardType.Password,
                    visualTransformation =if(uiState.passwordVisibility) VisualTransformation.None
                            else PasswordVisualTransformation(),
                    trailingIcon = {

                        IconButton(onClick = {viewModel.changeVisibilityPassword()}) {
                            Icon(imageVector = ImageVector.vectorResource(R.drawable.outline_visibility_24)
                                , contentDescription = "")
                        }
                    })
                ButtonDefault(onClick = {viewModel.login(uiState.email,uiState.password){
                    navigateToHome()
                } }, buttonText = "ACEPTAR")
                Text(text = "¿Has olvidado la contraseña?", modifier = Modifier.fillMaxWidth()
                    .padding(20.dp)
                    .clickable(onClick = {viewModel.recoverPasswordByEmail()}),
                    Color(0xFFE91E63), textAlign = TextAlign.Center, fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }

}

