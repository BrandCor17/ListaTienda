package com.bjcs.listatienda.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.bjcs.listatienda.ui.screens.*
import com.bjcs.listatienda.ui.viewmodel.ProductsViewModel
import com.bjcs.listatienda.ui.viewmodel.ShoppingListsViewModel

@Composable
fun BottomNavGraph(
    navController: NavHostController,
    shoppingListsViewModel: ShoppingListsViewModel,
    productsViewModel: ProductsViewModel
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                shoppingListsViewModel = shoppingListsViewModel,
                productsViewModel = productsViewModel
            )
        }
        composable(Screen.Products.route) {
            ProductsScreen(productsViewModel = productsViewModel)
        }
        composable(Screen.History.route) {
            HistoryScreen(shoppingListsViewModel = shoppingListsViewModel)
        }
    }
}
