package com.example.inventoryui.ui.inventory

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.inventoryui.model.Customer
import com.example.inventoryui.model.Product
import com.example.inventoryui.ui.categories.CategoriesScreen
import com.example.inventoryui.ui.customers.CustomerDetailScreen
import com.example.inventoryui.ui.customers.CustomersScreen
import com.example.inventoryui.ui.customers.EditCustomerScreen
import com.example.inventoryui.ui.date.DateScreen
import com.example.inventoryui.ui.products.EditProductScreen
import com.example.inventoryui.ui.products.ProductDetailScreen
import com.example.inventoryui.ui.products.ProductsScreen
import com.example.inventoryui.ui.suppliers.SuppliersScreen
import com.example.inventoryui.viewmodel.CustomerViewModel
import com.example.inventoryui.viewmodel.CustomerViewModelFactory
import com.example.inventoryui.viewmodel.ProductViewModel
import com.example.inventoryui.viewmodel.ProductViewModelFactory
import com.example.inventoryui.ui.inventory.LocalNavController
import kotlinx.coroutines.launch
import androidx.compose.runtime.rememberCoroutineScope
import com.example.inventoryui.data.SessionManager

data class BottomNavItem(
    val label: String,
    val icon: ImageVector
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun InventoryApp() {
    var selectedScreen by remember { mutableStateOf("products") }
    var selectedProduct by remember { mutableStateOf<Product?>(null) }
    var editingProduct by remember { mutableStateOf<Product?>(null) }
    var selectedCustomer by remember { mutableStateOf<Customer?>(null) }
    var editingCustomer by remember { mutableStateOf<Customer?>(null) }
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    val productViewModel: ProductViewModel = viewModel(factory = ProductViewModelFactory(context))
    val customerViewModel: CustomerViewModel = viewModel(factory = CustomerViewModelFactory(context))

    val items = listOf(
        BottomNavItem("Products", Icons.Default.Inventory2),
        BottomNavItem("Suppliers", Icons.Default.LocalShipping),
        BottomNavItem("Categories", Icons.Default.Category),
        BottomNavItem("Customers", Icons.Default.People),
        BottomNavItem("Login Date", Icons.Default.CalendarMonth)
    )

    val navController = LocalNavController.current

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Inventory App", color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF1A1A1A)
                ),
                actions = {
                    IconButton(onClick = {
                        coroutineScope.launch {
                            SessionManager.clearSession(context)
                            navController.navigate("login") {
                                popUpTo("inventory") { inclusive = true }
                            }
                        }
                    }) {
                        Icon(
                            imageVector = Icons.Default.Logout,
                            contentDescription = "Logout",
                            tint = Color.White
                        )
                    }
                }
            )
        },
        bottomBar = {
            NavigationBar(
                containerColor = Color(0xFF262626), // fondo oscuro
                tonalElevation = 0.dp,
                modifier = Modifier
                    .height(93.dp)
                    .border(1.dp, Color(0xFF363636), RectangleShape) // borde superior
            ) {
                items.forEachIndexed { index, item ->
                    val selected = when (index) {
                        0 -> selectedScreen == "products"
                        1 -> selectedScreen == "suppliers"
                        2 -> selectedScreen == "categories"
                        3 -> selectedScreen == "customers"
                        4 -> selectedScreen == "date"
                        else -> false
                    }

                    NavigationBarItem(
                        selected = selected,
                        onClick = {
                            selectedScreen = when (index) {
                                0 -> "products"
                                1 -> "suppliers"
                                2 -> "categories"
                                3 -> "customers"
                                4 -> "date"
                                else -> "products"
                            }
                            selectedProduct = null
                            editingProduct = null
                            selectedCustomer = null
                            editingCustomer = null
                        },
                        icon = {
                            Icon(
                                imageVector = item.icon,
                                contentDescription = item.label,
                                modifier = Modifier.size(24.dp)
                            )
                        },
                        label = {
                            Text(
                                text = item.label,
                                style = MaterialTheme.typography.labelSmall.copy(fontWeight = FontWeight.Medium)
                            )
                        },
                        colors = NavigationBarItemDefaults.colors(
                            selectedIconColor = Color.White,
                            selectedTextColor = Color.White,
                            unselectedIconColor = Color(0xFFADADAD),
                            unselectedTextColor = Color(0xFFADADAD),
                            indicatorColor = Color.Transparent // sin highlight pill
                        )
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(modifier = Modifier.padding(innerPadding)) {
            when (selectedScreen) {
                "products" -> {
                    when {
                        editingProduct != null -> {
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
                        }
                        selectedProduct != null -> {
                            ProductDetailScreen(
                                productId = selectedProduct!!.id!!,
                                onBack = { selectedProduct = null },
                                onEdit = { editingProduct = selectedProduct },
                                onDelete = {
                                    selectedProduct?.id?.let { id ->
                                        productViewModel.deleteProduct(id)
                                    }
                                    selectedProduct = null
                                }
                            )
                        }
                        else -> {
                            ProductsScreen(
                                onProductClick = { product -> selectedProduct = product },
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
                "customers" -> {
                    when {
                        editingCustomer != null -> {
                            EditCustomerScreen(
                                customer = editingCustomer,
                                onBack = { editingCustomer = null },
                                onSave = { customer ->
                                    if (editingCustomer?.id == null) {
                                        customerViewModel.createCustomer(customer)
                                    } else {
                                        editingCustomer?.id?.let { id ->
                                            customerViewModel.updateCustomer(id, customer)
                                        }
                                    }
                                    editingCustomer = null
                                }
                            )
                        }
                        selectedCustomer != null -> {
                            CustomerDetailScreen(
                                customerId = selectedCustomer!!.id!!,
                                onBack = { selectedCustomer = null },
                                onEdit = { editingCustomer = selectedCustomer },
                                onDelete = {
                                    selectedCustomer?.id?.let { id ->
                                        customerViewModel.deleteCustomer(id)
                                    }
                                    selectedCustomer = null
                                }
                            )
                        }
                        else -> {
                            CustomersScreen(
                                onCustomerClick = { customer -> selectedCustomer = customer },
                                onAddCustomer = { editingCustomer = Customer(id = null, nombre = "", apellidos = "", direccion = "", correo = "", telefono = "", rol = "user", estado = true) },
                                onBack = { selectedScreen = "customers" }
                            )
                        }
                    }
                }
                "date" -> DateScreen()
            }
        }
    }
}
