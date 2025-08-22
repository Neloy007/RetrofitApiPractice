package com.example.neloy_03_rest01.network

import com.example.neloy_03_rest01.model.Product
import com.example.neloy_03_rest01.model.ProductResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    // GET /products?offset=0&limit=20
    @GET("products")
    suspend fun getProducts(
        @Query("offset") offset: Int = 0,
        @Query("limit") limit: Int = 20
    ): ProductResponse
}
