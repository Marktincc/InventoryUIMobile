package com.example.inventoryui.model

import kotlinx.serialization.Serializable

@Serializable
data class ProductUpdateDto(
    val nombreProducto: String,
    val cantidad: Int,
    val valor: Int,
    val providerId: Int? = null,
    val categoriaId: Int? = null,

)