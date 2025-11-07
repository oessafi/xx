package com.example.myapplication.fr.unica.miage.donati.pizzapp.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "orders")
data class OrderEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val pizzaName: String,
    val pizzaPrice: Double,
    val quantity: Int,
    val extraCheese: Int,
    val timestamp: Long = System.currentTimeMillis()
)
