package com.example.apilojavirtual.data.remote

import com.example.apilojavirtual.domain.model.Product
import com.example.apilojavirtual.domain.repository.ProductRepository

class  ProductRepositoryImp(
    private  val api : DummyJsonAPI
): ProductRepository{
    override suspend fun getProducts(): Result<List<Product>> {
        return try {
            val response = api.getProducts()
            Result.success(response.products)
        }catch (e: Exception){
            Result.failure(e)
        }
    }

    override suspend fun getProductById(id: Int): Result<Product> {
        return try {
            val product = api.getProductById(id)
            Result.success(product)
        } catch (e: Exception) {
            Result.failure(e)
        }


    }
}

