package com.example.firestore.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.firestore.screens.detail.DownLoadFilesScreen
import com.example.firestore.screens.detail.HomeScreen
import com.example.firestore.screens.login.LoginScreen
import com.example.firestore.screens.login.ManageAccountScreen
import com.example.firestore.screens.products.ProductScreen
import com.example.firestore.viewModels.login.Destination
import com.example.firestore.viewModels.login.LoginViewModel

@Composable
fun NavigationWrapper(viewModel: LoginViewModel= hiltViewModel()){
    val startDestination = when(viewModel.checkDestination()){
        Destination.HomeScreen -> HomeScreen
        Destination.LoginScreen -> LoginScreen

    }
    val navHostController = rememberNavController()

    NavHost(navController = navHostController, startDestination = startDestination) {
        composable<LoginScreen>{
            LoginScreen() {
                navHostController.navigate(HomeScreen)
            }
        }

        composable<HomeScreen>{
            HomeScreen(navigateToBack = {navHostController.popBackStack()},
                navigateToHome = {navHostController.navigate(HomeScreen)},
                navigateToNewScreen = {navHostController.navigate(ProductScreen(it))},
                navigateToAccount = {navHostController.navigate(ManageAccount)},
                navigateToDownLoadFile = {navHostController.navigate(DownLoadFile)}){
                navHostController.navigate(LoginScreen){
                    popUpTo<LoginScreen>() { inclusive = true }
                }
            }
        }

        composable<ProductScreen>{backStackEntry ->
            val category = backStackEntry.toRoute<ProductScreen>()
            ProductScreen(category = category.category,
                navigateToHome = {navHostController.navigate(HomeScreen)},
                navigateToBack = {navHostController.popBackStack()},
                navigateToAccount = {navHostController.navigate(ManageAccount)}) {
                navHostController.navigate(LoginScreen){
                    popUpTo<LoginScreen>() { inclusive = true }
                }
            }
        }

        composable <ManageAccount>{
            ManageAccountScreen(navigateToBack = {navHostController.popBackStack()},
                navigateToHome = {navHostController.navigate(HomeScreen)}
                ){
                navHostController.navigate(LoginScreen){
                    popUpTo<LoginScreen>() { inclusive = true }
                }
            }

        }
        composable<DownLoadFile> {
            DownLoadFilesScreen(navigateToBack = {navHostController.popBackStack()},
                navigateToHome = {navHostController.navigate(HomeScreen)},
                navigateToAccount = {navHostController.navigate(ManageAccount)}){
                navHostController.navigate(LoginScreen){
                    popUpTo<LoginScreen>() { inclusive = true }
                }
            }
        }
    }
}
