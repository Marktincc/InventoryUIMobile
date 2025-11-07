package com.example.inventoryui.ui.inventory

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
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
import com.example.inventoryui.data.SessionManager
import com.example.inventoryui.model.Category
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
import com.example.inventoryui.viewmodel.CategoryViewModel
import com.example.inventoryui.viewmodel.CategoryViewModelFactory
import kotlinx.coroutines.launch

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
    var showAddCategoryDialog by remember { mutableStateOf(false) }
    var categoryNameInput by remember { mutableStateOf("") }

    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    val productViewModel: ProductViewModel = viewModel(factory = ProductViewModelFactory(context))
    val customerViewModel: CustomerViewModel = viewModel(factory = CustomerViewModelFactory(context))
    val categoryViewModel: CategoryViewModel = viewModel(factory = CategoryViewModelFactory(context))

    val items = listOf(
        BottomNavItem("Products", Icons.Default.Inventory2),
        BottomNavItem("Suppliers", Icons.Default.LocalShipping),
        BottomNavItem("Categories", Icons.Default.Category),
        BottomNavItem("Customers", Icons.Default.People),
        BottomNavItem("Login Date", Icons.Default.CalendarMonth)
    )

    val navController = LocalNavController.current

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
            TopAppBar(
                title = { Text("Inventory App", color = Color.White) },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color(0xFF141414)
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
        floatingActionButton = {
            if (selectedScreen == "categories") {
                FloatingActionButton(
                    onClick = { showAddCategoryDialog = true },
                    shape = RoundedCornerShape(8.dp),
                    containerColor = Color.Black,
                    contentColor = Color.White
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Add Category"
                    )
                }
            }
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
                                onBack = { editingProduct = null }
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
                    onAddCategory = { showAddCategoryDialog = true }
                )
                "customers" -> {
                    when {
                        editingCustomer != null -> {
                            EditCustomerScreen(
                                customer = editingCustomer,
                                onBack = { editingCustomer = null }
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

    if (showAddCategoryDialog) {
        AlertDialog(
            onDismissRequest = { showAddCategoryDialog = false },
            title = { Text("Agregar Categoría", color = Color.White) },
            text = {
                OutlinedTextField(
                    value = categoryNameInput,
                    onValueChange = { categoryNameInput = it },
                    label = { Text("Nombre de la categoría") },
                    shape = RoundedCornerShape(8.dp),
                    colors = textFieldColors
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (categoryNameInput.isNotBlank()) {
                            categoryViewModel.createCategory(
                                Category(
                                    id = null,
                                    name = categoryNameInput
                                )
                            )
                            showAddCategoryDialog = false
                            categoryNameInput = ""
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.White, contentColor = Color.Black)
                ) {
                    Text("Agregar")
                }
            },
            dismissButton = {
                TextButton(onClick = { showAddCategoryDialog = false }) {
                    Text("Cancelar", color = Color.White)
                }
            },
            containerColor = Color(0xFF262626)
        )
    }
}
