package com.example.apilojavirtual.ui.lista_produto

import com.example.apilojavirtual.domain.model.Product

data class ProductListState(
    val isLoading: Boolean = false,
    val products: List<Product> = emptyList(),
    val errorMessage: String? = null
)
