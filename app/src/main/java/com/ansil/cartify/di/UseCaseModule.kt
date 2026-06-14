package com.ansil.cartify.di

import com.ansil.cartify.domain.repository.ProductRepository
import com.ansil.cartify.domain.usecase.*
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {

    @Provides
    fun provideCartUseCases(
        repository: ProductRepository
    ): CartUseCases {

        return CartUseCases(
            getProducts = GetProductsUseCase(repository),
            getCartItems = GetCartItemsUseCase(repository),
            addToCart = AddToCartUseCase(repository),
            increaseQuantity =
                IncreaseQuantityUseCase(repository),
            decreaseQuantity =
                DecreaseQuantityUseCase(repository),
            calculateCartSummary =
                CalculateCartSummaryUseCase()
        )
    }
}