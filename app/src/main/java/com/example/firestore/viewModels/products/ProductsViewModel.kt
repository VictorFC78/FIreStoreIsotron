package com.example.firestore.viewModels.products

import android.os.Build
import androidx.annotation.DrawableRes
import androidx.annotation.RequiresApi
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.firestore.R
import com.example.firestore.auxs.Time
import com.example.firestore.data.AuthService
import com.example.firestore.data.Connectivity
import com.example.firestore.data.DataBaseService
import com.example.firestore.domain.ActualUserLogged
import com.example.firestore.domain.Category
import com.example.firestore.domain.Product
import com.example.firestore.domain.RecordMovement
import com.example.firestore.domain.TypeMovement
import com.example.firestore.domain.User
import com.example.firestore.domain.ZonePermission
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.annotation.meta.When
import javax.inject.Inject


@HiltViewModel
class ProductsViewModel @Inject constructor(private val auth: AuthService,private val dataBase: DataBaseService): ViewModel() {

private val _uiState = MutableStateFlow(ProductUiState())
    val uiState : StateFlow<ProductUiState> = _uiState

init {
    _uiState.update{
        it.copy(user= ActualUserLogged.getActualUser())
    }
}
    fun getFlowListOfProductsByCollection(collection:String){

        if(Connectivity.connectivityOK()){
            viewModelScope.launch {
                withContext(Dispatchers.IO){
                    dataBase.getFlowListOfProductsByCollection(collection).collect(){
                            collection->
                        _uiState.update {
                            it.copy(listOfProducts = collection)
                        }
                    }
                }
            }
        }else{
            showDialogAlert("SIN CONEXION DE DATOS MOVILES")
        }

    }

