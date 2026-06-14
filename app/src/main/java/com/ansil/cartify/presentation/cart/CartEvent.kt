package com.ansil.cartify.presentation.cart

sealed interface CartEvent {

    data class IncreaseQuantity(
        val itemId: String
    ) : CartEvent

    data class DecreaseQuantity(
        val itemId: String
    ) : CartEvent
}