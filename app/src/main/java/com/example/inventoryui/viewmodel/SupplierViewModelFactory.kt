package com.example.inventoryui.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.inventoryui.data.repository.SupplierRepository
import com.example.inventoryui.data.repository.ProductRepository

class SupplierViewModelFactory(private val context: Context) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(SupplierViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return SupplierViewModel(SupplierRepository(context), ProductRepository(context), context) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}