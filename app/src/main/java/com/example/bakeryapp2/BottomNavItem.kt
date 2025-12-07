package com.example.bakeryapp2

sealed class BottomNavItem (val title: String, val icon: Int, val screenRoute: String) {
    object Home : BottomNavItem("Home", R.drawable.baseline_home_24, "home")
    object Menu : BottomNavItem("Menu", R.drawable.baseline_menu_24, "menu")
    object Cart : BottomNavItem("Cart", R.drawable.outline_add_shopping_cart_24, "cart")
}