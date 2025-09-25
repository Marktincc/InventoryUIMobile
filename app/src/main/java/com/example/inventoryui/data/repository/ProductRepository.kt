package com.example.inventoryui.data.repository

import android.util.Log
import com.example.inventoryui.model.Product
import com.example.inventoryui.network.ApiClient
import io.ktor.client.call.body
import io.ktor.client.request.*
import io.ktor.http.*

object ProductRepository {

    private const val BASE_URL = "http://192.168.1.11:8080/productos"

    suspend fun getAllProducts(token: String): List<Product> {
        return ApiClient.client.get("$BASE_URL/getAllPrueba") {
            headers {
                append(HttpHeaders.Authorization, "Bearer $token")
            }
        }.body()
    }

    suspend fun createProduct(token: String, product: Product): Product {
        return ApiClient.client.post("$BASE_URL/create") {
            contentType(ContentType.Application.Json)
            // 👇 mandamos el objeto directamente (sin id)
            setBody(product.copy(id = null))
            headers {
                append(HttpHeaders.Authorization, "Bearer $token")
            }
        }.body()
    }


    suspend fun updateProduct(token: String, id: Long, product: Product): Product {
        Log.d("ProductRepository", "Actualizando producto con id: $id")

        return ApiClient.client.patch("$BASE_URL/update/$id") {
            contentType(io.ktor.http.ContentType.Application.Json)
            // 👇 Forzamos a que el body no incluya el id
            setBody(product.copy(id = null))
            headers {
                append(io.ktor.http.HttpHeaders.Authorization, "Bearer $token")
            }
        }.body()
    }




    suspend fun deleteProduct(token: String, id: Long) {
        ApiClient.client.delete("$BASE_URL/delete/$id") {
            headers {
                append(HttpHeaders.Authorization, "Bearer $token")
            }
        }.also { response ->
            if (!response.status.isSuccess()) {
                throw Exception("Error al eliminar: ${response.status}")
            }
        }
    }

    suspend fun getProductsBySupplier(token: String, supplierId: Int): List<Product> {
        return ApiClient.client.get("$BASE_URL/getByProveedor/$supplierId") {
            headers {
                append(HttpHeaders.Authorization, "Bearer $token")
            }
        }.body()
    }
}
