package com.example.inventoryui.ui.products

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.inventoryui.model.Product

@Composable
fun ProductItem(product: Product, onClick: () -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() }
            .padding(vertical = 12.dp)
    ) {
        Text(text = product.nombreProducto, style = MaterialTheme.typography.titleMedium)
        Text(
            text = "Supplier: ${product.proveedorNombre}",
            style = MaterialTheme.typography.bodySmall
        )
    }
}
