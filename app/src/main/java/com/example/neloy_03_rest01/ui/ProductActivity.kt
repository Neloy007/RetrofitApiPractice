package com.example.neloy_03_rest01.ui

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.neloy_03_rest01.ui.adapter.ProductAdapter
import com.example.neloy_03_rest01.databinding.ActivityProductBinding
import com.example.neloy_03_rest01.utils.ConnectionLiveData
import com.example.neloy_03_rest01.utils.NetworkResult
import com.example.neloy_03_rest01.ui.viewmodel.ProductViewModel

class ProductActivity : AppCompatActivity() {

    private lateinit var binding: ActivityProductBinding
    private lateinit var adapter: ProductAdapter
    private val viewModel: ProductViewModel by viewModels()
    private lateinit var connectionLiveData: ConnectionLiveData

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityProductBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // RecyclerView setup
        adapter = ProductAdapter(emptyList())
        binding.rvProducts.layoutManager = LinearLayoutManager(this)
        binding.rvProducts.adapter = adapter

        // Observe products
        viewModel.products.observe(this) { result: NetworkResult<List<com.example.neloy_03_rest01.model.Product>> ->
            when (result) {
                is NetworkResult.Loading -> {
                    binding.progressBar.visibility = View.VISIBLE
                    binding.rvProducts.visibility = View.GONE
                    binding.errorGroup.visibility = View.GONE
                }
                is NetworkResult.Success -> {
                    binding.progressBar.visibility = View.GONE
                    binding.rvProducts.visibility = View.VISIBLE
                    binding.errorGroup.visibility = View.GONE
                    adapter.updateData(result.data ?: emptyList())
                }
                is NetworkResult.Error -> {
                    binding.progressBar.visibility = View.GONE
                    binding.rvProducts.visibility = View.GONE
                    binding.errorGroup.visibility = View.VISIBLE
                    Toast.makeText(this, "Error: ${result.message}", Toast.LENGTH_SHORT).show()
                }
            }
        }

        // Network connectivity monitoring
        connectionLiveData = ConnectionLiveData(this)
        connectionLiveData.observe(this) { isConnected ->
            binding.tvNoConnection.visibility = if (isConnected) View.GONE else View.VISIBLE
        }

        // Trigger initial load
        viewModel.loadProducts()

        // Retry button in error layout
        binding.btnRetry.setOnClickListener {
            viewModel.loadProducts()
        }

        // Swipe to refresh
        binding.swipeRefresh.setOnRefreshListener {
            viewModel.loadProducts()
            binding.swipeRefresh.isRefreshing = false
        }
    }
}
