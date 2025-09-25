package com.example.inventoryui.data.repository

import com.example.inventoryui.model.Supplier
import com.example.inventoryui.network.ApiClient
import io.ktor.client.call.body
import io.ktor.client.request.*
import io.ktor.http.*

object SupplierRepository {
    private const val BASE_URL = "http://192.168.1.11:8080/proveedores"

    suspend fun getAllSuppliers(token: String): List<Supplier> {
        return ApiClient.client.get("$BASE_URL/getAll") {
            headers {
                append(HttpHeaders.Authorization, "Bearer $token")
            }
        }.body()
    }

    suspend fun getSupplierById(token: String, id: Int): Supplier {
        return ApiClient.client.get("$BASE_URL/getById/$id") {
            headers {
                append(HttpHeaders.Authorization, "Bearer $token")
            }
        }.body()
    }

    suspend fun createSupplier(token: String, supplier: Supplier): Supplier {
        return ApiClient.client.post("$BASE_URL/create") {
            contentType(ContentType.Application.Json)
            setBody(supplier)
            headers {
                append(HttpHeaders.Authorization, "Bearer $token")
            }
        }.body()
    }

    suspend fun updateSupplier(token: String, id: Int, supplier: Supplier): Supplier {
        return ApiClient.client.patch("$BASE_URL/update/$id") {
            contentType(ContentType.Application.Json)
            setBody(supplier)
            headers {
                append(HttpHeaders.Authorization, "Bearer $token")
            }
        }.body()
    }

    suspend fun deleteSupplier(token: String, id: Int) {
        ApiClient.client.delete("$BASE_URL/delete/$id") {
            headers {
                append(HttpHeaders.Authorization, "Bearer $token")
            }
        }
    }
}