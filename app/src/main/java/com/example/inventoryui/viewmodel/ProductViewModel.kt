package com.example.inventoryui.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.example.inventoryui.data.SessionManager
import com.example.inventoryui.data.repository.ProductRepository
import com.example.inventoryui.model.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ProductViewModel(private val appContext: Context) : ViewModel() {
    private val _error = MutableStateFlow<String?>(null)
    val error = _error.asStateFlow()
    
    private val _products = MutableStateFlow<List<Product>>(emptyList())
    val products = _products.asStateFlow()

    private var token: String? = null

    init {
        viewModelScope.launch {
            SessionManager.getToken(appContext).collect { newToken ->
                token = newToken
                if (!token.isNullOrEmpty()) {
                    loadProducts()
                }
            }
        }
    }

    fun loadProducts() {
        viewModelScope.launch {
            token?.let { currentToken ->
                try {
                    val result = ProductRepository.getAllProducts(currentToken)
                    _products.value = result
                } catch (e: Exception) {
                    e.printStackTrace()
                    _products.value = emptyList()
                    _error.value = e.message ?: "Error al cargar los productos"
                }
            }
        }
    }

    fun clearError() {
        _error.value = null
    }

    fun updateProduct(id: Long, product: Product) {
        viewModelScope.launch {
            token?.let { currentToken ->
                try {
                    ProductRepository.updateProduct(currentToken, id, product.copy(id = id))
                    loadProducts()
                } catch (e: Exception) {
                    e.printStackTrace()
                    _error.value = e.message ?: "Error al actualizar el producto"
                }
            }
        }
    }

    fun createProduct(product: Product) {
        viewModelScope.launch {
            token?.let { currentToken ->
                try {
                    ProductRepository.createProduct(currentToken, product)
                    loadProducts()
                } catch (e: Exception) {
                    e.printStackTrace()
                    _error.value = e.message ?: "Error al crear el producto"
                }
            }
        }
    }

    fun deleteProduct(id: Long) {
        viewModelScope.launch {
            token?.let { currentToken ->
                try {
                    ProductRepository.deleteProduct(currentToken, id)
                    loadProducts()
                } catch (e: Exception) {
                    e.printStackTrace()
                    _error.value = e.message ?: "Error al eliminar el producto"
                }
            }
        }
    }

}

