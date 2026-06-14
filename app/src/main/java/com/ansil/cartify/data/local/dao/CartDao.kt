package com.ansil.cartify.data.local.dao

import androidx.room.*
import com.ansil.cartify.data.local.entity.CartEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CartDao {

    @Query("SELECT * FROM cart_items")
    fun getCartItems(): Flow<List<CartEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCartItem(
        cartItem: CartEntity
    )

    @Update
    suspend fun updateCartItem(
        cartItem: CartEntity
    )

    @Delete
    suspend fun deleteCartItem(
        cartItem: CartEntity
    )

    @Query(
        "SELECT * FROM cart_items WHERE itemId = :itemId"
    )
    suspend fun getCartItemById(
        itemId: String
    ): CartEntity?
}