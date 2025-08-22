package com.example.neloy_03_rest01.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import com.example.neloy_03_rest01.databinding.ItemProductBinding
import com.example.neloy_03_rest01.model.Product

class ProductAdapter(
    private var productList: List<Product>
) : RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    inner class ProductViewHolder(val binding: ItemProductBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val binding = ItemProductBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return ProductViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        val product = productList[position]
        with(holder.binding) {
            tvTitle.text = product.title
            tvDesc.text = product.description
            tvPrice.text = "$${product.price}"
            tvCategory.text = product.category.name

            Glide.with(ivThumb.context)
                .load(product.images.firstOrNull())
                .placeholder(android.R.drawable.ic_menu_report_image)
                .error(android.R.drawable.ic_delete)
                .into(ivThumb)
        }
    }

    override fun getItemCount(): Int = productList.size

    //  Update data and refresh list
    fun updateData(newList: List<Product>) {
        productList = newList
        notifyDataSetChanged()
    }
}
