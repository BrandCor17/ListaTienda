package com.bjcs.listatienda.ui.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.bjcs.listatienda.model.Product
import com.bjcs.listatienda.model.ShoppingList
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddListScreen(
    registeredProducts: List<Product>,
    onListSaved: (ShoppingList) -> Unit,
    onCancel: () -> Unit
) {
    val context = LocalContext.current

    var searchText by remember { mutableStateOf("") }
    var selectedProducts by remember { mutableStateOf(mutableListOf<Product>()) }

    val filteredProducts = registeredProducts.filter {
        it.name.contains(searchText, ignoreCase = true)
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = { Text("Crear nueva lista") },
                navigationIcon = {
                    IconButton(onClick = onCancel) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Volver")
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    if (selectedProducts.isEmpty()) {
                        Toast.makeText(context, "Agrega al menos un producto", Toast.LENGTH_SHORT).show()
                        return@FloatingActionButton
                    }

                    val dateNow = Date()
                    val formatter = SimpleDateFormat("EEEE dd-MM-yyyy", Locale("es"))
                    val title = "Lista del ${formatter.format(dateNow)}"

                    onListSaved(
                        ShoppingList(
                            id = (0..100000).random(),
                            title = title.replaceFirstChar { it.uppercase() },
                            date = formatter.format(dateNow),
                            products = selectedProducts.toList()
                        )
                    )

                    Toast.makeText(context, "Lista guardada", Toast.LENGTH_SHORT).show()
                    selectedProducts.clear()
                }
            ) {
                Text("✔")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
        ) {
            OutlinedTextField(
                value = searchText,
                onValueChange = { searchText = it },
                label = { Text("Buscar producto") },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))

            Text("Productos disponibles", style = MaterialTheme.typography.titleMedium)
            Spacer(modifier = Modifier.height(8.dp))

            if (filteredProducts.isEmpty()) {
                Text("No hay productos que coincidan", style = MaterialTheme.typography.bodyMedium)
            } else {
                LazyColumn(
                    modifier = Modifier
                        .height(200.dp)
                        .background(MaterialTheme.colorScheme.surfaceVariant)
                        .padding(4.dp)
                ) {
                    items(filteredProducts) { product ->
                        ProductSelectableItem(
                            product = product,
                            selectedProducts = selectedProducts,
                            onSelectionChange = { updatedList ->
                                selectedProducts = updatedList.toMutableList()
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (selectedProducts.isNotEmpty()) {
                Text("Productos seleccionados", style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(8.dp))

                LazyColumn(
                    modifier = Modifier
                        .height(200.dp)
                        .background(MaterialTheme.colorScheme.surfaceVariant)
                        .padding(4.dp)
                ) {
                    items(selectedProducts) { product ->
                        SelectedProductItem(
                            product = product,
                            onQuantityChange = { newQuantity ->
                                val updated = selectedProducts.map {
                                    if (it.name == product.name) it.copy(quantity = newQuantity) else it
                                }
                                selectedProducts = updated.toMutableList()
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            val total = selectedProducts.sumOf { it.price * it.quantity }
            Text(
                "Total estimado: $${"%.2f".format(total)}",
                style = MaterialTheme.typography.titleLarge
            )
        }
    }
}

@Composable
fun ProductSelectableItem(
    product: Product,
    selectedProducts: MutableList<Product>,
    onSelectionChange: (List<Product>) -> Unit
) {
    val isSelected = selectedProducts.any { it.name == product.name }
    val currentQuantity = selectedProducts.find { it.name == product.name }?.quantity ?: 1

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .clickable {
                if (!isSelected) {
                    onSelectionChange(selectedProducts + product.copy(quantity = currentQuantity))
                } else {
                    onSelectionChange(selectedProducts.filter { it.name != product.name })
                }
            },
        colors = CardDefaults.cardColors(
            containerColor = if (isSelected) MaterialTheme.colorScheme.primary.copy(alpha = 0.3f)
            else MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(product.name, style = MaterialTheme.typography.titleMedium)
                Text("Precio: $${"%.2f".format(product.price)}", style = MaterialTheme.typography.bodySmall)
            }
            Text(if (isSelected) "✓" else "", style = MaterialTheme.typography.bodyLarge)
        }
    }
}

@Composable
fun SelectedProductItem(
    product: Product,
    onQuantityChange: (Int) -> Unit
) {
    var quantity by remember { mutableStateOf(product.quantity) }

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(
            modifier = Modifier
                .padding(12.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(product.name, style = MaterialTheme.typography.titleMedium)
                Text("Precio: $${"%.2f".format(product.price)}", style = MaterialTheme.typography.bodySmall)
            }

            Row(verticalAlignment = Alignment.CenterVertically) {
                Button(
                    onClick = {
                        if (quantity > 1) {
                            quantity--
                            onQuantityChange(quantity)
                        }
                    },
                    contentPadding = PaddingValues(0.dp),
                    modifier = Modifier.size(36.dp)
                ) {
                    Text("-")
                }

                Text(
                    quantity.toString(),
                    style = MaterialTheme.typography.titleMedium,
                    modifier = Modifier.padding(horizontal = 8.dp)
                )

                Button(
                    onClick = {
                        quantity++
                        onQuantityChange(quantity)
                    },
                    contentPadding = PaddingValues(0.dp),
                    modifier = Modifier.size(36.dp)
                ) {
                    Text("+")
                }
            }
        }
    }
}
