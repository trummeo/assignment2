package com.example.assignment2template.data.remote.api

import retrofit2.http.GET
import retrofit2.http.Query

interface ProductAPIService {
    @GET("products/search")
    suspend fun searchProducts(
        @Query(value = "q") query :String,
        @Query(value = "limit") limit:Int = 10,
        @Query(value = "skip") skip:Int = 0
    ): ProductResponse
}