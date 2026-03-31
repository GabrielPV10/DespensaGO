package com.example.despensago.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Representa un artículo pendiente de comprar.
 *
 * Puede originarse de dos formas:
 * 1. Automático: cuando un [Producto] del inventario llega a estado AGOTADO/CRITICO.
 * 2. Manual: la usuaria lo agrega directamente desde la pantalla de compras.
 *
 * [productoId] es null si fue agregado manualmente (sin producto en inventario).
 * Cuando [comprado] = true y la usuaria confirma, el inventario se actualiza.
 */
@Entity(tableName = "lista_compras")
data class ItemCompra(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val nombre: String,

    val cantidad: String = "1",

    val unidad: String = "piezas",

    val categoria: String = "OTROS",

    /** true = ya lo metió al carrito / ya lo compró */
    val comprado: Boolean = false,

    /**
     * ID del producto en el inventario al que pertenece este item.
     * Null si fue agregado manualmente.
     */
    val productoId: Int? = null
)