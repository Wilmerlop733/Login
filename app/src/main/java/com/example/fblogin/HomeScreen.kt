package com.example.fblogin

import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.navigation.NavController

import com.example.fblogin.viewmodel.AuthViewModel


@Composable
fun HomeScreen(nav: NavController, vm: AuthViewModel) {

    Column {
        Text("Bienvenido")

        Button(onClick = {
            vm.logout()
        }) {
            Text("Cerrar sesión")
        }
    }
}
