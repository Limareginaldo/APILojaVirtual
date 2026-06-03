package com.example.apilojavirtual.ui.lista_produto

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.apilojavirtual.domain.repository.ProductRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ProductListViewModel(
    private val repository: ProductRepository
): ViewModel() {
    private val _state: MutableStateFlow<ProductListState> =
        MutableStateFlow(ProductListState())
    val state: StateFlow<ProductListState> = _state.asStateFlow()

    fun buscarProducts(){
        Log.d("ProductListViewModel", "buscarProducts called")
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, errorMessage = null) }

            repository.getProducts()
                .onSuccess { productList ->
                    Log.d("ProductListViewModel", "Success: ${productList.size} products found")
                    _state.update { it.copy(isLoading = false, products = productList) }
                }
                .onFailure { error ->
                    Log.e("ProductListViewModel", "Error fetching products", error)
                    _state.update { it.copy(isLoading = false, errorMessage = error.message ?: "Unknown Error") }
                }
        }
    }
}