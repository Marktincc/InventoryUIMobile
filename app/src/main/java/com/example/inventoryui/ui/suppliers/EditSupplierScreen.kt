package com.example.inventoryui.ui.suppliers

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.inventoryui.model.Supplier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.inventoryui.viewmodel.SupplierViewModel
import com.example.inventoryui.viewmodel.SupplierViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditSupplierScreen(
    supplier: Supplier,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val viewModel: SupplierViewModel = viewModel(factory = SupplierViewModelFactory(context))

    var nombre by remember { mutableStateOf(supplier.nombre) }
    var nit by remember { mutableStateOf(supplier.nit) }
    var direccion by remember { mutableStateOf(supplier.direccion) }
    var telefono by remember { mutableStateOf(supplier.telefono) }
    var correo by remember { mutableStateOf(supplier.correo) }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(if (supplier.id == 0) "Crear Proveedor" else "Editar Proveedor") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
        ) {
            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Nombre") },
                modifier = Modifier.fillMaxWidth()
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            OutlinedTextField(
                value = nit,
                onValueChange = { nit = it },
                label = { Text("NIT") },
                modifier = Modifier.fillMaxWidth()
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            OutlinedTextField(
                value = direccion,
                onValueChange = { direccion = it },
                label = { Text("Dirección") },
                modifier = Modifier.fillMaxWidth()
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            OutlinedTextField(
                value = telefono,
                onValueChange = { telefono = it },
                label = { Text("Teléfono") },
                modifier = Modifier.fillMaxWidth()
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            OutlinedTextField(
                value = correo,
                onValueChange = { correo = it },
                label = { Text("Correo") },
                modifier = Modifier.fillMaxWidth()
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Button(
                onClick = {
                    val updatedSupplier = supplier.copy(
                        nombre = nombre,
                        nit = nit,
                        direccion = direccion,
                        telefono = telefono,
                        correo = correo
                    )
                    if (supplier.id == 0) {
                        viewModel.createSupplier(updatedSupplier)
                    } else {
                        viewModel.updateSupplier(supplier.id.toLong(), updatedSupplier)
                    }
                    onBack()
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (supplier.id == 0) "Crear Proveedor" else "Guardar Cambios")
            }
        }
    }
}