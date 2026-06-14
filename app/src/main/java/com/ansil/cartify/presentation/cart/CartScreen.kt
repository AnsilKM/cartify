package com.ansil.cartify.presentation.cart

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.ansil.cartify.domain.model.CartItem
import com.ansil.cartify.domain.model.CartSummary
import com.ansil.cartify.presentation.cart.components.CartItemCard
import com.ansil.cartify.presentation.cart.components.SummaryCard
import com.ansil.cartify.presentation.common.*
import com.ansil.cartify.ui.theme.CartifyTheme

@Composable
fun CartScreen(
    viewModel: CartViewModel,
    onBackClick: () -> Unit,
    onStartShopping: () -> Unit
) {
    val state by viewModel.uiState.collectAsState()
    CartScreenContent(
        state = state,
        onEvent = { viewModel.onEvent(it) },
        onBackClick = onBackClick,
        onStartShopping = onStartShopping
    )
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CartScreenContent(
    state: CartUiState,
    onEvent: (CartEvent) -> Unit,
    onBackClick: () -> Unit,
    onStartShopping: () -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Your Cart",
                        fontWeight = FontWeight.Bold,
                        style = MaterialTheme.typography.titleLarge
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background,
                    titleContentColor = MaterialTheme.colorScheme.onBackground,
                    navigationIconContentColor = MaterialTheme.colorScheme.onBackground
                )
            )
        },
        containerColor = MaterialTheme.colorScheme.background,
        bottomBar = {
            if (state.cartItems.isNotEmpty()) {
                SummaryCard(
                    summary = state.summary
                )
            }
        }
    ) { padding ->
        if (state.cartItems.isEmpty()) {
            EmptyCartView(
                onStartShopping = onStartShopping
            )
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                items(
                    state.cartItems,
                    key = { it.itemId }
                ) { item ->
                    CartItemCard(
                        item = item,
                        onIncrease = {
                            onEvent(CartEvent.IncreaseQuantity(item.itemId))
                        },
                        onDecrease = {
                            onEvent(CartEvent.DecreaseQuantity(item.itemId))
                        }
                    )
                }
            }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
private fun CartScreenPreview() {
    CartifyTheme {
        CartScreenContent(
            state = CartUiState(
                cartItems = listOf(
                    CartItem("ITEM1", "Item 1", 30.0, 10.0, 1),
                    CartItem("ITEM2", "Item 2", 34.23, 8.5, 2)
                ),
                summary = CartSummary(
                    subtotal = 98.46,
                    tax = 8.82,
                    total = 107.28
                )
            ),
            onEvent = {},
            onBackClick = {},
            onStartShopping = {}
        )
    }
}