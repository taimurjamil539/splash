package com.example.splashscreen

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun navgraph() {
    AppConfig.base_url
val navController= rememberNavController()
    NavHost(navController=navController, startDestination = "splash"){
        composable("splash"){Splash(navController)}
        composable("home"){homescreen(navController)}
    }



}