package com.bjcs.listatienda.model


data class ShoppingList(
    val id: Int,
    val title: String,
    val date: String, // ejemplo: "17-05-2025"
    val products: List<Product>
)