    fun showDialogInsertUnits(product:Product,receive:Boolean){
        _uiState.update {
                it.copy(showInputOutputUnits = true, productSelected =product ,
                    receive = receive)
        }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun onClickInsertUnits(){

        if (Connectivity.connectivityOK()){
            try {
                _uiState.value.units.toInt()
                when{
                    _uiState.value.receive && _uiState.value.units.toInt() > 0 ->
                        viewModelScope.launch {
                            dataBase.updateProductStockById(_uiState.value.productSelected,true,
                                _uiState.value.units.toInt()
                                ,uiState.value.user.zonePermission)
                            dataBase.writeRecordMovement(createRecordMovement(TypeMovement.RECEIVE))
                            getFlowListOfProductsByCollection(_uiState.value.productSelected.kind)
                            hideDialogs()
                        }

                    !_uiState.value.receive && enoughUnits(uiState.value.user.zonePermission) && _uiState.value.units.toInt() > 0 ->
                        viewModelScope.launch {
                            dataBase.updateProductStockById(_uiState.value.productSelected,false,
                                _uiState.value.units.toInt(),
                                uiState.value.user.zonePermission)
                            dataBase.writeRecordMovement(createRecordMovement(TypeMovement.DISPATCH))
                            getFlowListOfProductsByCollection(_uiState.value.productSelected.kind)
                            hideDialogs()
                        }

                    else -> showDialogAlert("REVISE LAS UNIDADES")
                }
            }catch (e: NumberFormatException){
                showDialogAlert("NO SE ADMITEN CARACTERES")
            }
        }else{
            showDialogAlert("SIN CONEXION DE DATOS MOVILES")
        }
    }
    @RequiresApi(Build.VERSION_CODES.O)
    private fun createRecordMovement(typeMovement: TypeMovement): RecordMovement{
        return RecordMovement(date = Time.actualDate(),
            userName = _uiState.value.user.name,
            typeMovement =typeMovement.name,
            productId = _uiState.value.productSelected.id,
            productDescription = _uiState.value.productSelected.characteristics,
            initialStock = getInitialStockByRecordMovement(),
            finalStock =getFinalStockByRecordMovement(typeMovement),
            kinOfProduct = _uiState.value.productSelected.kind,
            managedUnits = _uiState.value.units.toInt(),
            store = uiState.value.user.zonePermission)
    }
    private fun getInitialStockByRecordMovement(): Int {
        return when (_uiState.value.user.zonePermission){
            ZonePermission.AVILES.name -> _uiState.value.productSelected.stockAviles
            ZonePermission.GIJON.name -> _uiState.value.productSelected.stockGijon
            else-> _uiState.value.productSelected.stockAzsa
        }
    }
    private fun getFinalStockByRecordMovement(typeMovement: TypeMovement): Int {
        return when(_uiState.value.user.zonePermission){
            ZonePermission.AVILES.name ->{
                if(typeMovement.name == TypeMovement.RECEIVE.name){
                    _uiState.value.productSelected.stockAviles + _uiState.value.units.toInt()
                }else{
                    _uiState.value.productSelected.stockAviles - _uiState.value.units.toInt()
                }
            }
            ZonePermission.GIJON.name ->{
                if(typeMovement.name == TypeMovement.RECEIVE.name){
                    _uiState.value.productSelected.stockGijon + _uiState.value.units.toInt()
                }else{
                    _uiState.value.productSelected.stockGijon - _uiState.value.units.toInt()
                }
            }
            else -> {
                if(typeMovement.name == TypeMovement.RECEIVE.name){
                    _uiState.value.productSelected.stockAzsa + _uiState.value.units.toInt()
                }else{
                    _uiState.value.productSelected.stockAzsa - _uiState.value.units.toInt()
                }
            }
        }
    }
    private fun enoughUnits(zonePermission:String): Boolean {
        return when (zonePermission){
          ZonePermission.AVILES.name -> _uiState.value.productSelected.stockAviles>=_uiState.value.units.toInt()
            ZonePermission.GIJON.name -> _uiState.value.productSelected.stockGijon>=_uiState.value.units.toInt()
            else -> _uiState.value.productSelected.stockAzsa>=_uiState.value.units.toInt()
        }

    }
    fun onValueChanged(units:String){
        _uiState.update {
            it.copy(units = units)
        }
    }

    fun showDialogAlert(text:String){
        _uiState.update {
            it.copy(showAlertDialog = true, textAlertDialog = text)
        }
    }
    fun hideDialogs(){
        _uiState.update {
            it.copy(showInputOutputUnits = false, showAlertDialog = false,
                units = "")
        }
    }

    fun storeSelected(store:String){
        _uiState.update {
            it.copy(storeSelected=store)
        }
        hideDialogs()
    }
    fun chooseCorrectImage(kindProduct:String):Int{
       return when(kindProduct){
           Category.WIRE.name->R.drawable.wire
           Category.TRAY.name->R.drawable.bandeja
           Category.TUBE.name->R.drawable.tubo
           Category.MAGNETOTHERMAL.name->R.drawable.ias
           Category.CIRCUIT_BREAKER.name->R.drawable.disyuntor
           Category.DIFFERENTIAL.name->R.drawable.diferenciales
           Category.POWER_SUPPLY.name->R.drawable.fas
           Category.AUTOMATION.name->R.drawable.automata
           else -> {R.drawable.armarios}
       }
    }
    fun logOut(navigateToLogin:()->Unit){
        if (Connectivity.connectivityOK()){
            if(auth.logout()){
                navigateToLogin()
            }else{
                showDialogAlert("SE HA PRODUCIDO UN ERROR")
            }
        }else{
            showDialogAlert("SIN CONEXION DE DATOS MOVILES")
        }

    }
}
data class  ProductUiState(val user: User =User(),
                            val listOfProducts:List<Product> =emptyList(),
                            val showInputOutputUnits:Boolean=false,
                            val productSelected:Product= Product(),
                            val units:String="",
                            val receive:Boolean=false,
                            val showAlertDialog:Boolean=false,
                            val textAlertDialog:String="",
                            val connectivityOk:Boolean=false,
                           val listSore:List<String> = emptyList(),
                           val storeSelected:String = "")
