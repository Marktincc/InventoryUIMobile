package com.example.inventoryui.ui.inventory

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.platform.LocalContext
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.inventoryui.data.SessionManager
import com.example.inventoryui.ui.login.LoginScreen
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.launch

val LocalNavController = compositionLocalOf<NavController> { error("NavController not provided") }

@Composable
fun NavGraph() {
    val navController = rememberNavController()
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    var loggedIn by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        try {
            SessionManager.getToken(context).collectLatest { token ->
                loggedIn = !token.isNullOrEmpty()
                if (loggedIn) {
                    navController.navigate("inventory") {
                        popUpTo("login") { inclusive = true }
                    }
                } else {
                    navController.navigate("login") {
                        popUpTo("inventory") { inclusive = true }
                    }
                }
            }
        } catch (e: Exception) {
            loggedIn = false
        }
    }

    NavHost(navController = navController, startDestination = "login") {
        composable("login") {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate("inventory") {
                        popUpTo("login") { inclusive = true }
                    }
                }
            )
        }
        composable("inventory") {
            CompositionLocalProvider(LocalNavController provides navController) {
                InventoryApp()
            }
        }
    }
}