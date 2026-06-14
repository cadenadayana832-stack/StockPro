package com.example.stockpro.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.stockpro.viewmodel.StockViewModel

@Composable
fun EdicionStockScreen(
    navController: NavController,
    productoId: Int,
    viewModel: StockViewModel
) {
    val producto = viewModel.obtenerProducto(productoId)

    if (producto == null) {
        Text("Producto no encontrado")
        return
    }

    Column(
        modifier = Modifier.fillMaxSize().padding(32.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = producto.nombre,
            style = MaterialTheme.typography.headlineSmall
        )
        Spacer(Modifier.height(8.dp))
        Text(text = producto.descripcion)
        Spacer(Modifier.height(24.dp))

        Text(
            text = "${producto.stockActual}",
            style = MaterialTheme.typography.displayLarge
        )
        Text("unidades en stock")
        Spacer(Modifier.height(24.dp))

        Row {
            Button(
                onClick = {
                    viewModel.actualizarStock(productoId, producto.stockActual - 1)
                },
                enabled = producto.stockActual > 0
            ) {
                Text("- Restar")
            }

            Spacer(Modifier.width(16.dp))

            Button(
                onClick = {
                    viewModel.actualizarStock(productoId, producto.stockActual + 1)
                }
            ) {
                Text("+ Sumar")
            }
        }

        Spacer(Modifier.height(32.dp))

        OutlinedButton(onClick = { navController.popBackStack() }) {
            Text("Guardar y Volver")
        }
    }
}