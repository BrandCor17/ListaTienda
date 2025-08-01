package com.bjcs.listatienda.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String, val icon: ImageVector, val title: String) {
    object Home : Screen("home", Icons.Filled.Home, "Inicio")
    object Products : Screen("products", Icons.Filled.List, "Productos")
    object History : Screen("history", Icons.Filled.DateRange, "Historial")
    object Settings : Screen("settings", Icons.Filled.Settings, "Ajustes")
}
