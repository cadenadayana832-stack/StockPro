package com.example.stockpro

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.stockpro.ui.screens.CatalogoScreen
import com.example.stockpro.ui.screens.EdicionStockScreen
import com.example.stockpro.ui.screens.LoginScreen
import com.example.stockpro.ui.screens.ReporteScreen
import com.example.stockpro.viewmodel.StockViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val navController = rememberNavController()
            val stockViewModel: StockViewModel = viewModel()

            NavHost(navController = navController, startDestination = "login") {

                composable("login") {
                    LoginScreen(navController)
                }

                composable("catalogo/{nombre}") { backStackEntry ->
                    val nombre = backStackEntry.arguments?.getString("nombre") ?: ""
                    CatalogoScreen(navController, nombre, stockViewModel)
                }

                composable("edicion/{productoId}") { backStackEntry ->
                    val id = backStackEntry.arguments?.getString("productoId")?.toInt() ?: 0
                    EdicionStockScreen(navController, id, stockViewModel)
                }

                composable("reporte") {
                    ReporteScreen(navController, stockViewModel)
                }
            }
        }
    }
}