package com.example.assignment2template.data.remote.api

data class ProductResponse (
    val products: List<ProductDto> = emptyList()
)

data class ProductDto(
    val id: Int,
    val title: String,
    val description: String,
    val category: String,
    val price: Double,
    val rating: Double,
    val thumbnail: String

)