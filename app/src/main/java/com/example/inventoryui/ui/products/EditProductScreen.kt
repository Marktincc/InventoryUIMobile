package com.example.inventoryui.ui.products

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.inventoryui.model.Product
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.inventoryui.viewmodel.CategoryViewModel
import com.example.inventoryui.viewmodel.CategoryViewModelFactory
import com.example.inventoryui.viewmodel.SupplierViewModel
import com.example.inventoryui.viewmodel.SupplierViewModelFactory
import com.example.inventoryui.viewmodel.ProductViewModel
import com.example.inventoryui.viewmodel.ProductViewModelFactory



@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditProductScreen(
    product: Product,
    onBack: () -> Unit,
    onSave: (Product) -> Unit
) {
    val context = LocalContext.current
    val productViewModel: ProductViewModel = viewModel(
        factory = ProductViewModelFactory(context)
    )
    val categoryViewModel: CategoryViewModel = viewModel(factory = CategoryViewModelFactory(context))
    val supplierViewModel: SupplierViewModel = viewModel(factory = SupplierViewModelFactory(context))
    
    val categories by categoryViewModel.categories.collectAsState(initial = emptyList())
    val suppliers by supplierViewModel.suppliers.collectAsState(initial = emptyList())
    
    var nombre by remember { mutableStateOf(product.nombreProducto) }
    var cantidad by remember { mutableStateOf(product.cantidad.toString()) }
    var valor by remember { mutableStateOf(product.valor.toString()) }
    var selectedSupplierId by remember { mutableStateOf(product.providerId) }
    var selectedCategoryId by remember { mutableStateOf(product.categoriaId) }
    
    var expandedSupplier by remember { mutableStateOf(false) }
    var expandedCategory by remember { mutableStateOf(false) }

    LaunchedEffect(Unit) {
        categoryViewModel.loadCategories()
        supplierViewModel.loadSuppliers()
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Edit Product") },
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
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Nombre del producto") },
                modifier = Modifier.fillMaxWidth()
            )

            // Selector de Categoría
            ExposedDropdownMenuBox(
                expanded = expandedCategory,
                onExpandedChange = { expandedCategory = it }
            ) {
                OutlinedTextField(
                    value = categories.find { it.id == selectedCategoryId }?.name ?: "",
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Categoría") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedCategory) },
                    modifier = Modifier.menuAnchor().fillMaxWidth()
                )
                ExposedDropdownMenu(
                    expanded = expandedCategory,
                    onDismissRequest = { expandedCategory = false }
                ) {
                    categories.forEach { category ->
                        DropdownMenuItem(
                            text = { Text(category.name) },
                            onClick = {
                                selectedCategoryId = category.id
                                expandedCategory = false
                            }
                        )
                    }
                }
            }

            // Selector de Proveedor
            ExposedDropdownMenuBox(
                expanded = expandedSupplier,
                onExpandedChange = { expandedSupplier = it }
            ) {
                OutlinedTextField(
                    value = suppliers.find { it.id == selectedSupplierId }?.nombre ?: "",
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Proveedor") },
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedSupplier) },
                    modifier = Modifier.menuAnchor().fillMaxWidth()
                )
                ExposedDropdownMenu(
                    expanded = expandedSupplier,
                    onDismissRequest = { expandedSupplier = false }
                ) {
                    suppliers.forEach { supplier ->
                        DropdownMenuItem(
                            text = { Text(supplier.nombre) },
                            onClick = {
                                selectedSupplierId = supplier.id
                                expandedSupplier = false
                            }
                        )
                    }
                }
            }

            OutlinedTextField(
                value = cantidad,
                onValueChange = { cantidad = it },
                label = { Text("Cantidad") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = valor,
                onValueChange = { valor = it },
                label = { Text("Valor") },
                modifier = Modifier.fillMaxWidth()
            )

            val errorState by productViewModel.error.collectAsState(initial = null)
            var showErrorDialog by remember { mutableStateOf(false) }
        
            // Mostrar diálogo de error si existe
            if (showErrorDialog && errorState != null) {
                AlertDialog(
                    onDismissRequest = { 
                        showErrorDialog = false
                        productViewModel.clearError()
                    },
                    title = { Text("Error") },
                    text = { Text(errorState ?: "") },
                    confirmButton = {
                        TextButton(onClick = {
                            showErrorDialog = false
                            productViewModel.clearError()
                        }) {
                            Text("OK")
                        }
                    }
                )
            }

            Button(
                onClick = {
                    try {
                        val productData = Product(
                            id = product.id, // 👈 IMPORTANTE
                            nombreProducto = nombre,
                            cantidad = cantidad.toIntOrNull() ?: 0,
                            valor = valor.toIntOrNull() ?: 0,
                            providerId = selectedSupplierId,
                            categoriaId = selectedCategoryId
                        )

                        if (product.id == null) {
                            productViewModel.createProduct(productData)
                        } else {
                            productViewModel.updateProduct(product.id, productData) // 👈 aquí también va el id
                        }
                        onBack()
                    } catch (e: Exception) {
                        showErrorDialog = true
                    }
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (product.id == null) "Crear Producto" else "Guardar Cambios")
            }
        }
    }
}
