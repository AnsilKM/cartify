package com.ansil.cartify.data.remote.dto

data class ProductDto(
    val itemID: String,
    val itemName: String,
    val sellingPrice: Double,
    val taxPercentage: Double
)