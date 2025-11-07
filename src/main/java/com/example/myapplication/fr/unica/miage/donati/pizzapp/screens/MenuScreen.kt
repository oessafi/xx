package com.example.myapplication.fr.unica.miage.donati.pizzapp.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.myapplication.fr.unica.miage.donati.pizzapp.viewmodel.PizzaViewModel
import com.example.myapplication.fr.unica.miage.donati.pizzapp.PizzaRoute

@Composable
fun MenuScreen(navController: NavController, pizzaViewModel: PizzaViewModel, modifier: Modifier = Modifier) {
    val menu by pizzaViewModel.pizzas.collectAsState(initial = emptyList())

    LazyColumn(modifier = modifier) {
        itemsIndexed(menu) { index, pizza ->
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)
                    .clickable { navController.navigate(PizzaRoute.create(index)) }
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(text = pizza.name)
                    Text(text = "${pizza.price} €")
                }
            }
        }
    }
}
