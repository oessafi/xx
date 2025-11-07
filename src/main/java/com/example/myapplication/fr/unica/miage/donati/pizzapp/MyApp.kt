package com.example.myapplication.fr.unica.miage.donati.pizzapp

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.myapplication.fr.unica.miage.donati.pizzapp.screens.CartScreen
import com.example.myapplication.fr.unica.miage.donati.pizzapp.screens.DetailPizza
import com.example.myapplication.fr.unica.miage.donati.pizzapp.screens.MenuScreen
import com.example.myapplication.fr.unica.miage.donati.pizzapp.screens.WelcomeScreen
import com.example.myapplication.fr.unica.miage.donati.pizzapp.viewmodel.PizzaViewModel

object PizzaListRoute {
    const val route = "pizza_list"
}

data class PizzaRoute(val idPizza: Int) {
    companion object {
        const val routePattern = "detail/{id}"
        fun create(id: Int) = "detail/$id"
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MyApp(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    val pizzaViewModel: PizzaViewModel = viewModel()

    Scaffold(
        topBar = { TopAppBar(title = { Text("PizzApp") }) },
        bottomBar = {
            BottomAppBar {
                IconButton(onClick = { navController.navigate("welcome") }) {
                    Icon(painter = painterResource(id = android.R.drawable.ic_menu_view), contentDescription = "Welcome")
                }
                IconButton(onClick = { navController.navigate(PizzaListRoute.route) }) {
                    Icon(painter = painterResource(id = android.R.drawable.ic_menu_agenda), contentDescription = "Menu")
                }
                IconButton(onClick = { navController.navigate("cart") }) {
                    Icon(painter = painterResource(id = android.R.drawable.ic_menu_compass), contentDescription = "Cart")
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = "welcome",
            modifier = modifier.fillMaxSize().padding(innerPadding)
        ) {
            composable("welcome") {
                WelcomeScreen(navController = navController, modifier = Modifier.fillMaxSize())
            }

            composable(PizzaListRoute.route) {
                MenuScreen(
                    navController = navController,
                    pizzaViewModel = pizzaViewModel,
                    modifier = Modifier.fillMaxSize().padding(16.dp)
                )
            }

            // Détail pizza
            composable(PizzaRoute.routePattern) { backStackEntry ->
                val pizzaList by pizzaViewModel.pizzas.collectAsState(initial = emptyList())
                val id = backStackEntry.arguments?.getString("id")?.toIntOrNull() ?: 0
                val pizza = pizzaList.getOrNull(id) ?: pizzaList.firstOrNull()

                if (pizza != null) {
                    DetailPizza(pizza = pizza, pizzaViewModel = pizzaViewModel, modifier = Modifier.fillMaxSize().padding(16.dp))
                } else {
                    Text("Chargement de la pizza...")
                }
            }

            composable("cart") {
                CartScreen(navController = navController, pizzaViewModel = pizzaViewModel, modifier = Modifier.fillMaxSize())
            }
        }
    }
}
