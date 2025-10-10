package com.example.inventoryui.network

import com.example.inventoryui.model.*

interface ApiService {

    // Customers
    suspend fun getCustomers(): List<Customer>
    suspend fun getCustomer(id: Long): Customer
    suspend fun createCustomer(customer: Customer): Unit
    suspend fun updateCustomer(id: Long, customer: Customer): Unit
    suspend fun deleteCustomer(id: Long)

    // Products
    suspend fun getProducts(): List<Product>
    suspend fun getProduct(id: Long): Product
    suspend fun createProduct(product: Product): Unit
    suspend fun updateProduct(id: Long, product: Product): Unit
    suspend fun deleteProduct(id: Long)

    // Suppliers
    suspend fun getSuppliers(): List<Supplier>
    suspend fun getSupplier(id: Long): Supplier
    suspend fun createSupplier(supplier: Supplier): Unit
    suspend fun updateSupplier(id: Long, supplier: Supplier): Unit
    suspend fun deleteSupplier(id: Long)

    // Categories
    suspend fun getCategories(): List<Category>
    suspend fun getCategory(id: Long): Category
    suspend fun createCategory(category: Category): Unit
    suspend fun updateCategory(id: Long, category: Category): Unit
    suspend fun deleteCategory(id: Long)
}
