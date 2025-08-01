package com.bjcs.listatienda.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.bjcs.listatienda.ui.viewmodel.ShoppingListsViewModel

@Composable
fun HistoryScreen(shoppingListsViewModel: ShoppingListsViewModel) {
    val shoppingLists = shoppingListsViewModel.shoppingLists

    Scaffold { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            Text(
                "Historial de compras",
                style = MaterialTheme.typography.headlineMedium
            )

            Spacer(modifier = Modifier.height(16.dp))

            if (shoppingLists.isEmpty()) {
                Text("No hay listas aún", style = MaterialTheme.typography.bodyMedium)
            } else {
                LazyColumn {
                    items(shoppingLists.reversed()) { list ->
                        ListCard(
                            title = list.title,
                            total = list.products.sumOf { it.price * it.quantity },
                            onClick = { /* No hace nada en historial */ }
                        )
                    }
                }
            }
        }
    }
}
