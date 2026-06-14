package com.ansil.cartify.domain.usecase

import com.ansil.cartify.domain.repository.ProductRepository
import javax.inject.Inject

class IncreaseQuantityUseCase @Inject constructor(
    private val repository: ProductRepository
) {

    suspend operator fun invoke(
        itemId: String
    ) {

        repository.increaseQuantity(itemId)
    }
}