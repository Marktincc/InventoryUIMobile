package com.example.inventoryui.model

import kotlinx.serialization.Serializable

@Serializable
data class Product(
    val id: Long? = null,
    val nombreProducto: String,
    val cantidad: Int,
    val valor: Int,
    val providerId: Int? = null,
    val categoriaId: Int? = null,
    val proveedorNombre: String? = null,
    val categoriaNombre: String? = null
)

