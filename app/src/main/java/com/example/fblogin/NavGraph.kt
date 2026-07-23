package com.example.fblogin.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

import com.example.fblogin.HomeScreen
import com.example.fblogin.LoginScreen
import com.example.fblogin.RegisterScreen
import com.example.fblogin.viewmodel.AuthViewModel


@Composable
fun NavGraph(viewModel: AuthViewModel) {

    val navController = rememberNavController()

    val logged by viewModel.logged.collectAsState()


    NavHost(
        navController = navController,
        startDestination = "login"
    ) {


        composable("login") {
            LoginScreen(navController, viewModel)
        }


        composable("register") {
            RegisterScreen(navController, viewModel)
        }


        composable("home") {
            HomeScreen(navController, viewModel)
        }
    }


    LaunchedEffect(logged) {

        if (logged) {

            navController.navigate("home") {

                popUpTo("login") {
                    inclusive = true
                }
            }

        } else {

            navController.navigate("login") {

                popUpTo("home") {
                    inclusive = true
                }
            }
        }
    }
}
