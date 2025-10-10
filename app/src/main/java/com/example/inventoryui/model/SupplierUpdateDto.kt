package com.example.inventoryui.model

import kotlinx.serialization.Serializable

@Serializable
data class SupplierUpdateDto(
    val nombre: String,
    val nit: String,
    val direccion: String,
    val telefono: String,
    val correo: String
)