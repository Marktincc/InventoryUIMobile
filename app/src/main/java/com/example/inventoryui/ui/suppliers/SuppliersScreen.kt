package com.example.inventoryui.ui.suppliers


import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.inventoryui.model.Supplier
import com.example.inventoryui.viewmodel.SupplierViewModel
import com.example.inventoryui.viewmodel.SupplierViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SuppliersScreen(
    modifier: Modifier = Modifier,
    onSupplierClick: (Supplier) -> Unit,
    onAddSupplier: () -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val supplierViewModel: SupplierViewModel = viewModel(factory = SupplierViewModelFactory(context))
    val suppliers by supplierViewModel.suppliers.collectAsState()
    var searchQuery by remember { mutableStateOf("") }

    // Cargar lista al abrir
    LaunchedEffect(Unit) {
        supplierViewModel.loadSuppliers()
    }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = onAddSupplier,
                modifier = Modifier
                    .height(56.dp)
                    .padding(end = 16.dp, bottom = 16.dp),
                shape = RoundedCornerShape(8.dp),
                containerColor = Color.Black,
                contentColor = Color.White
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = "Agregar Proveedor",
                    tint = Color.White
                )
            }
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding( horizontal = 16.dp)
        ) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 16.dp),
                placeholder = { Text("Buscar proveedores...") },
                leadingIcon = {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Buscar",
                        tint = Color.White
                    )
                },
                singleLine = true,
                shape = RoundedCornerShape(8.dp),
                colors = TextFieldDefaults.colors(
                    focusedContainerColor = Color(0xFF363636),
                    unfocusedContainerColor = Color(0xFF363636),
                    focusedIndicatorColor = Color.Transparent,
                    unfocusedIndicatorColor = Color.Transparent,
                    focusedTextColor = Color.White,
                    unfocusedTextColor = Color.White,
                    cursorColor = Color.White,
                    focusedPlaceholderColor = Color(0xFFADADAD),
                    unfocusedPlaceholderColor = Color(0xFFADADAD)
                ),

                textStyle = MaterialTheme.typography.bodyLarge.copy(
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Normal
                )
            )

            if (suppliers.isEmpty()) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = androidx.compose.ui.Alignment.Center
                ) {
                    Text(
                        text = "No hay proveedores disponibles",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(
                        suppliers.filter {
                            it.nombre.contains(searchQuery, ignoreCase = true) ||
                                    it.nit.contains(searchQuery, ignoreCase = true)
                        }
                    ) { supplier ->
                        SupplierItem(
                            supplier = supplier,
                            onClick = { onSupplierClick(supplier) }
                        )
                        HorizontalDivider()
                    }
                }
            }
        }
    }
}
