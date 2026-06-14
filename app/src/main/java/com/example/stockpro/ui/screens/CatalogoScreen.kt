package com.example.stockpro.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.List
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.stockpro.viewmodel.StockViewModel

@Composable
fun CatalogoScreen(
    navController: NavController,
    nombre: String,
    viewModel: StockViewModel
) {
    var mostrarCriticos by remember { mutableStateOf(false) }

    val listaActual = if (mostrarCriticos)
        viewModel.obtenerProductosEnRiesgo()
    else
        viewModel.productos

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = { navController.navigate("reporte") }) {
                Icon(Icons.Default.List, contentDescription = "Reporte")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            Text(
                text = "Operario: $nombre",
                style = MaterialTheme.typography.titleMedium
            )

            Spacer(Modifier.height(8.dp))

            Row {
                Button(onClick = { mostrarCriticos = false }) {
                    Text("Ver Todo")
                }
                Spacer(Modifier.width(8.dp))
                Button(onClick = { mostrarCriticos = true }) {
                    Text("Stock Crítico")
                }
            }

            Spacer(Modifier.height(8.dp))

            LazyColumn {
                items(listaActual) { producto ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                            .clickable {
                                navController.navigate("edicion/${producto.id}")
                            }
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = producto.nombre,
                                style = MaterialTheme.typography.titleSmall
                            )
                            Text("Precio: $${producto.precio}")
                            Text(
                                text = "Stock: ${producto.stockActual}",
                                color = if (producto.stockActual < 5) Color.Red
                                else Color.Unspecified
                            )
                        }
                    }
                }
            }
        }
    }
}