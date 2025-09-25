package com.example.inventoryui.network

import android.util.Log
import com.example.inventoryui.model.LoginRequest
import com.example.inventoryui.model.LoginResponse
import io.ktor.client.call.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.http.*

object UserRepository {
    private const val TAG = "UserRepository"
    private const val BASE_URL = "http://192.168.1.11:8080"

    suspend fun login(correo: String, password: String): Result<LoginResponse> {
        return try {
            val response: HttpResponse = ApiClient.client.post("$BASE_URL/usuarios/login") {
                contentType(ContentType.Application.Json)
                setBody(LoginRequest(correo, password))
            }

            Log.d(TAG, "HTTP Status -> ${response.status}")

            val body: LoginResponse = response.body<LoginResponse>()

            if (response.status.value in 200..299) {
                Result.success(body)
            } else {
                Result.failure(Exception(body.message ?: "Error HTTP ${response.status}"))
            }

        } catch (e: Exception) {
            Log.e(TAG, "Error login: ${e.localizedMessage}", e)
            Result.failure(e)
        }
    }
}
