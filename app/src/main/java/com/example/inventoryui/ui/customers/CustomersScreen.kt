package com.example.inventoryui.ui.customers

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.inventoryui.model.Customer
import com.example.inventoryui.viewmodel.CustomerViewModel
import com.example.inventoryui.viewmodel.CustomerViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CustomersScreen(
    modifier: Modifier = Modifier,
    onCustomerClick: (Customer) -> Unit,
    onAddCustomer: () -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val customerViewModel: CustomerViewModel = viewModel(factory = CustomerViewModelFactory(context))
    val customers by customerViewModel.customers.collectAsState()
    var searchQuery by remember { mutableStateOf("") }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = onAddCustomer
            ) {
                Icon(Icons.Default.Add, "Agregar Cliente")
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)
        ) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                placeholder = { Text("Buscar clientes...") },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Buscar"
                    )
                },
                singleLine = true
            )

            if (customers.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "No hay clientes disponibles",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(customers.filter { 
                        it.nombre.contains(searchQuery, ignoreCase = true) ||
                        it.apellidos.contains(searchQuery, ignoreCase = true) ||
                        it.correo.contains(searchQuery, ignoreCase = true)
                    }) { customer ->
                        CustomerItem(
                            customer = customer,
                            onClick = { onCustomerClick(customer) }
                        )
                        HorizontalDivider()
                    }
                }
            }
        }
    }
}
