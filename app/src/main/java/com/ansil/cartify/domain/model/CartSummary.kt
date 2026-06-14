package com.ansil.cartify.domain.model

data class CartSummary(

    val subtotal: Double = 0.0,

    val tax: Double = 0.0,

    val total: Double = 0.0
)