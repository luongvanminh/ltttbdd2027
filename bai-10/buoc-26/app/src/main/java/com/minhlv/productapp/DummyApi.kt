package com.minhlv.productapp

import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Path
import retrofit2.http.Query

interface DummyApi {
    @GET("products")
    suspend fun getProducts(@Query("limit") limit: Int, @Query("skip") skip: Int): DummyList

    @GET("products/search")
    suspend fun search(@Query("q") q: String): DummyList

    @POST("products/add")
    suspend fun add(@Body body: DummyBody): DummyProduct

    @PUT("products/{id}")
    suspend fun update(@Path("id") id: String, @Body body: DummyBody): DummyProduct

    @DELETE("products/{id}")
    suspend fun delete(@Path("id") id: String): DummyProduct
}
