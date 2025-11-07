package com.example.myapplication.fr.unica.miage.donati.pizzapp.screens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.saveable.rememberSaveable
import kotlin.math.roundToInt
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.myapplication.fr.unica.miage.donati.pizzapp.model.Pizza
import com.example.myapplication.fr.unica.miage.donati.pizzapp.viewmodel.PizzaViewModel

@Composable
fun DetailPizza(pizza: Pizza, pizzaViewModel: PizzaViewModel, modifier: Modifier = Modifier) {
	// rememberSaveable so the value survives configuration changes and recompositions
	var extraCheese by rememberSaveable { mutableStateOf(50) }

	Scaffold(
		floatingActionButton = {
			FloatingActionButton(onClick = {
				// add the pizza to cart with quantity 1 and the selected extraCheese
				pizzaViewModel.addToCart(pizza, 1, extraCheese)
			}) {
				Icon(imageVector = Icons.Filled.ShoppingCart, contentDescription = "Order")
			}
		}
	) { innerPadding ->
		Column(
			modifier = modifier
				.padding(innerPadding)
				.padding(16.dp)
				.verticalScroll(rememberScrollState())
				.fillMaxSize(),
			horizontalAlignment = Alignment.CenterHorizontally,
			// use Top so content flows from top and doesn't overlap when image is large
			verticalArrangement = Arrangement.Top
		) {
			// Only show the image if a valid drawable resource id is provided
			if (pizza.image != 0) {
				Image(
					painter = painterResource(id = pizza.image),
					contentDescription = pizza.name,
					contentScale = ContentScale.FillBounds,
					modifier = Modifier
						.size(200.dp)
						.padding(16.dp)
						.align(Alignment.CenterHorizontally)
				)
			}

			Spacer(modifier = Modifier.height(16.dp))
			Text(text = pizza.name, style = MaterialTheme.typography.headlineMedium)
			Spacer(modifier = Modifier.height(8.dp))
			// Display price with two decimals and euro symbol
			Text(text = "Prix : ${"%.2f".format(pizza.price)} €", style = MaterialTheme.typography.bodyMedium)
			Spacer(modifier = Modifier.height(8.dp))
			// show current extra cheese value above the slider so it's always visible
			// Show current extra cheese value above the slider so it's always visible
			Text(text = "Fromage en plus : $extraCheese%", style = MaterialTheme.typography.bodyMedium)
			Slider(
				value = extraCheese.toFloat(),
				onValueChange = {
					// round to int for display
					extraCheese = it.roundToInt()
				},
				valueRange = 0f..100f,
				steps = 4
			)

			Spacer(modifier = Modifier.height(16.dp))
		}
	}
}