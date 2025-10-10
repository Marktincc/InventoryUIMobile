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
import androidx.compose.ui.graphics.Color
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

    LaunchedEffect(categories, suppliers) {
        if (selectedCategoryId == null && product.categoriaId != null && categories.isNotEmpty()) {
            selectedCategoryId = product.categoriaId
        }
        if (selectedSupplierId == null && product.providerId != null && suppliers.isNotEmpty()) {
            selectedSupplierId = product.providerId
        }
    }

    val textFieldColors = TextFieldDefaults.colors(
        focusedContainerColor = Color(0xFF363636),
        unfocusedContainerColor = Color(0xFF363636),
        disabledContainerColor = Color(0xFF363636),
        focusedTextColor = Color.White,
        unfocusedTextColor = Color.White,
        disabledTextColor = Color.LightGray,
        cursorColor = Color.White,
        focusedIndicatorColor = Color.Transparent,
        unfocusedIndicatorColor = Color.Transparent,
        disabledIndicatorColor = Color.Transparent,
        focusedLabelColor = Color.White,
        unfocusedLabelColor = Color(0xFFADADAD),
        disabledLabelColor = Color(0xFFADADAD),
        focusedPlaceholderColor = Color(0xFFADADAD),
        unfocusedPlaceholderColor = Color(0xFFADADAD)
    )

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Edit Product", color = Color.White) },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                }
            )
        },
        containerColor = Color(0xFF1A1A1A)
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Nombre
            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Nombre del producto") },
                modifier = Modifier.fillMaxWidth(),
                colors = textFieldColors,
                shape = MaterialTheme.shapes.medium
            )

            // Categoría
            ExposedDropdownMenuBox(
                expanded = expandedCategory,
                onExpandedChange = { expandedCategory = it }
            ) {
                OutlinedTextField(
                    value = categories.find { it.id == selectedCategoryId }?.name ?: "",
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Categoría") },
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedCategory)
                    },
                    modifier = Modifier
                        .menuAnchor()
                        .fillMaxWidth(),
                    colors = textFieldColors,
                    shape = MaterialTheme.shapes.medium
                )
                ExposedDropdownMenu(
                    expanded = expandedCategory,
                    onDismissRequest = { expandedCategory = false }
                ) {
                    categories.forEach { category ->
                        DropdownMenuItem(
                            text = { Text(category.name, color = Color.White) },
                            onClick = {
                                selectedCategoryId = category.id
                                expandedCategory = false
                            }
                        )
                    }
                }
            }

            // Proveedor
            ExposedDropdownMenuBox(
                expanded = expandedSupplier,
                onExpandedChange = { expandedSupplier = it }
            ) {
                OutlinedTextField(
                    value = suppliers.find { it.id == selectedSupplierId }?.nombre ?: "",
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Proveedor") },
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedSupplier)
                    },
                    modifier = Modifier
                        .menuAnchor()
                        .fillMaxWidth(),
                    colors = textFieldColors,
                    shape = MaterialTheme.shapes.medium
                )
                ExposedDropdownMenu(
                    expanded = expandedSupplier,
                    onDismissRequest = { expandedSupplier = false }
                ) {
                    suppliers.forEach { supplier ->
                        DropdownMenuItem(
                            text = { Text(supplier.nombre, color = Color.White) },
                            onClick = {
                                selectedSupplierId = supplier.id
                                expandedSupplier = false
                            }
                        )
                    }
                }
            }

            // Cantidad
            OutlinedTextField(
                value = cantidad,
                onValueChange = { cantidad = it },
                label = { Text("Cantidad") },
                modifier = Modifier.fillMaxWidth(),
                colors = textFieldColors,
                shape = MaterialTheme.shapes.medium
            )

            // Valor
            OutlinedTextField(
                value = valor,
                onValueChange = { valor = it },
                label = { Text("Valor") },
                modifier = Modifier.fillMaxWidth(),
                colors = textFieldColors,
                shape = MaterialTheme.shapes.medium
            )

            Button(
                onClick = {
                    try {
                        val productData = Product(
                            id = product.id,
                            nombreProducto = nombre,
                            cantidad = cantidad.toIntOrNull() ?: 0,
                            valor = valor.toIntOrNull() ?: 0,
                            providerId = selectedSupplierId,
                            categoriaId = selectedCategoryId
                        )

                        if (product.id == null) {
                            productViewModel.createProduct(productData)
                        } else {
                            productViewModel.updateProduct(product.id, productData)
                        }
                        onBack()
                    } catch (e: Exception) {
                        // manejar error
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Black,
                    contentColor = Color.White
                ),
                shape = MaterialTheme.shapes.medium
            ) {
                Text(if (product.id == null) "Crear Producto" else "Guardar Cambios")
            }
        }
    }
}
