package com.example.bakeryapp2

sealed class AuthoScreen(val route: String) {
    data object Login : AuthoScreen("login")
    data object SignUp : AuthoScreen("signup")
    data object Checkout : AuthoScreen("checkout")
}