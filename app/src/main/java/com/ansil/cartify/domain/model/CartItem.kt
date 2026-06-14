package com.ansil.cartify.domain.model

data class CartItem(

    val itemId: String,

    val itemName: String,

    val sellingPrice: Double,

    val taxPercentage: Double,

    val quantity: Int
)