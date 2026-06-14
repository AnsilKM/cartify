package com.ansil.cartify.data.mapper

import com.ansil.cartify.data.remote.dto.ProductDto
import com.ansil.cartify.domain.model.Product

fun ProductDto.toDomain(): Product {

    return Product(
        itemId = itemID,
        itemName = itemName,
        sellingPrice = sellingPrice,
        taxPercentage = taxPercentage
    )
}