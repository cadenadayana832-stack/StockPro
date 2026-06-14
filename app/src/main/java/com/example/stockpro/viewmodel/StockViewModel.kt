package com.example.stockpro.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.example.stockpro.data.Producto

class StockViewModel : ViewModel() {

    val productos = mutableStateListOf(
        Producto(1, "Arroz 50kg",   "Saco de arroz grano largo",  45.00, 12),
        Producto(2, "Aceite 1L",    "Aceite vegetal de girasol",   3.50,  4),
        Producto(3, "Azúcar 25kg",  "Azúcar blanca refinada",     22.00,  0),
        Producto(4, "Harina 50kg",  "Harina de trigo todo uso",   38.00,  7),
        Producto(5, "Sal 10kg",     "Sal yodada de mesa",          5.00,  3),
        Producto(6, "Fideo 500g",   "Fideo spaghetti número 5",    1.25, 20)
    )

    fun obtenerProducto(id: Int): Producto? {
        return productos.find { it.id == id }
    }

    fun actualizarStock(id: Int, nuevaCantidad: Int) {
        val index = productos.indexOfFirst { it.id == id }
        if (index != -1) {
            productos[index] = productos[index].copy(stockActual = nuevaCantidad)
        }
    }

    fun calcularValorTotalInventario(): Double {
        return productos.sumOf { it.precio * it.stockActual }
    }

    fun obtenerProductosEnRiesgo(): List<Producto> {
        return productos.filter { it.stockActual < 5 }
    }
}