package com.ansil.cartify.presentation.cart

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.ansil.cartify.domain.usecase.CartUseCases
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CartViewModel @Inject constructor(
    private val useCases: CartUseCases
) : ViewModel() {

    private val _uiState =
        MutableStateFlow(CartUiState())

    val uiState: StateFlow<CartUiState> =
        _uiState.asStateFlow()

    init {

        observeCart()
    }

    private fun observeCart() {

        viewModelScope.launch {

            useCases.getCartItems()
                .collect { cartItems ->

                    val summary =
                        useCases.calculateCartSummary(
                            cartItems
                        )

                    _uiState.value =
                        CartUiState(
                            cartItems = cartItems,
                            summary = summary
                        )
                }
        }
    }

    fun onEvent(
        event: CartEvent
    ) {

        when(event) {

            is CartEvent.IncreaseQuantity -> {

                viewModelScope.launch {

                    useCases.increaseQuantity(
                        event.itemId
                    )
                }
            }

            is CartEvent.DecreaseQuantity -> {

                viewModelScope.launch {

                    useCases.decreaseQuantity(
                        event.itemId
                    )
                }
            }
        }
    }
}