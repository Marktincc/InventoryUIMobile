package com.example.inventoryui.data.repository

import android.content.Context
import com.example.inventoryui.model.Category
import com.example.inventoryui.network.ApiClient

class CategoryRepository(context: Context) {

    private val apiService = ApiClient.getApiService(context)

    suspend fun getCategories(): List<Category> {
        return apiService.getCategories()
    }

    suspend fun getCategory(id: Long): Category {
        return apiService.getCategory(id)
    }

    suspend fun createCategory(category: Category) {
        apiService.createCategory(category)
    }

    suspend fun updateCategory(id: Long, category: Category) {
        apiService.updateCategory(id, category)
    }

    suspend fun deleteCategory(id: Long) {
        apiService.deleteCategory(id)
    }
}