package com.example.fblogin

import androidx.compose.foundation.layout.Column
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.navigation.NavController
import com.example.fblogin.viewmodel.AuthViewModel

@Composable
fun LoginScreen(nav: NavController, vm: AuthViewModel) {

    var email by remember { mutableStateOf("") }
    var pass by remember { mutableStateOf("") }
    val state by vm.state.collectAsState()

    Column {
        Text("Login")

        OutlinedTextField(email, { email = it }, label = { Text("Email") })
        OutlinedTextField(pass, { pass = it }, label = { Text("Password") })

        Button(onClick = { vm.login(email, pass) }) {
            Text("Entrar")
        }

        TextButton(onClick = { nav.navigate("register") }) {
            Text("Ir a registro")
        }

        Text(state)

        if (state == "SUCCESS") {
            LaunchedEffect(Unit) {
                nav.navigate("home") {
                    popUpTo("login") { inclusive = true }
                }
            }
        }
    }
}
