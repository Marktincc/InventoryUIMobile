package com.example.inventoryui.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.inventoryui.data.SessionManager
import com.example.inventoryui.data.repository.SupplierRepository
import com.example.inventoryui.data.repository.ProductRepository
import com.example.inventoryui.model.Supplier
import com.example.inventoryui.model.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SupplierViewModel(private val appContext: Context) : ViewModel() {
    private val _suppliers = MutableStateFlow<List<Supplier>>(emptyList())
    val suppliers = _suppliers.asStateFlow()

    private var token: String? = null

    init {
        viewModelScope.launch {
            SessionManager.getToken(appContext).collect {
                token = it
                if (!token.isNullOrEmpty()) {
                    loadSuppliers()
                }
            }
        }
    }

    fun loadSuppliers() {
        viewModelScope.launch {
            token?.let {
                try {
                    val result = SupplierRepository.getAllSuppliers(it)
                    _suppliers.value = result
                } catch (e: Exception) {
                    e.printStackTrace()
                    _suppliers.value = emptyList()
                }
            }
        }
    }

    fun createSupplier(supplier: Supplier) {
        viewModelScope.launch {
            token?.let {
                try {
                    SupplierRepository.createSupplier(it, supplier)
                    loadSuppliers()
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
        }
    }

    fun updateSupplier(supplier: Supplier) {
        viewModelScope.launch {
            token?.let {
                try {
                    SupplierRepository.updateSupplier(it, supplier.id, supplier)
                    loadSuppliers()
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
        }
    }

    fun deleteSupplier(id: Int) {
        viewModelScope.launch {
            token?.let {
                try {
                    SupplierRepository.deleteSupplier(it, id)
                    loadSuppliers()
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
        }
    }

    // En SupplierViewModel
    fun getProductsForSupplier(supplierId: Int): StateFlow<List<Product>> {
        val _productsForSupplier = MutableStateFlow<List<Product>>(emptyList())
        viewModelScope.launch {
            token?.let {
                try {
                    val products = ProductRepository.getProductsBySupplier(it, supplierId)
                    _productsForSupplier.value = products
                } catch (e: Exception) {
                    e.printStackTrace()
                    _productsForSupplier.value = emptyList()
                }
            }
        }
        return _productsForSupplier.asStateFlow()
    }
}