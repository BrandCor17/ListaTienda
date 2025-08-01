package com.bjcs.listatienda.model

data class Product(
    val id: Int,
    val name: String,
    val price: Double,
    val quantity: Int = 1,
    val category: String? = null,
    val imageUrl: String? = "",
)
