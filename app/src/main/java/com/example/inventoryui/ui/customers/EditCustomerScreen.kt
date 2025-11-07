package com.example.inventoryui.ui.customers

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.inventoryui.model.Customer
import com.example.inventoryui.viewmodel.CustomerViewModel
import com.example.inventoryui.viewmodel.CustomerViewModelFactory

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditCustomerScreen(
    customer: Customer?,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val viewModel: CustomerViewModel = viewModel(factory = CustomerViewModelFactory(context))

    var nombre by remember { mutableStateOf(customer?.nombre ?: "") }
    var apellidos by remember { mutableStateOf(customer?.apellidos ?: "") }
    var direccion by remember { mutableStateOf(customer?.direccion ?: "") }
    var correo by remember { mutableStateOf(customer?.correo ?: "") }
    var telefono by remember { mutableStateOf(customer?.telefono ?: "") }
    var rol by remember { mutableStateOf(customer?.rol ?: "user") }
    var estado by remember { mutableStateOf(customer?.estado ?: true) }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }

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
                title = { Text(if (customer == null) "Add Customer" else "Edit Customer", color = Color.White) },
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
        val scrollState = rememberScrollState()
        Column(
            modifier = Modifier
                .padding(innerPadding)
                .padding(16.dp)
                .fillMaxWidth()
                .verticalScroll(scrollState),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("First Name") },
                modifier = Modifier.fillMaxWidth(),
                colors = textFieldColors,
                shape = MaterialTheme.shapes.medium
            )
            OutlinedTextField(
                value = apellidos,
                onValueChange = { apellidos = it },
                label = { Text("Last Name") },
                modifier = Modifier.fillMaxWidth(),
                colors = textFieldColors,
                shape = MaterialTheme.shapes.medium
            )
            OutlinedTextField(
                value = direccion,
                onValueChange = { direccion = it },
                label = { Text("Address") },
                modifier = Modifier.fillMaxWidth(),
                colors = textFieldColors,
                shape = MaterialTheme.shapes.medium
            )
            OutlinedTextField(
                value = correo,
                onValueChange = { correo = it },
                label = { Text("Email") },
                modifier = Modifier.fillMaxWidth(),
                colors = textFieldColors,
                shape = MaterialTheme.shapes.medium
            )
            OutlinedTextField(
                value = telefono,
                onValueChange = { telefono = it },
                label = { Text("Phone") },
                modifier = Modifier.fillMaxWidth(),
                colors = textFieldColors,
                shape = MaterialTheme.shapes.medium
            )

            var expandedRole by remember { mutableStateOf(false) }
            val roles = listOf("admin", "user")

            ExposedDropdownMenuBox(
                expanded = expandedRole,
                onExpandedChange = { expandedRole = it }
            ) {
                OutlinedTextField(
                    value = rol,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Role") },
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedRole)
                    },
                    modifier = Modifier
                        .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                        .fillMaxWidth(),
                    colors = textFieldColors,
                    shape = MaterialTheme.shapes.medium
                )
                ExposedDropdownMenu(
                    expanded = expandedRole,
                    onDismissRequest = { expandedRole = false }
                ) {
                    roles.forEach { roleOption ->
                        DropdownMenuItem(
                            text = { Text(roleOption, color = Color.White) },
                            onClick = {
                                rol = roleOption
                                expandedRole = false
                            }
                        )
                    }
                }
            }

            if (customer?.id == null) {
                OutlinedTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = { Text("Password") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = textFieldColors,
                    shape = MaterialTheme.shapes.medium,
                    visualTransformation = PasswordVisualTransformation()
                )
                OutlinedTextField(
                    value = confirmPassword,
                    onValueChange = { confirmPassword = it },
                    label = { Text("Confirm Password") },
                    modifier = Modifier.fillMaxWidth(),
                    colors = textFieldColors,
                    shape = MaterialTheme.shapes.medium,
                    visualTransformation = PasswordVisualTransformation()
                )
            }
            Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
                Checkbox(checked = estado, onCheckedChange = { estado = it })
                Text(text = "Active", color = Color.White)
            }

            Button(
                onClick = {
                    val updatedCustomer = (customer ?: Customer(id = null, nombre = "", apellidos = "", direccion = "", correo = "", telefono = "", rol = "", estado = true)).copy(
                        id = customer?.id,
                        nombre = nombre,
                        apellidos = apellidos,
                        direccion = direccion,
                        correo = correo,
                        telefono = telefono,
                        rol = rol,
                        estado = estado,
                        password = if (password.isNotEmpty()) password else null
                    )
                    if (customer == null) {
                        viewModel.createCustomer(updatedCustomer)
                    } else {
                        customer.id?.let { viewModel.updateCustomer(it, updatedCustomer) }
                    }
                    onBack()
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color.Black,
                    contentColor = Color.White
                ),
                shape = MaterialTheme.shapes.medium
            ) {
                Text(if (customer == null) "Add Customer" else "Save Changes")
            }
        }
    }
}
