package com.ansil.cartify.data.repository

import com.ansil.cartify.data.local.dao.CartDao
import com.ansil.cartify.data.local.entity.CartEntity
import com.ansil.cartify.data.mapper.toDomain
import com.ansil.cartify.data.remote.api.ProductApi
import com.ansil.cartify.domain.model.CartItem
import com.ansil.cartify.domain.model.Product
import com.ansil.cartify.domain.repository.ProductRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class ProductRepositoryImpl @Inject constructor(
    private val api: ProductApi,
    private val cartDao: CartDao
) : ProductRepository {

    override suspend fun getProducts(): List<Product> {

        return api.getProducts()
            .map { it.toDomain() }
    }

    override fun getCartItems(): Flow<List<CartItem>> {

        return cartDao.getCartItems()
            .map { entities ->
                entities.map { it.toDomain() }
            }
    }

    override suspend fun addToCart(
        product: Product
    ) {

        val existing =
            cartDao.getCartItemById(product.itemId)

        if (existing != null) {

            cartDao.updateCartItem(
                existing.copy(
                    quantity = existing.quantity + 1
                )
            )

        } else {

            cartDao.insertCartItem(
                CartEntity(
                    itemId = product.itemId,
                    itemName = product.itemName,
                    sellingPrice = product.sellingPrice,
                    taxPercentage = product.taxPercentage,
                    quantity = 1
                )
            )
        }
    }

    override suspend fun increaseQuantity(
        itemId: String
    ) {

        val item =
            cartDao.getCartItemById(itemId)
                ?: return

        cartDao.updateCartItem(
            item.copy(
                quantity = item.quantity + 1
            )
        )
    }

    override suspend fun decreaseQuantity(
        itemId: String
    ) {

        val item =
            cartDao.getCartItemById(itemId)
                ?: return

        if (item.quantity > 1) {

            cartDao.updateCartItem(
                item.copy(
                    quantity = item.quantity - 1
                )
            )

        } else {

            cartDao.deleteCartItem(item)
        }
    }
}