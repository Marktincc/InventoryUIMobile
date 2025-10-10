package com.example.inventoryui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.inventoryui.data.repository.ProductRepository
import com.example.inventoryui.model.Product
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ProductViewModel(private val repository: ProductRepository) : ViewModel() {
    private val _error = MutableStateFlow<String?>(null)
    val error = _error.asStateFlow()
    
    private val _products = MutableStateFlow<List<Product>>(emptyList())
    val products = _products.asStateFlow()

    private val _selectedProduct = MutableStateFlow<Product?>(null)
    val selectedProduct: StateFlow<Product?> = _selectedProduct

    init {
        loadProducts()
    }

    fun loadProducts() {
        viewModelScope.launch {
            try {
                _products.value = repository.getProducts()
            } catch (e: Exception) {
                e.printStackTrace()
                _products.value = emptyList()
                _error.value = e.message ?: "Error al cargar los productos"
            }
        }
    }

    fun loadProduct(id: Long) {
        viewModelScope.launch {
            try {
                _selectedProduct.value = repository.getProduct(id)
            } catch (e: Exception) {
                e.printStackTrace()
                _error.value = e.message ?: "Error al cargar el producto"
                _selectedProduct.value = null
            }
        }
    }

    fun clearSelectedProduct() {
        _selectedProduct.value = null
    }

    fun updateProduct(id: Long, product: Product) {
        viewModelScope.launch {
            try {
                repository.updateProduct(id, product)
                loadProducts()
                _selectedProduct.value = product.copy(id = id) // Update selected product in ViewModel
            } catch (e: Exception) {
                e.printStackTrace()
                _error.value = e.message ?: "Error al actualizar el producto"
            }
        }
    }

    fun createProduct(product: Product) {
        viewModelScope.launch {
            try {
                repository.createProduct(product)
                loadProducts()
            } catch (e: Exception) {
                e.printStackTrace()
                _error.value = e.message ?: "Error al crear el producto"
            }
        }
    }

    fun deleteProduct(id: Long) {
        viewModelScope.launch {
            try {
                repository.deleteProduct(id)
                loadProducts()
            } catch (e: Exception) {
                e.printStackTrace()
                _error.value = e.message ?: "Error al eliminar el producto"
            }
        }
    }

}
