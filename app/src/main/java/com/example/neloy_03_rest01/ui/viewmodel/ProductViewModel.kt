package com.example.neloy_03_rest01.ui.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.neloy_03_rest01.model.Product
import com.example.neloy_03_rest01.utils.NetworkResult
import com.example.neloy_03_rest01.repository.Repository

import kotlinx.coroutines.launch

class ProductViewModel : ViewModel() {

    private val repo = Repository()

    private val _products = MutableLiveData<NetworkResult<List<Product>>>()
    val products: LiveData<NetworkResult<List<Product>>> get() = _products

    fun loadProducts() {
        _products.value = NetworkResult.Loading
        viewModelScope.launch {
            _products.value = repo.fetchProducts()
        }
    }
}
