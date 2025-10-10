package com.example.inventoryui.network

import android.content.Context
import android.util.Log
import com.example.inventoryui.data.SessionManager
import com.example.inventoryui.model.LoginRequest
import com.example.inventoryui.model.LoginResponse
import io.ktor.client.call.*
import io.ktor.client.request.*
import io.ktor.client.statement.*
import io.ktor.http.*

object UserRepository {
    private const val TAG = "UserRepository"

    suspend fun login(context: Context, correo: String, password: String): Result<LoginResponse> {
        return try {
            val response: HttpResponse = ApiClient.client.post("${ApiClient.BASE_URL}/usuarios/login") {
                contentType(ContentType.Application.Json)
                setBody(LoginRequest(correo, password))
            }

            Log.d(TAG, "HTTP Status -> ${response.status}")

            val body: LoginResponse = response.body<LoginResponse>()

            if (response.status.value in 200..299 && body.token != null) {
                SessionManager.saveToken(context, body.token)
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
