package com.ansil.cartify.presentation.product

import com.ansil.cartify.domain.model.Product

sealed interface ProductEvent {
    data class AddToCart(val product: Product) : ProductEvent
    data class SearchQueryChanged(val query: String) : ProductEvent
    data class IncreaseQuantity(val itemId: String) : ProductEvent
    data class DecreaseQuantity(val itemId: String) : ProductEvent
    data object Refresh : ProductEvent
}