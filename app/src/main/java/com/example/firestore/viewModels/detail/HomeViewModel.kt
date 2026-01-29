package com.example.firestore.viewModels.detail

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.firestore.data.AuthService
import com.example.firestore.data.Connectivity
import com.example.firestore.data.DataBaseService
import com.example.firestore.domain.ActualUserLogged
import com.example.firestore.domain.User
import com.google.android.play.core.integrity.r
import com.google.android.play.integrity.internal.a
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
class HomeViewModel @Inject constructor(private val auth: AuthService,
    private val dataBase: DataBaseService): ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState

init {
    viewModelScope.launch {
        val result = withContext(Dispatchers.IO){
            val userUI=auth.getCurrentUser()!!.uid
            dataBase.getActualUserDates(userUI)
        }
        if(result!=null){
            ActualUserLogged.setActualUser(result)
            _uiState.update {
                it.copy(user = ActualUserLogged.getActualUser())
            }
        }
    }
}
    fun showDialogAlert(text:String){
        _uiState.update {
            it.copy(showAlertDialog = true, textAlertDialog = text)
        }
    }
    fun hideDialogs(){
        _uiState.update {
            it.copy(showAlertDialog = false)
        }
    }
    fun logOut(navigateToLogin:()->Unit){
        if (Connectivity.connectivityOK()){
            if(auth.logout()){
                ActualUserLogged.resetActualUser()
                navigateToLogin()
            }else{
                showDialogAlert("SE HA PRODUCIDO UN ERROR")
            }
        }else{
            showDialogAlert("SIN CONEXION DE DATOS MOVILES")
        }

    }

}
data class HomeUiState(val user:User= User(),
                        val showAlertDialog:Boolean=false,
                        val textAlertDialog:String="")

