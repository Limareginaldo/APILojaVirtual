package com.example.apilojavirtual.ui.lista_detail_produto

import com.example.apilojavirtual.domain.model.Product

data class ProductDetailState(
    val product: Product? = null,
    val isLoading: Boolean = false,
    val errorMessage: String? = null
)
