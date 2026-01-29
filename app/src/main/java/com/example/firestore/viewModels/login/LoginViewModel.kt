package com.example.firestore.viewModels.login

import android.util.Patterns
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.firestore.data.AuthService
import com.example.firestore.data.Connectivity
import com.example.firestore.data.DataBaseService
import com.example.firestore.domain.ActualUserLogged
import com.example.firestore.domain.User
import com.google.android.play.core.integrity.p
import com.google.android.play.integrity.internal.a
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.auth.FirebaseUser
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
class LoginViewModel  @Inject constructor(private val auth: AuthService,
    private val dataBase: DataBaseService): ViewModel(){

    private val _uiState = MutableStateFlow(LoginUiState())
    val uiState : StateFlow<LoginUiState> = _uiState
    init {
        ActualUserLogged.resetActualUser()
    }
    fun onValueChange(email:String,password:String){
        _uiState.update { loginUiState ->
            loginUiState.copy(email = email, password = password)
        }
    }
    fun recoverPasswordByEmail(){
        if(_uiState.value.email.isEmpty()){
            showAlertDialog("INTRODUZCA SU EMAIL")
        }
        else if (!formEmailIsCorrect(_uiState.value.email)){
            showAlertDialog("FORMATO INCORRECTO DE EMAIL")
        }
        else{
          viewModelScope.launch {
              auth.sendEmailWithNewPassword(_uiState.value.email)
          }
        }
    }

    fun login(email:String,password:String,navigateToHome:()->Unit){
        if(Connectivity.connectivityOK()){
            viewModelScope.launch {
                if(formEmailIsCorrect(email) && formPasswordIsCorrect(password)){
                    try {
                        val result: FirebaseUser? = withContext(Dispatchers.IO){
                            auth.login(email,password)
                        }
                        if(result!=null){
                            //nagevar a pantalla Home
                            navigateToHome()
                        }
                        else{
                            showAlertDialog(text = "REVISE EMAIL/CONTRASEÑA")
                        }
                    }catch (e: Exception){
                        showAlertDialog(text = "REVISE EMAIL/CONTRASEÑA")
                    }

                }else{
                    showAlertDialog(text = "REVISE EMAIL/CONTRASEÑA\n" +
                            "FORMATO EMAIL:**@isastur.com\n" +
                            "FORMATO PASSWORD:\n" +
                            "12 caracteres\n" +
                            "al menos una minuscula\n" +
                            "al menos una mayuscula\n" +
                            "al menos un numero\n" +
                            "al menos un caracter especial")
                }

            }
        }
       else{
            showAlertDialog(text = "Sin Conexión de Datos")
        }
    }
    //comprueba el formato de email es correcto
    fun formEmailIsCorrect(email:String):Boolean{
        return (Patterns.EMAIL_ADDRESS.matcher(email).matches()
                && email.contains("@isastur"))
    }
    //comprueba el formato de la contarseña
    fun formPasswordIsCorrect(password:String):Boolean{
        val regex = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=])(?=\\S+$).{8,}$".toRegex()
        return password.matches(regex)
    }
    //cambia la visilidad de la contraseña a asteriscos o formato real
    fun changeVisibilityPassword(){
        _uiState.update {
            it->it.copy(passwordVisibility =! _uiState.value.passwordVisibility)
        }
    }
    //oculta el dialogo de alerta
    fun onDismissRequest(){
        _uiState.update {
                it->it.copy(alertDialog = false)
        }
    }
    //muestra el dialogo de alerta con texto correspondiente
    fun showAlertDialog(text:String){
        _uiState.update {
                it->it.copy(alertDialog = true, textAlertDialog = text)
        }

    }
    fun checkDestination(): Destination{
        return  if(auth.userIsLogged()){
            Destination.HomeScreen
        }else{
            Destination.LoginScreen
        }
    }
}
data class LoginUiState(val email:String="",
                        val password:String="",
                        val passwordVisibility:Boolean=false,
                        val alertDialog:Boolean=false,
                        val textAlertDialog:String="")

sealed class Destination(){
    object LoginScreen: Destination()
    object HomeScreen: Destination()
}