package com.bjcs.listatienda.data

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.bjcs.listatienda.model.ShoppingList
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore("shopping_lists_prefs")

class DataStoreManager(private val context: Context) {

    private val gson = Gson()
    private val SHOPPING_LISTS_KEY = stringPreferencesKey("shopping_lists")

    // ✅ Este es el Flow que te faltaba
    val shoppingLists: Flow<List<ShoppingList>> = context.dataStore.data
        .map { preferences ->
            val json = preferences[SHOPPING_LISTS_KEY] ?: "[]"
            val type = object : TypeToken<List<ShoppingList>>() {}.type
            gson.fromJson(json, type)
        }

    suspend fun saveShoppingLists(lists: List<ShoppingList>) {
        context.dataStore.edit { preferences ->
            val json = gson.toJson(lists)
            preferences[SHOPPING_LISTS_KEY] = json
        }
    }
}
