package com.example.myapplication.fr.unica.miage.donati.pizzapp.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.myapplication.fr.unica.miage.donati.pizzapp.data.OrderEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface OrderDao {
    @Insert
    fun insert(order: OrderEntity): Long

    @Query("SELECT * FROM orders ORDER BY timestamp DESC")
    fun getAll(): Flow<List<OrderEntity>>

    @Query("DELETE FROM orders")
    fun clearAll(): Int
}
