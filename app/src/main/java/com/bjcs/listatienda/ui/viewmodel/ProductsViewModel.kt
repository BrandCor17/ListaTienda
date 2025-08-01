package com.bjcs.listatienda.ui.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.bjcs.listatienda.model.Product

class ProductsViewModel : ViewModel() {

    private val _products = mutableStateListOf<Product>()
    val products: List<Product> get() = _products

    fun addProduct(name: String, price: Double, quantity: Int = 1) {
        val newId = (_products.maxOfOrNull { it.id } ?: 0) + 1
        val imageUrl = "https://source.unsplash.com/featured/?$name"

        val product = Product(
            id = newId,
            name = name,
            price = price,
            quantity = quantity,
            imageUrl = imageUrl
        )
        _products.add(product)
    }

    fun removeProduct(productId: Int) {
        _products.removeAll { it.id == productId }
    }
}
