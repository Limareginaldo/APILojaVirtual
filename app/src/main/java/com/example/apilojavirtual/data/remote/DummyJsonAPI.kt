package com.example.apilojavirtual.data.remote

import com.example.apilojavirtual.domain.model.Product
import com.example.apilojavirtual.domain.model.ProductResponse
import retrofit2.http.GET
import retrofit2.http.Path

interface DummyJsonAPI {
    @GET("products")
    suspend fun getProducts(): ProductResponse

    @GET("products/{id}")
    suspend fun  getProductById(
        @Path("id")id: Int
    ): Product
}