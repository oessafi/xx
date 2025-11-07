package com.example.myapplication.fr.unica.miage.donati.pizzapp

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myapplication.fr.unica.miage.donati.pizzapp.model.Pizza
import com.example.myapplication.R
@Composable
fun PizzaCard(pizza: Pizza, modifier: Modifier = Modifier, onClick: () -> Unit = {}) {
    Card(
        modifier = modifier,
        onClick = onClick
    ) {
        Column(modifier = modifier) {
            // Show image only if provided (non-zero resource id)
            if (pizza.image != 0) {
                Image(
                    painter = painterResource(id = pizza.image),
                    contentDescription = pizza.name,
                    modifier = Modifier
                        .padding(16.dp)
                        .align(Alignment.CenterHorizontally)
                )
            }
            Text(
                text = pizza.name,
                modifier = modifier
                    .padding(16.dp)
                    .align(Alignment.CenterHorizontally),
                style = MaterialTheme.typography.headlineMedium
            )

            Text(
                text = "Prix = " + pizza.price.toString() + "€",
                modifier = Modifier
                    .padding(16.dp)
                    .align(Alignment.CenterHorizontally),
                style = MaterialTheme.typography.headlineSmall
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PizzaCardPreview() {
    // example preview pizza
    PizzaCard(pizza = Pizza(name = "Margherita", price = 8.5, image = R.drawable.ic_launcher_foreground))
}
