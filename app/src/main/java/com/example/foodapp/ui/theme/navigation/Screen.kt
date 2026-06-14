package com.example.foodapp.ui.theme.navigation

import okhttp3.Route

sealed class Screen (val route: String){
    data object Home: Screen("home")
}