package com.example.inventoryui.model

import kotlinx.serialization.Serializable

@Serializable
data class CategoryUpdateDto(
    val name: String
)