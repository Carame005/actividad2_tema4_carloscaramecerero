package com.example.actividad2_tema4_carloscaramecerero.model

import androidx.annotation.DrawableRes
import com.example.actividad2_tema4_carloscaramecerero.R

data class Tienda(
    val nombre: String,
    val calle: String,
    val productoPrincipal: String,
    val latitud: Double,
    val longitud: Double,
    val descripcion: String,
    val oferta: Boolean,
    @DrawableRes val fotoRes: Int
)

fun sampleTiendas(): List<Tienda> = listOf(
    Tienda(
        "Librería Cádiz",
        "Calle Ancha, 12",
        "Libros y cómics",
        36.5280,
        -6.2890,
        "Librería con gran selección de literatura contemporánea y cómics. Personal amable.",
        oferta = true,
        fotoRes = R.drawable.libreria
    ),
    Tienda(
        "Frutería La Marina",
        "Pza. de la Candelaria, 3",
        "Frutas y verduras frescas",
        36.5255,
        -6.2847,
        "Frutas locales de temporada y entrega a domicilio. Productos ecológicos.",
        oferta = false,
        fotoRes = R.drawable.fruteria
    ),
    Tienda(
        "Electrónica Bahía",
        "Av. Ana de Viya, 45",
        "Pequeños electrodomésticos",
        36.5288,
        -6.3002,
        "Reparaciones y venta de accesorios electrónicos. Garantía 2 años.",
        oferta = true,
        fotoRes = R.drawable.electronica
    ),
    Tienda(
        "Moda Puerto",
        "Calle Real, 7",
        "Ropa y complementos",
        36.5271,
        -6.2895,
        "Boutique con marcas locales y tallas para toda la familia.",
        oferta = false,
        fotoRes = R.drawable.ropa
    ),
    Tienda(
        "Café Cádiz",
        "C. Columela, 2",
        "Cafetería y pastelería",
        36.5262,
        -6.2920,
        "Cafés especiales y pasteles artesanos. Ambiente tranquilo.",
        oferta = true,
        fotoRes = R.drawable.cafe
    ),
    Tienda(
        "Deportes La Caleta",
        "Paseo Marítimo, 1",
        "Artículos deportivos",
        36.5310,
        -6.3005,
        "Tienda con material para surf y running. Servicio personalizado.",
        oferta = false,
        fotoRes = R.drawable.deportes
    )
)