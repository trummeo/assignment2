package com.example.assignment2template.data.local.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.assignment2template.data.local.entity.ProductEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface ProductDao{
    @Query("select * from products")
    fun getAllFavorites(): Flow<List<ProductEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertFavorite(product: ProductEntity)

    @Delete
    suspend fun deleteFavorite(product: ProductEntity)

    @Query("SELECT COUNT(*) FROM products WHERE id = :productid")
    suspend fun isFavorite(productid: Int): Int                //return count
}
