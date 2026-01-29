package com.example.firestore.viewModels.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.firestore.data.AuthService
import com.example.firestore.data.Connectivity
import com.example.firestore.domain.ActualUserLogged
import com.example.firestore.domain.User
import com.google.android.play.core.integrity.r
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@HiltViewModel
class ManageAccountViewModel @Inject constructor(private val auth: AuthService) : ViewModel(){
    private val _uiState = MutableStateFlow(ManageAccountUiState())
    val uiState : StateFlow<ManageAccountUiState> = _uiState
    init {
        _uiState.update {
            it.copy(user= ActualUserLogged.getActualUser())
        }
    }

    fun onValueChanged(newPassword:String,repeatPassword:String){
        _uiState.update {
            it.copy(newPassword = newPassword, repeatPassword = repeatPassword)
        }
    }

    fun onClickChangePassword(){
        if(Connectivity.connectivityOK()){
            when{
                formPasswordIsCorrect(_uiState.value.newPassword)
                        && _uiState.value.newPassword == _uiState.value.repeatPassword ->
                    viewModelScope.launch {
                        val result = withContext(Dispatchers.IO){
                            auth.changePassword(_uiState.value.newPassword)
                        }
                        if (result.isSuccessful ){
                            showAlertDialog(text = "CONTRASEÑA CAMBIADO CON EXITO")
                        }else{
                            showAlertDialog(text = "SE HA PRODUCIDO UN ERROR")
                        }
                    }

                !formPasswordIsCorrect(_uiState.value.newPassword)->
                    showAlertDialog("REVISE LA CONTRASEÑA\n" +
                            "FORMATO EMAIL:**@isastur.com\n" +
                            "FORMATO PASSWORD:\n" +
                            "12 caracteres\n" +
                            "al menos una minuscula\n" +
                            "al menos una mayuscula\n" +
                            "al menos un numero\n" +
                            "al menos un caracter especial")
                _uiState.value.newPassword != _uiState.value.repeatPassword->
                    showAlertDialog("LAS CONTRASEÑAS DEBEN COINCIDIR")
            }
        }else{
            showAlertDialog("SIN CONEXION DE DATOS MOVILES")
        }

    }

    fun changeVisibilityNewPassword() {
        _uiState.update {
            it.copy(newPasswordVisibility = !_uiState.value.newPasswordVisibility)
        }
    }
    fun changeVisibilityRepeatPassword() {
        _uiState.update {
            it.copy(repeatPasswordVisibility = !_uiState.value.repeatPasswordVisibility)
        }
    }

    private fun showAlertDialog(text:String){
        _uiState.update {
            it.copy(showAlertDialog = true, textAlertDialog =text )
        }
    }
    fun hideAlertDialog(){
        _uiState.update {
            it.copy(showAlertDialog = false)
        }
    }

    private fun formPasswordIsCorrect(password:String):Boolean{
        val regex = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=])(?=\\S+$).{8,}$".toRegex()
        return password.matches(regex)
    }

    fun logOut(navigateToLogin:()->Unit) {
        if (Connectivity.connectivityOK()) {
            if (auth.logout()) {
                navigateToLogin()
            } else {
                showAlertDialog("SE HA PRODUCIDO UN ERROR")
            }
        } else {
            showAlertDialog("SIN CONEXION DE DATOS MOVILES")
        }
    }
}



data class ManageAccountUiState(val user: User =User(),
                                val newPassword:String="",
                                val repeatPassword:String="",
                                val showAlertDialog:Boolean=false,
                                val textAlertDialog:String="",
                                val newPasswordVisibility:Boolean=false,
                                val repeatPasswordVisibility:Boolean=false)