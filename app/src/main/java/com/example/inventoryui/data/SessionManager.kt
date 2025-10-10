package com.example.inventoryui.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

// DataStore
private val Context.dataStore by preferencesDataStore("user_prefs")

object SessionManager {
    private val TOKEN_KEY = stringPreferencesKey("token")
    private val LOGIN_DATE_KEY = longPreferencesKey("login_date")

    // Guardar token
    suspend fun saveToken(context: Context, token: String) {
        context.dataStore.edit { prefs ->
            prefs[TOKEN_KEY] = token
        }
    }

    // Obtener token
    fun getToken(context: Context): Flow<String?> {
        return context.dataStore.data.map { prefs ->
            prefs[TOKEN_KEY]
        }
    }

    // Guardar fecha de login
    suspend fun saveLoginDate(context: Context, timestamp: Long) {
        context.dataStore.edit { prefs ->
            prefs[LOGIN_DATE_KEY] = timestamp
        }
    }

    // Obtener fecha de login
    fun getLoginDate(context: Context): Flow<Long?> {
        return context.dataStore.data.map { prefs ->
            prefs[LOGIN_DATE_KEY]
        }
    }

    // Borrar token y fecha (logout)
    suspend fun clearSession(context: Context) {
        context.dataStore.edit { prefs ->
            prefs.remove(TOKEN_KEY)
            prefs.remove(LOGIN_DATE_KEY)
        }
    }
}
