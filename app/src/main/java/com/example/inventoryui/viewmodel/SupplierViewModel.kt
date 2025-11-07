package com.example.inventoryui.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.inventoryui.data.repository.SupplierRepository
import com.example.inventoryui.data.repository.ProductRepository
import com.example.inventoryui.model.Supplier
import es.dmoral.toasty.Toasty
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SupplierViewModel(private val supplierRepository: SupplierRepository, private val productRepository: ProductRepository, private val context: Context) : ViewModel() {
    private val _suppliers = MutableStateFlow<List<Supplier>>(emptyList())
    val suppliers = _suppliers.asStateFlow()

    private val _selectedSupplier = MutableStateFlow<Supplier?>(null)
    val selectedSupplier: StateFlow<Supplier?> = _selectedSupplier

    init {
        loadSuppliers()
    }

    fun loadSuppliers() {
        viewModelScope.launch {
            try {
                _suppliers.value = supplierRepository.getSuppliers()
            } catch (e: Exception) {
                e.printStackTrace()
                _suppliers.value = emptyList()
                Toasty.error(context, "Error al cargar proveedores: ${e.message}").show()
            }
        }
    }

    fun loadSupplier(id: Long) {
        viewModelScope.launch {
            try {
                _selectedSupplier.value = supplierRepository.getSupplier(id)
            } catch (e: Exception) {
                e.printStackTrace()
                _selectedSupplier.value = null
                Toasty.error(context, "Error al cargar proveedor: ${e.message}").show()
            }
        }
    }

    fun clearSelectedSupplier() {
        _selectedSupplier.value = null
    }

    fun createSupplier(supplier: Supplier) {
        viewModelScope.launch {
            try {
                supplierRepository.createSupplier(supplier)
                loadSuppliers()
                Toasty.success(context, "Proveedor creado con éxito").show()
            } catch (e: Exception) {
                e.printStackTrace()
                Toasty.error(context, "Error al crear proveedor: ${e.message}").show()
            }
        }
    }

    fun updateSupplier(id: Long, supplier: Supplier) {
        viewModelScope.launch {
            try {
                supplierRepository.updateSupplier(id, supplier)
                loadSuppliers()
                _selectedSupplier.value = supplier.copy(id = id.toInt()) // Update selected supplier in ViewModel
                Toasty.success(context, "Proveedor actualizado con éxito").show()
            } catch (e: Exception) {
                e.printStackTrace()
                Toasty.error(context, "Error al actualizar proveedor: ${e.message}").show()
            }
        }
    }

    fun deleteSupplier(id: Long) {
        viewModelScope.launch {
            try {
                supplierRepository.deleteSupplier(id)
                loadSuppliers()
                Toasty.success(context, "Proveedor eliminado con éxito").show()
            } catch (e: Exception) {
                e.printStackTrace()
                Toasty.error(context, "Error al eliminar proveedor: ${e.message}").show()
            }
        }
    }

    // This function can't be implemented this way anymore, as it's not how the other viewmodels work.
    // I will comment it out for now.
    // fun getProductsForSupplier(supplierId: Int): StateFlow<List<Product>> {
    //     val _productsForSupplier = MutableStateFlow<List<Product>>(emptyList())
    //     viewModelScope.launch {
    //         try {
    //             val products = productRepository.getProductsBySupplier(it, supplierId)
    //             _productsForSupplier.value = products
    //         } catch (e: Exception) {
    //             e.printStackTrace()
    //             _productsForSupplier.value = emptyList()
    //         }
    //     }
    //     return _productsForSupplier.asStateFlow()
    // }
}