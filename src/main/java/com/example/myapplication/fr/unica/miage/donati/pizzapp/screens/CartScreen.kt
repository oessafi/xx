package com.example.myapplication.fr.unica.miage.donati.pizzapp.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.myapplication.fr.unica.miage.donati.pizzapp.viewmodel.PizzaViewModel

@Composable
fun CartScreen(
    navController: NavController,
    pizzaViewModel: PizzaViewModel,
    modifier: Modifier = Modifier
) {
    val cartItems = pizzaViewModel.cartItems()

    Column(modifier = modifier.padding(16.dp)) {
        if (cartItems.isEmpty()) {
            Text("Votre panier est vide", style = MaterialTheme.typography.headlineSmall)
        } else {
            LazyColumn(modifier = Modifier.weight(1f)) {
                items(cartItems) { item ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(text = item.pizza.name, style = MaterialTheme.typography.titleMedium)
                            Text(text = "Prix: ${item.pizza.price}€ x ${item.quantity}")
                            Text(text = "Fromage: ${item.extraCheese}%")
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = "Total: ${"%.2f".format(pizzaViewModel.cartTotal())}€",
                style = MaterialTheme.typography.headlineMedium
            )
        }
    }
}