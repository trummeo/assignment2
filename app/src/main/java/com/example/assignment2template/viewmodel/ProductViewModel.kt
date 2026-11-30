package com.example.assignment2template.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.assignment2template.data.remote.api.ProductDto
import com.example.assignment2template.data.repository.ProductRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import android.util.Log
class ProductViewModel(private val repository: ProductRepository) : ViewModel(){
    private val _searchResults = MutableStateFlow<List<ProductDto>>(value = emptyList())
    val searchResults: StateFlow<List<ProductDto>> = _searchResults.asStateFlow()

    fun searchProducts(query: String){
        viewModelScope.launch{
            try {
                val results = repository.searchProducts(query)
                _searchResults.value = results
                if (results.isEmpty()){
                    Log.d("error", "No Product")
                }
            } catch (e: Exception){
                Log.d("error",e.message.toString())

            }
        }
    }

}