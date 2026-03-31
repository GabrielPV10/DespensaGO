package com.example.despensago.data.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDate

/**
 * Representa un producto en el inventario de la despensa.
 *
 * [diasDuracion] = cuántos días le dura normalmente a la usuaria ese producto
 * desde el momento de la compra (ej. leche = 3, huevos = 10, arroz = 60).
 *
 * [fechaUltimaCompra] = día en que se compró/repuso. Se almacena como String
 * en formato ISO (yyyy-MM-dd) porque Room no soporta LocalDate de forma nativa.
 * Usamos TypeConverters en AppDatabase para la conversión automática.
 */
@Entity(tableName = "productos")
data class Producto(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,

    val nombre: String,

    /** Unidad de medida: "piezas", "litros", "kg", "gramos", "paquetes", etc. */
    val unidad: String = "piezas",

    /** Cantidad actual disponible */
    val cantidadActual: Float = 1f,

    /** Días que normalmente dura este producto desde la compra */
    val diasDuracion: Int = 7,

    /** Fecha en que se compró o repuso por última vez (ISO: yyyy-MM-dd) */
    val fechaUltimaCompra: String = LocalDate.now().toString(),

    /** Categoría para agrupar en la lista de compras */
    val categoria: CategoriaProducto = CategoriaProducto.OTROS
)

enum class CategoriaProducto {
    LACTEOS,
    FRUTAS_VERDURAS,
    CARNES,
    GRANOS_CEREALES,
    BEBIDAS,
    LIMPIEZA,
    OTROS
}

/** Estado calculado en tiempo real según diasDuracion y fechaUltimaCompra */
enum class EstadoProducto {
    BIEN,      // 🟢 Más de 2 días restantes
    CRITICO,   // 🟡 1-2 días restantes
    AGOTADO    // 🔴 0 días o menos (ya se acabó o está por acabarse hoy)
}