package com.ansil.cartify.domain.usecase

import com.ansil.cartify.domain.repository.ProductRepository
import javax.inject.Inject

class GetProductsUseCase @Inject constructor(
    private val repository: ProductRepository
) {

    suspend operator fun invoke() =
        repository.getProducts()
}