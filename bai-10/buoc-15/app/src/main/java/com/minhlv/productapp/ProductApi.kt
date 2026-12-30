package com.minhlv.productapp

import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path

interface ProductApi {
    @GET("products")
    suspend fun getProducts(): List<Product>

    @GET("products/{id}")
    suspend fun getProduct(@Path("id") id: String): Product

    @POST("products")
    suspend fun create(@Body body: ProductBody): Product

    @PUT("products/{id}")
    suspend fun update(@Path("id") id: String, @Body body: ProductBody): Product

    @DELETE("products/{id}")
    suspend fun delete(@Path("id") id: String): Product
}
