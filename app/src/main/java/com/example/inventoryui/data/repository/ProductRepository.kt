package com.example.inventoryui.data.repository

import android.content.Context
import com.example.inventoryui.model.Product
import com.example.inventoryui.network.ApiClient

class ProductRepository(context: Context) {

    private val apiService = ApiClient.getApiService(context)

    suspend fun getProducts(): List<Product> {
        return apiService.getProducts()
    }

    suspend fun getProduct(id: Long): Product {
        return apiService.getProduct(id)
    }

    suspend fun createProduct(product: Product) {
        apiService.createProduct(product)
    }

    suspend fun updateProduct(id: Long, product: Product) {
        apiService.updateProduct(id, product)
    }

    suspend fun deleteProduct(id: Long) {
        apiService.deleteProduct(id)
    }
}
