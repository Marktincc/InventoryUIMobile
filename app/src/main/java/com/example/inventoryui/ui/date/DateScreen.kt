package com.example.inventoryui.ui.date

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.inventoryui.data.SessionManager
import kotlinx.coroutines.flow.first
import java.text.SimpleDateFormat
import java.util.*

@Composable
fun DateScreen() {
    val context = LocalContext.current
    var loginDate by remember { mutableStateOf<Long?>(null) }
    val dateFormat = SimpleDateFormat("dd/MM/yyyy HH:mm:ss", Locale("es", "ES"))

    LaunchedEffect(Unit) {
        loginDate = SessionManager.getLoginDate(context).first()
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        contentAlignment = Alignment.Center
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp),
            shape = MaterialTheme.shapes.large,
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
        ) {
            Column(
                modifier = Modifier
                    .padding(24.dp)
                    .fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Fecha de Inicio de Sesión",
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.primary
                )

                Spacer(modifier = Modifier.height(24.dp))

                if (loginDate != null) {
                    Text(
                        text = dateFormat.format(Date(loginDate!!)),
                        style = MaterialTheme.typography.bodyLarge
                    )
                } else {
                    Text(
                        text = "No hay fecha registrada",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
    }
}