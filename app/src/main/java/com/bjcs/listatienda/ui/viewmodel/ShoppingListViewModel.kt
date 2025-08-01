package com.bjcs.listatienda.ui.viewmodel

import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.ViewModel
import com.bjcs.listatienda.model.ShoppingList

class ShoppingListsViewModel : ViewModel() {

    private val _shoppingLists = mutableStateListOf<ShoppingList>()
    val shoppingLists: List<ShoppingList> get() = _shoppingLists

    // Agrega una lista nueva (en memoria)
    fun addShoppingList(shoppingList: ShoppingList) {
        _shoppingLists.add(shoppingList)
    }

    // Elimina una lista por id
    fun removeShoppingList(listId: Int) {
        _shoppingLists.removeAll { it.id == listId }
    }

    // Actualiza una lista existente por id
    fun updateShoppingList(updatedList: ShoppingList) {
        val index = _shoppingLists.indexOfFirst { it.id == updatedList.id }
        if (index != -1) {
            _shoppingLists[index] = updatedList
        }
    }

    // Busca lista por id
    fun getShoppingListById(id: Int): ShoppingList? {
        return _shoppingLists.find { it.id == id }
    }
}
