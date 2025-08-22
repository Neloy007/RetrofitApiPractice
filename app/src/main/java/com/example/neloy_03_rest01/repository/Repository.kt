package com.example.neloy_03_rest01.repository

import com.example.neloy_03_rest01.model.Product
import com.example.neloy_03_rest01.model.ProductResponse
import com.example.neloy_03_rest01.network.RetrofitClient
import com.example.neloy_03_rest01.utils.NetworkResult

class Repository {
    suspend fun fetchProducts(offset: Int = 0, limit: Int = 20): NetworkResult<List<Product>> {
        return try {
            // getProducts() should return ProductResponse, not List<Product>
            val response: ProductResponse = RetrofitClient.api.getProducts(offset, limit)
            // unwrap products list
            NetworkResult.Success(response.products)
        } catch (e: Exception) {
            NetworkResult.Error(e.message ?: "Unknown error")
        }
    }
}
