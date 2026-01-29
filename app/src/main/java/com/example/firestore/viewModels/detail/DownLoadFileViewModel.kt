package com.example.firestore.viewModels.detail

import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.firestore.auxs.Time
import com.example.firestore.auxs.WriteFiles
import com.example.firestore.data.AuthService
import com.example.firestore.data.Connectivity
import com.example.firestore.data.DataBaseService
import com.example.firestore.domain.ActualUserLogged
import com.example.firestore.domain.Product
import com.example.firestore.domain.ProductsCategory
import com.example.firestore.domain.RecordMovement
import com.example.firestore.domain.Store
import com.example.firestore.domain.TypeMovement
import com.example.firestore.domain.User
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext
import javax.inject.Inject

@RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
@HiltViewModel
class DownLoadFileViewModel @Inject constructor(private val auth: AuthService,private val dataBase: DataBaseService): ViewModel() {

    @RequiresApi(Build.VERSION_CODES.O)
    @OptIn(ExperimentalMaterial3Api::class)
    private val _uiState = MutableStateFlow(DownLoadFilesUiState())
    @RequiresApi(Build.VERSION_CODES.O)
    val uiState : StateFlow<DownLoadFilesUiState> = _uiState
    private val listCategories = ProductsCategory.listCategoryProducts.map { lst->lst.category.toString() }

