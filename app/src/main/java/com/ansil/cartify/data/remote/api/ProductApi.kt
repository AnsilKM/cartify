package com.ansil.cartify.data.remote.api

import com.ansil.cartify.data.remote.dto.ProductDto
import retrofit2.http.GET

interface ProductApi {

    @GET(".")
    suspend fun getProducts(): List<ProductDto>
}