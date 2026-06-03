package com.example.apilojavirtual.domain.repository

import com.example.apilojavirtual.domain.model.Product

interface ProductRepository {
    suspend fun getProducts():Result<List<Product>>
    suspend fun getProductById(id: Int): Result<Product>
}