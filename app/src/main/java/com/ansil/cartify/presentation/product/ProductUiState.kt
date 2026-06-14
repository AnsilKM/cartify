package com.ansil.cartify.presentation.product

import com.ansil.cartify.domain.model.CartSummary
import com.ansil.cartify.domain.model.Product

data class ProductUiState(
    val isLoading: Boolean = false,
    val products: List<Product> = emptyList(),
    val filteredProducts: List<Product> = emptyList(),
    val searchQuery: String = "",
    val error: String? = null,
    val cartItemsCount: Int = 0,
    val cartSummary: CartSummary = CartSummary(),
    val cartQuantities: Map<String, Int> = emptyMap()
)