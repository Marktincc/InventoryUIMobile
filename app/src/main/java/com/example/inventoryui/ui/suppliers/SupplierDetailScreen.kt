package com.example.inventoryui.ui.suppliers

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.inventoryui.model.Product
import com.example.inventoryui.model.Supplier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.inventoryui.viewmodel.SupplierViewModel
import com.example.inventoryui.viewmodel.SupplierViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SupplierDetailScreen(
    supplierId: Long,
    onBack: () -> Unit,
    onEdit: (Long) -> Unit,
    onDelete: (Long) -> Unit
) {
    val context = LocalContext.current
    val supplierViewModel: SupplierViewModel = viewModel(factory = SupplierViewModelFactory(context))
    val supplier by supplierViewModel.selectedSupplier.collectAsState(initial = null)

    LaunchedEffect(supplierId) {
        supplierViewModel.loadSupplier(supplierId)
    }

    if (supplier == null) {
        Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
            CircularProgressIndicator()
        }
        return
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Detalles del Proveedor") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Regresar"
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { onEdit(supplierId) }) {
                        Icon(
                            imageVector = Icons.Default.Edit,
                            contentDescription = "Editar Proveedor"
                        )
                    }
                    IconButton(onClick = { onDelete(supplierId) }) {
                        Icon(
                            imageVector = Icons.Default.Delete,
                            contentDescription = "Eliminar Proveedor"
                        )
                    }
                }
            )
        }
        ) { padding ->
            supplier?.let {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
                        .padding(16.dp)
                ) {
                    item {
                        Text(
                            text = it.nombre,
                            style = MaterialTheme.typography.headlineMedium,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(bottom = 16.dp)
                        )
                        DetailItem("NIT", it.nit)
                        DetailItem("Dirección", it.direccion)
                        DetailItem("Teléfono", it.telefono)
                        DetailItem("Correo", it.correo)
                        
                        Spacer(modifier = Modifier.height(24.dp))
                        
                        Text(
                            text = "Productos Asociados",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(vertical = 8.dp)
                        )
                    }
                    
                    // associatedProducts is no longer passed as a parameter
                    // You would need to load them from the ViewModel if needed
                    // if (associatedProducts.isEmpty()) {
                    //     item {
                    //         Text(
                    //             text = "No hay productos asociados a este proveedor",
                    //             style = MaterialTheme.typography.bodyLarge,
                    //             color = MaterialTheme.colorScheme.onSurfaceVariant
                    //         )
                    //     }
                    // } else {
                    //     items(associatedProducts) { product ->
                    //         Card(
                    //             modifier = Modifier
                    //                 .fillMaxWidth()
                    //                 .padding(vertical = 4.dp),
                    //             elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
                    //         ) {
                    //             Column(modifier = Modifier.padding(16.dp)) {
                    //                 Text(
                    //                     text = product.nombreProducto,
                    //                     style = MaterialTheme.typography.titleMedium
                    //                 )
                    //                 Text(
                    //                     text = "Cantidad: ${product.cantidad}",
                    //                     style = MaterialTheme.typography.bodyMedium
                    //                 )
                    //                 Text(
                    //                     text = "Valor: $${product.valor}",
                    //                     style = MaterialTheme.typography.bodyMedium
                    //                 )
                    //             }
                    //         }
                    //     }
                    // }
                }
            }
        }}

@Composable
fun DetailItem(label: String, value: String) {
    Column(modifier = Modifier.padding(vertical = 4.dp)) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface
        )
    }
}