package fr.unica.miage.donati.pizzapp.data

import com.example.myapplication.R
import com.example.myapplication.fr.unica.miage.donati.pizzapp.model.Pizza

class DataSource {
    fun loadPizzas(): List<Pizza> {
        return listOf(
            Pizza("Margherita", 8.50, R.drawable.logo),
            Pizza("Reine", 10.00, R.drawable.logo),
            Pizza("4 Fromages", 11.50, R.drawable.logo),
            Pizza("Calzone", 12.00, R.drawable.logo),
            Pizza("Napolitaine", 9.50, R.drawable.logo)
        )
    }
}