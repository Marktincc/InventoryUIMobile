package com.example.inventoryui.ui.categories

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.inventoryui.model.Category
import com.example.inventoryui.viewmodel.CategoryViewModel
import com.example.inventoryui.viewmodel.CategoryViewModelFactory

fun getIconForCategory(categoryName: String): ImageVector {
    return when {
        categoryName.contains("electr", ignoreCase = true) -> Icons.Default.ElectricalServices
        categoryName.contains("ropa", ignoreCase = true) -> Icons.Default.Checkroom
        categoryName.contains("comida", ignoreCase = true) -> Icons.Default.Fastfood
        categoryName.contains("hogar", ignoreCase = true) -> Icons.Default.Home
        categoryName.contains("tecnología", ignoreCase = true) -> Icons.Default.Computer
        categoryName.contains("deporte", ignoreCase = true) -> Icons.Default.FitnessCenter
        categoryName.contains("juguete", ignoreCase = true) -> Icons.Default.Toys
        categoryName.contains("libro", ignoreCase = true) -> Icons.Default.Book
        else -> Icons.Default.HelpOutline
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CategoriesScreen(
    modifier: Modifier = Modifier,
    onAddCategory: () -> Unit
) {
    val context = LocalContext.current
    val viewModel: CategoryViewModel = viewModel(factory = CategoryViewModelFactory(context))
    val categories by viewModel.categories.collectAsState(initial = emptyList())
    var searchQuery by remember { mutableStateOf("") }

    LaunchedEffect(Unit) {
        viewModel.loadCategories()
    }

    Column(
        modifier = modifier
            .padding(horizontal = 16.dp)
    ) {
        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 16.dp,top = 22.dp),
            placeholder = { Text("Buscar categorías...") },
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

        if (categories.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "No hay categorías disponibles",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(categories.filter { it.name.contains(searchQuery, ignoreCase = true) }) { category ->
                    CategoryItem(
                        category = category,
                        onDelete = { viewModel.deleteCategory(category.id!!.toLong()) }
                    )
                    HorizontalDivider(color = Color(0xFF363636))
                }
            }
        }
    }
}

@Composable
fun CategoryItem(
    category: Category,
    onDelete: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        shape = MaterialTheme.shapes.medium,
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFF363636),
            contentColor = Color.White
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.weight(1f)
            ) {
                Icon(
                    imageVector = getIconForCategory(category.name),
                    contentDescription = category.name,
                    modifier = Modifier
                        .size(40.dp)
                        .padding(end = 16.dp),
                    tint = Color.White
                )
                Text(
                    text = category.name,
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.White
                )
            }
            IconButton(onClick = onDelete) {
                Icon(
                    imageVector = Icons.Default.Delete,
                    contentDescription = "Eliminar categoría",
                    tint = MaterialTheme.colorScheme.error
                )
            }
        }
    }
}


