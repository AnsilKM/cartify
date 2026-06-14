package com.ansil.cartify.data.mapper

import com.ansil.cartify.data.local.entity.CartEntity
import com.ansil.cartify.domain.model.CartItem

fun CartEntity.toDomain(): CartItem {

    return CartItem(
        itemId = itemId,
        itemName = itemName,
        sellingPrice = sellingPrice,
        taxPercentage = taxPercentage,
        quantity = quantity
    )
}

fun CartItem.toEntity(): CartEntity {

    return CartEntity(
        itemId = itemId,
        itemName = itemName,
        sellingPrice = sellingPrice,
        taxPercentage = taxPercentage,
        quantity = quantity
    )
}