    init {
        _uiState.update { it ->
            it.copy(listProductCategory = listCategories,
                dateSelectedString = Time.actualDate(),
                dateSelected = Time.actualDateTimeOnMillis(),
                categorySelected = listCategories[0],
                user = ActualUserLogged.getActualUser(),
                listSore = Store.listStore
            )
        }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun getListOfReceiveAndDispatchByDateAndCategory(typeMovement: TypeMovement){

            if(Connectivity.connectivityOK() ){
                if(checkCorrectDate()){
                    viewModelScope.launch {
                        val result = withContext(Dispatchers.IO){
                            async {
                                val file = WriteFiles.createNewFileInDirectory("MOVEMENTS")
                                _uiState.update {
                                    it.copy(listOfMovements =dataBase.getListMovement() )
                                }
                                if(file!=null){
                                    WriteFiles.writeDataInFile(file,listOfMovementsByDateAndTypeMovementQAndCategoryProduct(typeMovement))
                                }else{
                                    false
                                }
                            }
                        }
                        val successfulDownload = result.await()
                        if(successfulDownload){
                            showDialogAlert("SE HA DESCARGADO EL ARCHIVO")
                        }else{
                            showDialogAlert("SE HA PRODUCIDO UN ERROR")
                        }
                    }

                }else{
                    showDialogAlert("REVISE LA FECHA")
                }
            }else{
                showDialogAlert("SIN CONEXION DE DATOS MOVILES")
            }
    }
    private fun listOfMovementsByDateAndTypeMovementQAndCategoryProduct(typeMovement: TypeMovement): List<RecordMovement> {
        return _uiState.value.listOfMovements.filter {
            Time.convertStringDateToLong(it.date) <= Time.actualDateTimeOnMillis()
        }
        .filter {
            it.kinOfProduct == _uiState.value.categorySelected
        }.filter {
            it.typeMovement == typeMovement.name
        }
    }

    fun getListAllMovements(){
        if(Connectivity.connectivityOK()){
            viewModelScope.launch {
                val result = withContext(Dispatchers.IO){
                    async {
                        val file = WriteFiles.createNewFileInDirectory("ALL_MOVEMENTS")
                        _uiState.update {
                            it.copy(listOfMovements =dataBase.getListMovement() )
                        }
                        if(file!=null){
                            WriteFiles.writeDataInFile(file,_uiState.value.listOfMovements)
                        }else{
                            false
                        }
                    }
                }
                val successfulDownload = result.await()
                if(successfulDownload){
                    showDialogAlert("SE HA DESCARGADO EL ARCHIVO")
                }else{
                    showDialogAlert("SE HA PRODUCIDO UN ERROR")
                }
            }
        }else{
            showDialogAlert("SIN CONEXION DE DATOS MOVILES")
        }
    }

    fun getListOfProductByCategory(){
        if(Connectivity.connectivityOK()){
            viewModelScope.launch {
                val result = withContext(Dispatchers.IO){
                    async {
                        val file = WriteFiles.createNewFileInDirectory(_uiState.value.categorySelected)
                        val listProduct = dataBase.getListProductByCategory(_uiState.value.categorySelected)
                        if(file!=null){
                            WriteFiles.writeDataInFile(file,listProduct)
                        }else{
                            false
                        }
                    }
                }
                val successfulDownload = result.await()
                if(successfulDownload){
                    showDialogAlert("SE HA DESCARGADO EL ARCHIVO")
                }else{
                    showDialogAlert("SE HA PRODUCIDO UN ERROR")
                }
            }

        }else{
            showDialogAlert("SIN CONEXION DE DATOS MOVILES")
        }
    }
    fun getListAllProducts(){
        if(Connectivity.connectivityOK()){

            viewModelScope.launch {
                val result = withContext(Dispatchers.IO){
                    async {
                        val file = WriteFiles.createNewFileInDirectory("ALL_PRODUCTS")
                        val listOfProducts = mutableListOf<Product>()
                        _uiState.value.listProductCategory.forEach {
                           val tempList = dataBase.getListProductByCategory(it)
                            if(!tempList.isEmpty()){
                                listOfProducts.addAll(tempList)
                            }

                        }
                        if (file!=null){
                            WriteFiles.writeDataInFile(file,listOfProducts)
                        }else{
                            false
                        }
                    }
                }
                val successfulDownload = result.await()
                if(successfulDownload){
                    showDialogAlert("SE HA DESCARGADO EL ARCHIVO")
                }else{
                    showDialogAlert("SE HA PRODUCIDO UN ERROR")
                }
            }

        } else{
            showDialogAlert("SIN CONEXION DE DATOS MOVILES")
        }
    }

    fun showDialogAlert(text:String){
        _uiState.update {
            it.copy(showAlertDialog = true, textAlertDialog = text)
        }
    }
    fun hideDialogs(){
        _uiState.update {
            it.copy(showAlertDialog = false, expandMenuCategory = false)
        }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun checkCorrectDate(): Boolean {
       return _uiState.value.dateSelected <=Time.actualDateTimeOnMillis()
    }

    @OptIn(ExperimentalMaterial3Api::class)
    fun showCategoriesMenu(){
        _uiState.update {
            it.copy(expandMenuCategory = true)
        }
    }
    @OptIn(ExperimentalMaterial3Api::class)
    fun showDataPicker(){
        _uiState.update {
            it.copy(showDataPicker = true)
        }
    }

    @OptIn(ExperimentalMaterial3Api::class)
    fun hideMenuCategories(){
        _uiState.update {
            it.copy(expandMenuCategory = false)
        }
    }
    @OptIn(ExperimentalMaterial3Api::class)
    fun hideDataPicker(){
        _uiState.update {
            it.copy(showDataPicker = false)
        }
    }
    @OptIn(ExperimentalMaterial3Api::class)
    fun categorySelected(categorySelected:String){
        _uiState.update {
            it.copy(categorySelected = categorySelected)
        }
    }
    fun storeSelected(store:String){
        _uiState.update {
            it.copy(storeSelected=store)
        }
        hideDialogs()
    }
    @RequiresApi(Build.VERSION_CODES.O)
    fun onChangeValueDate(date:Long?) {
        date?.let { it ->
            _uiState.update {
                it.copy(dateSelected = date , dateSelectedString = Time.convertLongDateToString(date))
            }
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
data class DownLoadFilesUiState @RequiresApi(Build.VERSION_CODES.O)
@OptIn(ExperimentalMaterial3Api::class)
constructor(val listProductCategory: List<String> = emptyList(),
            val categorySelected: String="",
            val user: User =User(),
            val expandMenuCategory:Boolean=false,
            val expandMenuMovements:Boolean=false,
            val showDataPicker:Boolean=false,
            val dateSelected:Long=1L,
            val dateSelectedString:String="",
            val showAlertDialog:Boolean=false,
            val textAlertDialog:String="",
            val listOfMovements: List<RecordMovement> = emptyList(),
            val listSore:List<String> = emptyList(),
            val storeSelected:String = "",

)