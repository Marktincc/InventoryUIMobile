package com.example.inventoryui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.core.view.WindowCompat
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.lifecycleScope
import com.example.inventoryui.ui.inventory.InventoryApp
import com.example.inventoryui.ui.login.LoginScreen
import com.example.inventoryui.ui.theme.InventoryUITheme
import com.example.inventoryui.data.SessionManager
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Forzar colores de barra de estado y navegación
        window.statusBarColor = android.graphics.Color.TRANSPARENT
        window.navigationBarColor = android.graphics.Color.TRANSPARENT

        setContent {
            val context = LocalContext.current
            InventoryUITheme {
                // Surface que toma el color de background del tema
                Surface(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(MaterialTheme.colorScheme.background),
                    color = MaterialTheme.colorScheme.background
                ) {
                    var loggedIn by remember { mutableStateOf(false) }

                    // Observa token de sesión
                    LaunchedEffect(Unit) {
                        try {
                            SessionManager.getToken(context).collectLatest { token ->
                                loggedIn = !token.isNullOrEmpty()
                            }
                        } catch (e: Exception) {
                            loggedIn = false
                        }
                    }

                    if (loggedIn) {
                        InventoryApp(
                            onLogout = {
                                lifecycleScope.launch {
                                    SessionManager.clearToken(context)
                                    loggedIn = false
                                }
                            }
                        )
                    } else {
                        LoginScreen(
                            onLoginSuccess = { loggedIn = true }
                        )
                    }
                }
            }
        }
    }
}