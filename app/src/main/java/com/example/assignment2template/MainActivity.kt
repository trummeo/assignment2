package com.example.assignment2template

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import com.example.assignment2template.ui.screens.HomeScreen
import com.example.assignment2template.ui.theme.Assignment2TemplateTheme
import com.example.assignment2template.viewmodel.ProductViewModel
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.lifecycleScope
import com.example.assignment2template.data.local.database.ProductDatabase
import kotlinx.coroutines.launch
import com.example.assignment2template.data.remote.api.RetrofitInstance
import com.example.assignment2template.data.repository.ProductRepository
import com.example.assignment2template.viewmodel.ProductViewModelFactory
import androidx.activity.viewModels
import com.example.assignment2template.data.local.entity.ProductEntity
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first

class MainActivity : ComponentActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("MY_TEST", "MAIN ACTIVITY IS RUNNING")

        val database = ProductDatabase.getDatabase(applicationContext)
        val repository = ProductRepository(RetrofitInstance.api, database.productDao())
        val viewModel : ProductViewModel by viewModels {
            ProductViewModelFactory(repository)
        }



        enableEdgeToEdge()
        setContent {
            Assignment2TemplateTheme {
                HomeScreen(modifier = Modifier.fillMaxSize())
            }
        }
        lifecycleScope.launch {
            try {
                val response = RetrofitInstance.api.searchProducts("king")

                Log.d("API_TEST", "Total products: ${response.products.size}")

                response.products.forEach { product ->
                    Log.d(
                        "API_TEST",
                        "ID: ${product.id}, Title: ${product.title}, Price: ${product.price}"
                    )
                }

            } catch (e: Exception) {
                Log.e("API_TEST", "API Error: ${e.message}", e)
            }
        }
        lifecycleScope.launch(Dispatchers.IO) {
            try {
                val database = ProductDatabase.getDatabase(applicationContext)
                val productDao = database.productDao()

                val sampleProducts = listOf(
                    ProductEntity(
                        16, "Apple", "Fresh and crisp apples",
                        "groceries", 1.99, 4.19, "apple-thumbnail-url"
                    ),
                    ProductEntity(
                        17, "Beef Steak", "High-quality beef steak",
                        "groceries", 12.99, 4.47, "beef-thumbnail-url"
                    ),
                    ProductEntity(
                        18, "Cat Food", "Nutritious cat food",
                        "groceries", 8.99, 3.13, "cat-food-thumbnail-url"
                    )
                )

                // save products
                sampleProducts.forEach {
                    productDao.insertFavorite(it)
                }

                // retrieve saved products
                val savedProducts = productDao.getAllFavorites().first()

                Log.d("ROOM_TEST", "Total saved: ${savedProducts.size}")

                savedProducts.forEach {
                    Log.d("ROOM_TEST", "ID: ${it.id}, Name: ${it.title}")
                }

                // check if Apple exists
                val exists = productDao.isFavorite(16) > 0

                Log.d("ROOM_TEST", "Is Apple a favorite? $exists")

            } catch (e: Exception) {
                Log.e("ROOM_TEST", "Room Error: ${e.message}", e)
            }
        }
    }
}
