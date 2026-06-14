package com.ansil.cartify.domain.usecase

import com.ansil.cartify.domain.repository.ProductRepository
import javax.inject.Inject

class GetCartItemsUseCase @Inject constructor(
    private val repository: ProductRepository
) {

    operator fun invoke() =
        repository.getCartItems()
}