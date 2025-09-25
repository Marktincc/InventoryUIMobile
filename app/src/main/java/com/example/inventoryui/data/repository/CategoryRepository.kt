package com.example.inventoryui.data.repository

import com.example.inventoryui.model.Category
import com.example.inventoryui.network.ApiClient
import io.ktor.client.call.body
import io.ktor.client.request.*
import io.ktor.http.*

object CategoryRepository {
    private const val BASE_URL = "http://192.168.1.11:8080/categorias"

    suspend fun getAllCategories(token: String): List<Category> {
        return ApiClient.client.get("$BASE_URL/getAll") {
            headers {
                append(HttpHeaders.Authorization, "Bearer $token")
            }
        }.body()
    }

    suspend fun getCategoryById(token: String, id: Int): Category {
        return ApiClient.client.get("$BASE_URL/getById/$id") {
            headers {
                append(HttpHeaders.Authorization, "Bearer $token")
            }
        }.body()
    }

    suspend fun createCategory(token: String, category: Category): Category {
        return ApiClient.client.post("$BASE_URL/create") {
            contentType(ContentType.Application.Json)
            setBody(category)
            headers {
                append(HttpHeaders.Authorization, "Bearer $token")
            }
        }.body()
    }

    suspend fun deleteCategory(token: String, id: Int) {
        ApiClient.client.delete("$BASE_URL/delete/$id") {
            headers {
                append(HttpHeaders.Authorization, "Bearer $token")
            }
        }
    }
}