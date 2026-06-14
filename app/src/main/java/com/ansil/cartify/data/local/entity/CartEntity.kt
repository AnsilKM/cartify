package com.ansil.cartify.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cart_items")
data class CartEntity(

    @PrimaryKey
    val itemId: String,

    val itemName: String,

    val sellingPrice: Double,

    val taxPercentage: Double,

    val quantity: Int
)