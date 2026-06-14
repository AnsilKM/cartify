package com.ansil.cartify.presentation.common

import androidx.compose.material3.Badge
import androidx.compose.material3.Icon
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Text
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.runtime.Composable

@Composable
fun CartBadge(
    itemCount: Int,
    onClick: () -> Unit
) {

    androidx.compose.material3.IconButton(
        onClick = onClick
    ) {

        BadgedBox(
            badge = {

                if (itemCount > 0) {

                    Badge {

                        Text(
                            text = itemCount.toString()
                        )
                    }
                }
            }
        ) {

            Icon(
                imageVector =
                    Icons.Default.ShoppingCart,
                contentDescription =
                    "Cart"
            )
        }
    }
}