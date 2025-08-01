package com.bjcs.listatienda.ui.screens

import android.widget.Toast
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp

@Composable
fun SettingsScreen() {
    val context = LocalContext.current

    var selectedCurrency by remember { mutableStateOf("USD") }

    val currencyOptions = listOf("USD", "EUR", "CLP", "MXN", "CRC")

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Text("Ajustes", style = MaterialTheme.typography.headlineMedium)

        Spacer(modifier = Modifier.height(24.dp))

        Text("Moneda", style = MaterialTheme.typography.titleMedium)

        Spacer(modifier = Modifier.height(8.dp))

        // Selector de moneda
        DropdownMenuBox(
            selectedCurrency = selectedCurrency,
            options = currencyOptions,
            onCurrencySelected = { selectedCurrency = it }
        )

        Spacer(modifier = Modifier.height(32.dp))

        Text("Opciones", style = MaterialTheme.typography.titleMedium)

        Spacer(modifier = Modifier.height(8.dp))

        Button(onClick = {
            Toast.makeText(context, "Modo oscuro: funcionalidad pendiente", Toast.LENGTH_SHORT).show()
        }) {
            Text("Cambiar modo claro/oscuro")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                Toast.makeText(context, "Todos los datos han sido eliminados (simulado)", Toast.LENGTH_SHORT).show()
            },
            colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
        ) {
            Text("Borrar todos los datos", color = MaterialTheme.colorScheme.onError)
        }
    }
}



@Composable
fun DropdownMenuBox(
    selectedCurrency: String,
    options: List<String>,
    onCurrencySelected: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }

    Box {
        OutlinedButton(onClick = { expanded = true }) {
            Text("Moneda actual: $selectedCurrency")
        }
        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false }
        ) {
            options.forEach { currency ->
                DropdownMenuItem(
                    text = { Text(currency) },
                    onClick = {
                        onCurrencySelected(currency)
                        expanded = false
                    }
                )
            }
        }
    }
}
