package com.bjcs.listatienda

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.rememberNavController
import com.bjcs.listatienda.ui.navigation.BottomNavGraph
import com.bjcs.listatienda.ui.navigation.BottomNavigationBar
import com.bjcs.listatienda.ui.theme.ListaTiendaTheme
import com.bjcs.listatienda.ui.viewmodel.ProductsViewModel
import com.bjcs.listatienda.ui.viewmodel.ShoppingListsViewModel

class MainActivity : ComponentActivity() {

    // ViewModels compartidos para toda la app
    private val shoppingListsViewModel: ShoppingListsViewModel by viewModels()
    private val productsViewModel: ProductsViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ListaTiendaTheme {
                AppContent(
                    shoppingListsViewModel = shoppingListsViewModel,
                    productsViewModel = productsViewModel
                )
            }
        }
    }
}

@Composable
fun AppContent(
    shoppingListsViewModel: ShoppingListsViewModel,
    productsViewModel: ProductsViewModel
) {
    val navController = rememberNavController()

    Scaffold(
        bottomBar = {
            BottomNavigationBar(navController = navController)
        }
    ) { padding ->
        Box(modifier = Modifier.padding(padding)) {
            BottomNavGraph(
                navController = navController,
                shoppingListsViewModel = shoppingListsViewModel,
                productsViewModel = productsViewModel
            )
        }
    }
}

