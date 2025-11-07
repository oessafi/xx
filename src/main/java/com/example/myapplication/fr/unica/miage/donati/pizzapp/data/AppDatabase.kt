package fr.unica.miage.donati.pizzapp.data

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.myapplication.fr.unica.miage.donati.pizzapp.data.OrderDao
import com.example.myapplication.fr.unica.miage.donati.pizzapp.data.OrderEntity

@Database(entities = [OrderEntity::class], version = 1, exportSchema = false)
abstract class AppDatabase : RoomDatabase() {
    abstract fun orderDao(): OrderDao
}
