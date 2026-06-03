package com.example.apilojavirtual.ui.lista_detail_produto

import android.os.Bundle
import android.view.View
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.bumptech.glide.Glide
import com.example.apilojavirtual.R
import com.example.apilojavirtual.data.remote.DummyJsonAPI
import com.example.apilojavirtual.data.remote.ProductRepositoryImp
import com.example.apilojavirtual.databinding.FragmentProductDetailBinding
import com.example.apilojavirtual.domain.model.Product
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory


class ProductDetailFragment : Fragment(R.layout.fragment_product_detail) {
    private  var _binding: FragmentProductDetailBinding? = null
    private val binding get() = _binding!!

    private val productId : Int by lazy {
        arguments?.getInt("productId") ?: -1
    }
    //Utilizar injeção manual
    private val viewModel:ProductDetailViewModel by lazy {
        val api = Retrofit.Builder()
            .baseUrl("https://dummyjson.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(DummyJsonAPI::class.java)
        val repository = ProductRepositoryImp(api)
        ProductDetailViewModel(repository)
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentProductDetailBinding.bind(view)

        viewModel.carregarProduct(productId)
        observeState()
    }

    private fun observeState() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED){
             viewModel.uiState.collect { state ->
                 render(state)
             }
            }
        }
    }

    private fun render(state: ProductDetailState) {
        binding.progressLoading.isVisible = state.isLoading
        state.product?.let { product ->
            displayProduct(product)
        }
    }

    private fun displayProduct(product: Product) {
        binding.textTitulo.text = product.title
        binding.textPreco.text = "$ ${product.price}"
        binding.textDescription.text = product.description

        Glide.with(this)
            .load(product.thumbnail)
            .into(binding.imageProduto)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }


}