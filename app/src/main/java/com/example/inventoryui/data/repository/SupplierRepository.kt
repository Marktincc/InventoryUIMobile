package com.example.inventoryui.data.repository

import android.content.Context
import com.example.inventoryui.model.Supplier
import com.example.inventoryui.network.ApiClient

class SupplierRepository(context: Context) {

    private val apiService = ApiClient.getApiService(context)

    suspend fun getSuppliers(): List<Supplier> {
        return apiService.getSuppliers()
    }

    suspend fun getSupplier(id: Long): Supplier {
        return apiService.getSupplier(id)
    }

    suspend fun createSupplier(supplier: Supplier) {
        apiService.createSupplier(supplier)
    }

    suspend fun updateSupplier(id: Long, supplier: Supplier) {
        apiService.updateSupplier(id, supplier)
    }

    suspend fun deleteSupplier(id: Long) {
        apiService.deleteSupplier(id)
    }
}