package com.ansil.cartify.domain.usecase

data class CartUseCases(

    val getProducts: GetProductsUseCase,

    val getCartItems: GetCartItemsUseCase,

    val addToCart: AddToCartUseCase,

    val increaseQuantity: IncreaseQuantityUseCase,

    val decreaseQuantity: DecreaseQuantityUseCase,

    val calculateCartSummary:
    CalculateCartSummaryUseCase
)