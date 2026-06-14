package com.ansil.cartify.presentation.navigation

sealed class Screen(
    val route: String
) {

    data object Product :
        Screen("product")

    data object Cart :
        Screen("cart")
}