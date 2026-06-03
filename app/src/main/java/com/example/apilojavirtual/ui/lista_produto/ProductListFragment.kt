package com.example.apilojavirtual.ui.lista_produto

import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.core.os.bundleOf
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.example.apilojavirtual.R
import com.example.apilojavirtual.data.remote.DummyJsonAPI
import com.example.apilojavirtual.data.remote.ProductRepositoryImp
import com.example.apilojavirtual.databinding.FragmentProductListBinding
import com.example.apilojavirtual.domain.model.Product
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory


class ProductListFragment : Fragment(R.layout.fragment_product_list) {

    private var _binding : FragmentProductListBinding? = null
    private val binding get() = _binding!!

    private  lateinit var adapter: ProductAdapter

    private val  viewModel: ProductListViewModel by lazy {
     val api = Retrofit.Builder()
         .baseUrl("https://dummyjson.com/")
         .addConverterFactory(GsonConverterFactory.create())
         .build()
         .create(DummyJsonAPI::class.java)
        val repository = ProductRepositoryImp(api)
        ProductListViewModel(repository)

    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        _binding = FragmentProductListBinding.bind(view)

        setupRecyclerView()
        observeState()
        viewModel.buscarProducts()
    }

    private fun observeState() {
      viewLifecycleOwner.lifecycleScope.launch {
          viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED){
              viewModel.state.collect { state ->
                  render(state)
              }
          }
      }
    }

    private fun render(state: ProductListState) {
        Log.d("ProductListFragment", "Rendering state: isLoading=${state.isLoading}, productsSize=${state.products.size}, error=${state.errorMessage}")
        binding.progressLoading.isVisible = state.isLoading
        binding.textError.isVisible = state.errorMessage != null
        binding.textError.text = state.errorMessage
        adapter.submitList(state.products)
    }

    private fun setupRecyclerView() {
       adapter = ProductAdapter{product ->
           navigateToDetail(product)
       }
         binding.recyclerProducts.adapter = adapter
    }

    private fun navigateToDetail(product: Product) {
        val bundle = bundleOf("productId" to product.id)
        findNavController().navigate(R.id.action_productListFragment_to_productDetailFragment, bundle)

    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }


}