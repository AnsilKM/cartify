package com.ansil.cartify.domain.repository

import com.ansil.cartify.domain.model.CartItem
import com.ansil.cartify.domain.model.Product
import kotlinx.coroutines.flow.Flow

interface ProductRepository {

    suspend fun getProducts(): List<Product>

    fun getCartItems(): Flow<List<CartItem>>

    suspend fun addToCart(
        product: Product
    )

    suspend fun increaseQuantity(
        itemId: String
    )

    suspend fun decreaseQuantity(
        itemId: String
    )
}