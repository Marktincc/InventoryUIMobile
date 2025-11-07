package com.example.inventoryui.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.inventoryui.data.repository.ProductRepository
import com.example.inventoryui.model.Product
import es.dmoral.toasty.Toasty
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class ProductViewModel(private val repository: ProductRepository, private val context: Context) : ViewModel() {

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
                Toasty.error(context, e.message ?: "Error al cargar los productos").show()
            }
        }
    }

    fun loadProduct(id: Long) {
        viewModelScope.launch {
            try {
                _selectedProduct.value = repository.getProduct(id)
            } catch (e: Exception) {
                e.printStackTrace()
                Toasty.error(context, e.message ?: "Error al cargar el producto").show()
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
                Toasty.success(context, "Producto actualizado con éxito").show()
            } catch (e: Exception) {
                e.printStackTrace()
                Toasty.error(context, e.message ?: "Error al actualizar el producto").show()
            }
        }
    }

    fun createProduct(product: Product) {
        viewModelScope.launch {
            try {
                repository.createProduct(product)
                loadProducts()
                Toasty.success(context, "Producto creado con éxito").show()
            } catch (e: Exception) {
                e.printStackTrace()
                Toasty.error(context, e.message ?: "Error al crear el producto").show()
            }
        }
    }

    fun deleteProduct(id: Long) {
        viewModelScope.launch {
            try {
                repository.deleteProduct(id)
                loadProducts()
                Toasty.success(context, "Producto eliminado con éxito").show()
            } catch (e: Exception) {
                e.printStackTrace()
                Toasty.error(context, e.message ?: "Error al eliminar el producto").show()
            }
        }
    }

}
