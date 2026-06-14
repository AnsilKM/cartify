package com.ansil.cartify.presentation.cart

import com.ansil.cartify.domain.model.CartItem
import com.ansil.cartify.domain.model.CartSummary

data class CartUiState(

    val cartItems: List<CartItem> = emptyList(),

    val summary: CartSummary =
        CartSummary(),

    val isLoading: Boolean = false
)