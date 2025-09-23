package com.example.inventoryui.ui.inventory

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Inventory2
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.inventoryui.model.Product
import com.example.inventoryui.ui.products.ProductsScreen
import com.example.inventoryui.ui.products.ProductDetailScreen
import com.example.inventoryui.ui.products.EditProductScreen
import com.example.inventoryui.ui.suppliers.SuppliersScreen
import com.example.inventoryui.ui.categories.CategoriesScreen
import com.example.inventoryui.viewmodel.ProductViewModel
import com.example.inventoryui.viewmodel.ProductViewModelFactory

data class BottomNavItem(
    val label: String,
    val icon: ImageVector
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InventoryApp(onLogout: () -> Unit) {
    var selectedScreen by remember { mutableStateOf("products") }
    var selectedProduct by remember { mutableStateOf<Product?>(null) }
    var editingProduct by remember { mutableStateOf<Product?>(null) }
    val context = LocalContext.current
    val productViewModel: ProductViewModel = viewModel(factory = ProductViewModelFactory(context))

    val items = listOf(
        BottomNavItem("Products", Icons.Default.Inventory2),
        BottomNavItem("Suppliers", Icons.Default.LocalShipping),
        BottomNavItem("Categories", Icons.Default.Category),
        BottomNavItem("Users", Icons.Default.People)
    )

    Scaffold(
        bottomBar = {
            NavigationBar {
                items.forEachIndexed { index, item ->
                    val selected = when (index) {
                        0 -> selectedScreen == "products"
                        1 -> selectedScreen == "suppliers"
                        2 -> selectedScreen == "categories"
                        3 -> selectedScreen == "users"
                        else -> false
                    }
                    NavigationBarItem(
                        icon = { Icon(item.icon, contentDescription = item.label) },
                        label = { Text(item.label) },
                        selected = selected,
                        onClick = {
                            selectedScreen = when (index) {
                                0 -> "products"
                                1 -> "suppliers"
                                2 -> "categories"
                                3 -> "users"
                                else -> "products"
                            }
                            selectedProduct = null
                            editingProduct = null
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            when (selectedScreen) {
                "products" -> {
                    if (editingProduct != null) {
                        EditProductScreen(
                            product = editingProduct!!,
                            onBack = { editingProduct = null },
                            onSave = { product ->
                                if (editingProduct?.id == null) {
                                    productViewModel.createProduct(product)
                                } else {
                                    editingProduct?.id?.let { id ->
                                        productViewModel.updateProduct(id, product)
                                    }
                                }
                                editingProduct = null
                            }
                        )
                    } else if (selectedProduct != null) {
                        ProductDetailScreen(
                            product = selectedProduct!!,
                            onBack = { selectedProduct = null },
                            onEdit = { editingProduct = selectedProduct },
                            onDelete = {
                                selectedProduct?.id?.let { id ->
                                    productViewModel.deleteProduct(id)
                                }
                                selectedProduct = null
                            }
                        )
                    } else {
                        ProductsScreen(
                            onProductClick = { product ->
                                editingProduct = product
                            },
                            onAddProduct = {
                                editingProduct = Product(
                                    id = null,
                                    nombreProducto = "",
                                    cantidad = 0,
                                    valor = 0,
                                    providerId = null,
                                    categoriaId = null,
                                    proveedorNombre = null,
                                    categoriaNombre = null
                                )
                            },
                            onBack = { selectedScreen = "products" }
                        )
                    }
                }


                "suppliers" -> SuppliersScreen(
                    onSupplierClick = {},
                    onAddSupplier = {},
                    onBack = {}
                )
                "categories" -> CategoriesScreen(
                    onCategoryClick = {},
                    onAddCategory = {}
                )
                "users" -> UsersScreen()

            }
        }
    }
}

@Composable
fun UsersScreen(modifier: Modifier = Modifier) {
    Text("Pantalla de usuarios", modifier = modifier)
}
