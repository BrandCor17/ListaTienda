package com.bjcs.listatienda.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.bjcs.listatienda.model.Product
import com.bjcs.listatienda.model.ShoppingList
import com.bjcs.listatienda.ui.viewmodel.ShoppingListsViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ShoppingListDetailScreen(
    shoppingList: ShoppingList,
    onBackClick: () -> Unit,
    shoppingListsViewModel: ShoppingListsViewModel = viewModel()
) {
    var editableList by remember { mutableStateOf(shoppingList.copy()) }
    val hasChanges = editableList != shoppingList

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text(editableList.title) },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Volver")
                    }
                }
            )
        },
        bottomBar = {
            Button(
                onClick = {
                    shoppingListsViewModel.updateShoppingList(editableList)
                    onBackClick()
                },
                enabled = hasChanges,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp)
            ) {
                Text("Guardar cambios")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
        ) {
            Text("Productos en la lista:", style = MaterialTheme.typography.titleLarge)
            Spacer(modifier = Modifier.height(8.dp))

            if (editableList.products.isEmpty()) {
                Text("No hay productos en esta lista.", style = MaterialTheme.typography.bodyMedium)
            } else {
                LazyColumn {
                    items(editableList.products) { product ->
                        ProductEditableItem(
                            product = product,
                            onQuantityChange = { newQuantity ->
                                val updated = editableList.products.map {
                                    if (it.name == product.name) it.copy(quantity = newQuantity) else it
                                }
                                editableList = editableList.copy(products = updated)
                            },
                            onRemove = {
                                val updated = editableList.products.filter { it.name != product.name }
                                editableList = editableList.copy(products = updated)
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            val total = editableList.products.sumOf { it.price * it.quantity }
            Text("Total estimado: $${"%.2f".format(total)}", style = MaterialTheme.typography.titleLarge)
        }
    }
}

@Composable
fun ProductEditableItem(
    product: Product,
    onQuantityChange: (Int) -> Unit,
    onRemove: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Column {
                Text(product.name, style = MaterialTheme.typography.titleMedium)
                Text(
                    "Precio: $${"%.2f".format(product.price)} (x${product.quantity})",
                    style = MaterialTheme.typography.bodySmall
                )
                Spacer(modifier = Modifier.height(4.dp))
                OutlinedTextField(
                    value = product.quantity.toString(),
                    onValueChange = {
                        val newQuantity = it.toIntOrNull() ?: 1
                        onQuantityChange(newQuantity)
                    },
                    label = { Text("Cantidad") },
                    modifier = Modifier.width(100.dp)
                )
            }

            IconButton(onClick = onRemove) {
                Icon(Icons.Default.Close, contentDescription = "Eliminar")
            }
        }
    }
}
