package com.example.myapplication.fr.unica.miage.donati.pizzapp
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController

import fr.unica.miage.donati.pizzapp.data.DataSource
import com.example.myapplication.fr.unica.miage.donati.pizzapp.model.Pizza
import fr.unica.miage.donati.pizzapp.ui.theme.PizzAppTheme

@Composable
fun PizzaMenu(menu: List<Pizza>, modifier: Modifier = Modifier, navController: NavController) {
    LazyColumn(modifier = modifier) {
        items(menu) { pizza ->
            PizzaCard(
                pizza = pizza,
                modifier = Modifier.padding(16.dp),
                onClick = { navController.navigate(PizzaRoute.create(menu.indexOf(pizza))) }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PizzaMenuPreview() {
    PizzAppTheme {
        val sample = DataSource().loadPizzas()
        val navController = rememberNavController()
        PizzaMenu(menu = sample, navController = navController)
    }
}
