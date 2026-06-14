package com.ansil.cartify.domain.usecase

import com.ansil.cartify.domain.model.CartItem
import com.ansil.cartify.domain.model.CartSummary
import javax.inject.Inject

class CalculateCartSummaryUseCase @Inject constructor() {

    operator fun invoke(
        cartItems: List<CartItem>
    ): CartSummary {

        val subtotal = cartItems.sumOf {
            it.sellingPrice * it.quantity
        }

        val tax = cartItems.sumOf {

            (it.sellingPrice * it.quantity) *
                    (it.taxPercentage / 100)
        }

        return CartSummary(
            subtotal = subtotal,
            tax = tax,
            total = subtotal + tax
        )
    }
}