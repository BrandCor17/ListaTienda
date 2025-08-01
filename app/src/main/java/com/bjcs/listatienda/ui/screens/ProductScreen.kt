package com.bjcs.listatienda.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.bjcs.listatienda.model.Product
import com.bjcs.listatienda.ui.viewmodel.ProductsViewModel

@Composable
fun ProductsScreen(
    productsViewModel: ProductsViewModel = viewModel()
) {
    var searchText by remember { mutableStateOf("") }
    var addingProduct by remember { mutableStateOf(false) }

    val products = productsViewModel.products

    if (addingProduct) {
        AddProductScreen(
            onProductSaved = { newProduct ->
                productsViewModel.addProduct(newProduct)
                addingProduct = false
            },
            onCancel = { addingProduct = false }
        )
        return
    }

    val filteredProducts = products.filter {
        it.name.contains(searchText, ignoreCase = true)
    }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = { addingProduct = true }) {
                Text("+")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
        ) {
            Text("Productos registrados", style = MaterialTheme.typography.headlineMedium)
            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = searchText,
                onValueChange = { searchText = it },
                label = { Text("Buscar producto") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(16.dp))

            if (filteredProducts.isEmpty()) {
                Text("No hay productos registrados.", style = MaterialTheme.typography.bodyMedium)
            } else {
                LazyColumn {
                    items(filteredProducts) { product ->
                        ProductCard(product)
                    }
                }
            }
        }
    }
}

@Composable
fun ProductCard(product: Product) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(product.name, style = MaterialTheme.typography.titleMedium)
            Text(
                "Precio: $${"%.2f".format(product.price)}",
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}
