package com.example.assignment2template.data.local.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.assignment2template.data.local.dao.ProductDao
import com.example.assignment2template.data.local.entity.ProductEntity


@Database(entities =[ProductEntity::class], version =1)
abstract class ProductDatabase : RoomDatabase() {
    abstract fun productDao(): ProductDao

    companion object {
        private var INSTANCE: ProductDatabase? = null

        fun getDatabase(context: Context): ProductDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    ProductDatabase::class.java,
                    "productsdb")
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}

