package com.ansil.cartify.domain.usecase

import com.ansil.cartify.domain.model.Product
import com.ansil.cartify.domain.repository.ProductRepository
import javax.inject.Inject

class AddToCartUseCase @Inject constructor(
    private val repository: ProductRepository
) {

    suspend operator fun invoke(
        product: Product
    ) {

        repository.addToCart(product)
    }
}