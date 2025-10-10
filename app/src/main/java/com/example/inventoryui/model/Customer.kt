package com.example.inventoryui.model

import kotlinx.serialization.Serializable




@Serializable
data class Customer(
    val id: Long? = null,
    val nombre: String,
    val apellidos: String,
    val direccion: String,
    val correo: String,
    val telefono: String,
    val rol: String,
    val estado: Boolean,
    val password: String? = null
)