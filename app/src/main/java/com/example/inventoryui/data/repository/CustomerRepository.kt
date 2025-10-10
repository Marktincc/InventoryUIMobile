package com.example.inventoryui.data.repository

import android.content.Context
import com.example.inventoryui.model.Customer
import com.example.inventoryui.network.ApiClient

class CustomerRepository(context: Context) {

    private val sessionManager = com.example.inventoryui.data.SessionManager
    private val apiService = ApiClient.getApiService(context)

    suspend fun getCustomers(): List<Customer> {
        return apiService.getCustomers()
    }

    suspend fun getCustomer(id: Long): Customer {
        return apiService.getCustomer(id)
    }

    suspend fun createCustomer(customer: Customer): Unit {
        return apiService.createCustomer(customer)
    }

    suspend fun updateCustomer(id: Long, customer: Customer): Unit {
        return apiService.updateCustomer(id, customer)
    }

    suspend fun deleteCustomer(id: Long) {
        apiService.deleteCustomer(id)
    }
}