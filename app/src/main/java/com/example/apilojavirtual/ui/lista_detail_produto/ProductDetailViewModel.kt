package com.example.apilojavirtual.ui.lista_detail_produto

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.apilojavirtual.domain.repository.ProductRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class ProductDetailViewModel(
    private val repository: ProductRepository
): ViewModel(){
    private val _uiState: MutableStateFlow<ProductDetailState> = MutableStateFlow(ProductDetailState())
    val uiState : StateFlow<ProductDetailState> = _uiState.asStateFlow()

    fun carregarProduct(productId: Int){
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }
              try {
                  val result = repository.getProductById(productId)
                      result.onSuccess {product ->
                          _uiState.update { it.copy(product = product, isLoading = false) }

                      }.onFailure { error ->
                        _uiState.update { it.copy(errorMessage = error.message, isLoading = false) }
                      }
              }catch (erro: Exception){
                  _uiState.update { it.copy(errorMessage = erro.message, isLoading = false) }

              }

        }
    }
}