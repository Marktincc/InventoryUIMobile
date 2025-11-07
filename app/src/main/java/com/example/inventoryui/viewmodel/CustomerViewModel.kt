package com.example.inventoryui.viewmodel

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.inventoryui.data.repository.CustomerRepository
import com.example.inventoryui.model.Customer
import es.dmoral.toasty.Toasty
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import android.util.Log

class CustomerViewModel(private val repository: CustomerRepository, private val context: Context) : ViewModel() {

    private val _customers = MutableStateFlow<List<Customer>>(emptyList())
    val customers: StateFlow<List<Customer>> = _customers

    private val _selectedCustomer = MutableStateFlow<Customer?>(null)
    val selectedCustomer: StateFlow<Customer?> = _selectedCustomer

    init {
        getCustomers()
    }

    fun getCustomers() {
        viewModelScope.launch {
            try {
                val customerList = repository.getCustomers()
                _customers.value = customerList
                // Log the number of customers received
                Log.d("CustomerViewModel", "Fetched ${customerList.size} customers")
            } catch (e: Exception) {
                // Handle error
                Log.e("CustomerViewModel", "Error fetching customers", e)
                Toasty.error(context, "Error al cargar clientes: ${e.message}").show()
            }
        }
    }

    fun loadCustomer(id: Long) {
        viewModelScope.launch {
            try {
                _selectedCustomer.value = repository.getCustomer(id)
            } catch (e: Exception) {
                Log.e("CustomerViewModel", "Error loading customer with id $id", e)
                _selectedCustomer.value = null
                Toasty.error(context, "Error al cargar cliente: ${e.message}").show()
            }
        }
    }

    fun clearSelectedCustomer() {
        _selectedCustomer.value = null
    }

    fun createCustomer(customer: Customer) {
        viewModelScope.launch {
            try {
                repository.createCustomer(customer)
                getCustomers()
                Toasty.success(context, "Cliente creado con éxito").show()
            } catch (e: Exception) {
                Log.e("CustomerViewModel", "Error creating customer", e)
                Toasty.error(context, "Error al crear cliente: ${e.message}").show()
            }
        }
    }

    fun updateCustomer(id: Long, customer: Customer) {
        viewModelScope.launch {
            try {
                repository.updateCustomer(id, customer)
                getCustomers()
                _selectedCustomer.value = customer.copy(id = id) // Update selected customer in ViewModel
                Toasty.success(context, "Cliente actualizado con éxito").show()
            } catch (e: Exception) {
                Log.e("CustomerViewModel", "Error updating customer", e)
                Toasty.error(context, "Error al actualizar cliente: ${e.message}").show()
            }
        }
    }

    fun deleteCustomer(id: Long) {
        viewModelScope.launch {
            try {
                repository.deleteCustomer(id)
                getCustomers()
                Toasty.success(context, "Cliente eliminado con éxito").show()
            } catch (e: Exception) {
                Log.e("CustomerViewModel", "Error deleting customer", e)
                Toasty.error(context, "Error al eliminar cliente: ${e.message}").show()
            }
        }
    }
}