package com.example.assignment2template.data.repository

import com.example.assignment2template.data.local.dao.ProductDao
import com.example.assignment2template.data.local.entity.ProductEntity
import com.example.assignment2template.data.remote.api.ProductAPIService
import com.example.assignment2template.data.remote.api.ProductDto
import com.example.assignment2template.data.remote.api.RetrofitInstance
import kotlinx.coroutines.flow.Flow

class ProductRepository(
    private val apiService: ProductAPIService ,
    private val productDao: ProductDao) {
    suspend fun searchProducts(query: String): List<ProductDto>{   //the only func to communicate with API
        val response = apiService.searchProducts(query)
        return response.products
    }

    //fun to communicate with room database
    fun getFavourite(): Flow<List<ProductEntity>>{
        return productDao.getAllFavorites()
    }
    suspend fun addFavorite(product: ProductDto) {
        val favorite = ProductEntity(
            id = product.id,
            title = product.title,
            description = product.description,
            category = product.category,
            price = product.price,
            rating = product.rating,
            thumbnail = product.thumbnail
        )

        productDao.insertFavorite(favorite)
    }
    suspend fun removeFavorite(product: ProductEntity){
        productDao.deleteFavorite(product)
    }
    suspend fun isFavorite(productId: Int): Boolean{
        return productDao.isFavorite(productId)>0
    }
}