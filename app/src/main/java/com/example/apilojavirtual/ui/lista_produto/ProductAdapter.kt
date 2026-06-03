package com.example.apilojavirtual.ui.lista_produto

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.apilojavirtual.databinding.ItemProductBinding
import com.example.apilojavirtual.domain.model.Product

class ProductAdapter(
    private val onProductClick: (Product) -> Unit
) : androidx.recyclerview.widget.ListAdapter<Product, ProductAdapter.ProductViewHolder>(ChamadaDifProduto()) {
    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): ProductViewHolder {
      val binding = ItemProductBinding.inflate(
          LayoutInflater.
          from(parent
              .context)
          ,parent,false)
        return ProductViewHolder(binding,onProductClick)
    }

    override fun onBindViewHolder(
        holder: ProductViewHolder,
        position: Int
    ) {
   holder.bind(getItem(position))
    }

    class ProductViewHolder(
        private val binding: ItemProductBinding,
        private val onProductClick: (Product) -> Unit
    ): RecyclerView.ViewHolder(binding.root){
        fun bind(product: Product){
            binding.textTitle.text = product.title
            binding.textPrice.text = "$ ${product.price}"
            Glide.with(binding.root.context)
                .load(product.thumbnail)
                .into(binding.imageMiniatura)

            binding.root.setOnClickListener {
                onProductClick(product)
            }
        }
    }

    private class ChamadaDifProduto: DiffUtil.ItemCallback<Product>(){
        override fun areItemsTheSame(
            oldItem: Product,
            newItem: Product
        ): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(
            oldItem: Product,
            newItem: Product
        ): Boolean {
            return oldItem.id == newItem.id
        }

    }
}