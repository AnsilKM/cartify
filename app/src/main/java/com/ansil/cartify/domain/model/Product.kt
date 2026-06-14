package com.ansil.cartify.domain.model

data class Product(

    val itemId: String,

    val itemName: String,

    val sellingPrice: Double,

    val taxPercentage: Double
)