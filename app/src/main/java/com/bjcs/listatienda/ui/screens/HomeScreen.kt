package com.bjcs.listatienda.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.bjcs.listatienda.ui.viewmodel.ProductsViewModel
import com.bjcs.listatienda.ui.viewmodel.ShoppingListsViewModel

@Composable
fun HomeScreen(
    productsViewModel: ProductsViewModel,
    shoppingListsViewModel: ShoppingListsViewModel = viewModel()
) {
    var creatingNewList by remember { mutableStateOf(false) }
    var selectedListId by remember { mutableStateOf<Int?>(null) }

    val shoppingLists = shoppingListsViewModel.shoppingLists
    val registeredProducts = productsViewModel.products

    if (creatingNewList) {
        AddListScreen(
            registeredProducts = registeredProducts,
            onListSaved = { newList ->
                shoppingListsViewModel.addShoppingList(newList)
                creatingNewList = false
            },
            onCancel = {
                creatingNewList = false
            }
        )
        return
    }

    selectedListId?.let { id ->
        val list = shoppingListsViewModel.getShoppingListById(id)
        if (list != null) {
            ShoppingListDetailScreen(
                shoppingList = list,
                onBackClick = { selectedListId = null },
                shoppingListsViewModel = shoppingListsViewModel
            )
        }
        return
    }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = { creatingNewList = true }) {
                Text("+")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            Text(
                "Mis listas de compras",
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(16.dp))

            if (shoppingLists.isEmpty()) {
                Text("No hay listas aún", style = MaterialTheme.typography.bodyMedium)
            } else {
                LazyColumn {
                    items(shoppingLists) { list ->
                        ListCard(
                            title = list.title,
                            total = list.products.sumOf { it.price * it.quantity },
                            onClick = {
                                selectedListId = list.id
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ListCard(title: String, total: Double, onClick: () -> Unit) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(title, style = MaterialTheme.typography.titleLarge)
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                "Total estimado: $${"%.2f".format(total)}",
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}
