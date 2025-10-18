package com.example.practica1moviles22200136.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.practica1moviles22200136.presentation.home.HomeScreen
import com.example.practica1moviles22200136.presentation.pages.PhysicalActivityLog
import com.example.practica1moviles22200136.presentation.pages.SportsCarCatalog
import com.example.practica1moviles22200136.presentation.pages.WaterCalculatorScreen

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = "home"){
        composable("home") { HomeScreen(navController) }
        composable("waterCalculator") { WaterCalculatorScreen(navController) }
        composable("physicalActivityLog") {PhysicalActivityLog(navController)}
        composable("carCatalog") { SportsCarCatalog(navController) }
    }

}
