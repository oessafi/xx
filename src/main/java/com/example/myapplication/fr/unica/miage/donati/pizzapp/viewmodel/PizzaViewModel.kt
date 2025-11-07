package com.example.myapplication.fr.unica.miage.donati.pizzapp.viewmodel

import android.app.Application
import android.util.Log
import androidx.compose.runtime.mutableStateListOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.Room
import com.example.myapplication.fr.unica.miage.donati.pizzapp.data.OrderEntity
import com.example.myapplication.fr.unica.miage.donati.pizzapp.model.Pizza
import fr.unica.miage.donati.pizzapp.data.AppDatabase
import fr.unica.miage.donati.pizzapp.data.DataSource
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class PizzaViewModel(application: Application) : AndroidViewModel(application) {

    companion object {
        private const val TAG = "PizzaViewModel"
    }

    private val _pizzas = MutableStateFlow<List<Pizza>>(emptyList())
    val pizzas: StateFlow<List<Pizza>> = _pizzas

    // Room DB - AJOUT de fallbackToDestructiveMigration() pour éviter les crashes
    private val db: AppDatabase = Room.databaseBuilder(
        application,
        AppDatabase::class.java,
        "orders.db"
    )
        .fallbackToDestructiveMigration() // Permet de recréer la DB en cas de problème
        .build()

    private val orderDao = db.orderDao()

    init {
        loadPizzas()
    }

    private fun loadPizzas() {
        viewModelScope.launch {
            try {
                _pizzas.value = DataSource().loadPizzas()
            } catch (e: Exception) {
                // Log l'erreur et fournir une liste vide
                Log.e(TAG, "Erreur chargement pizzas", e)
                _pizzas.value = emptyList()
            }
        }
    }

    data class CartItem(val pizza: Pizza, val quantity: Int, val extraCheese: Int = 0)
    private val _cart = mutableStateListOf<CartItem>()

    fun addToCart(pizza: Pizza, quantity: Int = 1, extraCheese: Int = 0) {
        val idx = _cart.indexOfFirst {
            it.pizza.name == pizza.name && it.extraCheese == extraCheese
        }
        if (idx >= 0) {
            val item = _cart[idx]
            _cart[idx] = item.copy(quantity = item.quantity + quantity)
        } else {
            _cart.add(CartItem(pizza = pizza, quantity = quantity, extraCheese = extraCheese))
        }

        // Persistance en arrière-plan avec gestion d'erreur
        viewModelScope.launch {
            try {
                val entity = OrderEntity(
                    pizzaName = pizza.name,
                    pizzaPrice = pizza.price,
                    quantity = quantity,
                    extraCheese = extraCheese
                )
                withContext(Dispatchers.IO) {
                    orderDao.insert(entity)
                }
            } catch (e: Exception) {
                Log.e(TAG, "Erreur insertion Room", e)
            }
        }
    }

    fun cartItems(): List<CartItem> = _cart

    fun cartTotal(): Double = _cart.sumOf { it.pizza.price * it.quantity }

    fun getPastOrders() = orderDao.getAll()

    fun clearCart() {
        _cart.clear()
    }
}