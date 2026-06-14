package com.example.foodapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.foodapp.dashboard.MainScreen
import com.example.foodapp.ui.theme.navigation.Screen
import com.example.foodapp.viewModel.MainViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppNavHost()
        }
    }
}

@Composable
fun AppNavHost(){

    val navController= rememberNavController()
    val vm: MainViewModel= viewModel()

    NavHost(navController=navController, startDestination = Screen.Home.route){


        composable(route= Screen.Home.route){

            MainScreen(

                viewModel=vm,
                onOpemItems = {id, title ->

            // ye function sir se guzar rha he bad me dekhonga bhar ki bhatti me jae         navController.navigate(Screen.Items.createRoute(id,title))
                }
            )
        }
    }
}