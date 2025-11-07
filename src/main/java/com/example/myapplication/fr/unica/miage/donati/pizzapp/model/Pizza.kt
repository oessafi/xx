package com.example.myapplication.fr.unica.miage.donati.pizzapp.model

/**
 * Simple model representing a pizza.
 * image: optional drawable resource id (0 means no image)
 */
data class Pizza(
    val name: String,
    val price: Double,
    val image: Int
)