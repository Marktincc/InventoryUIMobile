package com.example.inventoryui.network

import android.content.Context
import com.example.inventoryui.data.SessionManager
import com.example.inventoryui.model.*
import io.ktor.client.*
import io.ktor.client.call.*
import io.ktor.client.engine.android.*
import io.ktor.client.plugins.contentnegotiation.*
import io.ktor.client.request.*
import io.ktor.http.*
import io.ktor.serialization.kotlinx.json.*
import kotlinx.serialization.json.Json
import io.ktor.client.plugins.auth.Auth
import io.ktor.client.plugins.auth.providers.BearerTokens
import io.ktor.client.plugins.auth.providers.bearer
import kotlinx.coroutines.flow.first

object ApiClient {
    internal const val BASE_URL = "http://192.168.1.12:8080"

    internal val client = HttpClient(Android) {
        install(ContentNegotiation) {
            json(Json {
                ignoreUnknownKeys = true
                prettyPrint = true
                isLenient = true
            })
        }
    }

    private fun getAuthClient(context: Context): HttpClient {
        return HttpClient(Android) {
            install(ContentNegotiation) {
                json(Json {
                    ignoreUnknownKeys = true
                    prettyPrint = true
                    isLenient = true
                })
            }
            install(Auth) {
                bearer {
                    loadTokens {
                        val token = SessionManager.getToken(context).first()
                        if (token != null) {
                            BearerTokens(token, "")
                        } else {
                            null
                        }
                    }
                }
            }
        }
    }

    fun getApiService(context: Context): ApiService {
        return ApiServiceImpl(getAuthClient(context))
    }

    private class ApiServiceImpl(private val client: HttpClient) : ApiService {

        // Customers
        override suspend fun getCustomers(): List<Customer> {
            return client.get("$BASE_URL/usuarios/getAll").body()
        }

        override suspend fun getCustomer(id: Long): Customer {
            return client.get("$BASE_URL/usuarios/getById/$id").body()
        }

        override suspend fun createCustomer(customer: Customer): Unit {
            val response = client.post("$BASE_URL/usuarios/create") {
                contentType(ContentType.Application.Json)
                setBody(customer)
            }
            if (!response.status.isSuccess()) {
                throw Exception("Error creating customer: ${response.status.value}")
            }
        }

        override suspend fun updateCustomer(id: Long, customer: Customer): Unit {
            val response = client.patch("$BASE_URL/usuarios/update/$id") {
                contentType(ContentType.Application.Json)
                setBody(CustomerUpdateDto(
                    nombre = customer.nombre,
                    apellidos = customer.apellidos,
                    direccion = customer.direccion,
                    correo = customer.correo,
                    telefono = customer.telefono,
                    rol = customer.rol,
                    estado = customer.estado,
                    password = customer.password
                ))
            }
            if (!response.status.isSuccess()) {
                throw Exception("Error updating customer: ${response.status.value}")
            }
        }

        override suspend fun deleteCustomer(id: Long) {
            client.delete("$BASE_URL/usuarios/delete/$id")
        }

        // Products
        override suspend fun getProducts(): List<Product> {
            return client.get("$BASE_URL/productos/getAllPrueba").body()
        }

        override suspend fun getProduct(id: Long): Product {
            val products = client.get("$BASE_URL/productos/getAllPrueba").body<List<Product>>()
            return products.first { it.id == id }
        }

        override suspend fun createProduct(product: Product): Unit {
            val response = client.post("$BASE_URL/productos/create") {
                contentType(ContentType.Application.Json)
                setBody(product)
            }
            if (!response.status.isSuccess()) {
                throw Exception("Error creating product: ${response.status.value}")
            }
        }

        override suspend fun updateProduct(id: Long, product: Product): Unit {
            val response = client.patch("$BASE_URL/productos/update/$id") {
                contentType(ContentType.Application.Json)
                setBody(ProductUpdateDto(
                    nombreProducto = product.nombreProducto,
                    cantidad = product.cantidad,
                    valor = product.valor,
                    providerId = product.providerId,
                    categoriaId = product.categoriaId,

                ))
            }
            if (!response.status.isSuccess()) {
                throw Exception("Error updating product: ${response.status.value}")
            }
        }

        override suspend fun deleteProduct(id: Long) {
            client.delete("$BASE_URL/productos/delete/$id")
        }

        // Suppliers
        override suspend fun getSuppliers(): List<Supplier> {
            return client.get("$BASE_URL/proveedores/getAll").body()
        }

        override suspend fun getSupplier(id: Long): Supplier {
            return client.get("$BASE_URL/proveedores/getById/$id").body()
        }

        override suspend fun createSupplier(supplier: Supplier): Unit {
            val response = client.post("$BASE_URL/proveedores/create") {
                contentType(ContentType.Application.Json)
                setBody(supplier)
            }
            if (!response.status.isSuccess()) {
                throw Exception("Error creating supplier: ${response.status.value}")
            }
        }

        override suspend fun updateSupplier(id: Long, supplier: Supplier): Unit {
            val response = client.patch("$BASE_URL/proveedores/update/$id") {
                contentType(ContentType.Application.Json)
                setBody(SupplierUpdateDto(
                    nombre = supplier.nombre,
                    nit = supplier.nit,
                    telefono = supplier.telefono,
                    direccion = supplier.direccion,
                    correo = supplier.correo
                ))
            }
            if (!response.status.isSuccess()) {
                throw Exception("Error updating supplier: ${response.status.value}")
            }
        }

        override suspend fun deleteSupplier(id: Long) {
            client.delete("$BASE_URL/proveedores/delete/$id")
        }

        // Categories
        override suspend fun getCategories(): List<Category> {
            return client.get("$BASE_URL/categorias/getAll").body()
        }

        override suspend fun getCategory(id: Long): Category {
            return client.get("$BASE_URL/categorias/getById/$id").body()
        }

        override suspend fun createCategory(category: Category): Unit {
            val response = client.post("$BASE_URL/categorias/create") {
                contentType(ContentType.Application.Json)
                setBody(category)
            }
            if (!response.status.isSuccess()) {
                throw Exception("Error creating category: ${response.status.value}")
            }
        }

        override suspend fun updateCategory(id: Long, category: Category): Unit {
            val response = client.patch("$BASE_URL/categorias/update/$id") {
                contentType(ContentType.Application.Json)
                setBody(CategoryUpdateDto(
                    name = category.name
                ))
            }
            if (!response.status.isSuccess()) {
                throw Exception("Error updating category: ${response.status.value}")
            }
        }

        override suspend fun deleteCategory(id: Long) {
            client.delete("$BASE_URL/categorias/delete/$id")
        }
    }
}
