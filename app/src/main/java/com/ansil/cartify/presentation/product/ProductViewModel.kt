package com.ansil.cartify.presentation.product

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ansil.cartify.domain.usecase.CartUseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProductViewModel @Inject constructor(
    private val useCases: CartUseCases
) : ViewModel() {

    private val _uiState = MutableStateFlow(ProductUiState())
    val uiState: StateFlow<ProductUiState> = _uiState.asStateFlow()

    init {
        loadProducts()
        observeCart()
    }

    private fun observeCart() {
        viewModelScope.launch {
            useCases.getCartItems().collect { cartItems ->
                val count = cartItems.sumOf { it.quantity }
                val summary = useCases.calculateCartSummary(cartItems)
                val quantities = cartItems.associate { it.itemId to it.quantity }
                _uiState.value = _uiState.value.copy(
                    cartItemsCount = count,
                    cartSummary = summary,
                    cartQuantities = quantities
                )
            }
        }
    }

    fun onEvent(event: ProductEvent) {
        when(event) {
            is ProductEvent.AddToCart -> {
                viewModelScope.launch {
                    useCases.addToCart(event.product)
                }
            }

            is ProductEvent.IncreaseQuantity -> {
                viewModelScope.launch {
                    useCases.increaseQuantity(event.itemId)
                }
            }

            is ProductEvent.DecreaseQuantity -> {
                viewModelScope.launch {
                    useCases.decreaseQuantity(event.itemId)
                }
            }

            is ProductEvent.SearchQueryChanged -> {
                val query = event.query
                val filtered = if (query.isBlank()) {
                    _uiState.value.products
                } else {
                    _uiState.value.products.filter {
                        it.itemName.contains(query, ignoreCase = true)
                    }
                }
                _uiState.value = _uiState.value.copy(
                    searchQuery = query,
                    filteredProducts = filtered
                )
            }

            ProductEvent.Refresh -> {
                loadProducts()
            }
        }
    }

    private fun loadProducts() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true)
            try {
                val products = useCases.getProducts()
                val query = _uiState.value.searchQuery
                val filtered = if (query.isBlank()) {
                    products
                } else {
                    products.filter {
                        it.itemName.contains(query, ignoreCase = true)
                    }
                }
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    products = products,
                    filteredProducts = filtered,
                    error = null
                )
            } catch (e: Exception) {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = "Check your network connection"
                )
            }
        }
    }
}