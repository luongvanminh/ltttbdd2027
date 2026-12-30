package com.minhlv.productapp

interface ProductRepository {
    suspend fun load(): Result<List<Product>>
    suspend fun create(body: ProductBody): Result<Product>
    suspend fun update(id: String, body: ProductBody): Result<Product>
    suspend fun delete(id: String): Result<Unit>
}

class MockApiRepository(
    private val api: ProductApi = Network.mockApi
) : ProductRepository {
    override suspend fun load() = safeCall { api.getProducts() }
    override suspend fun create(body: ProductBody) = safeCall { api.create(body) }
    override suspend fun update(id: String, body: ProductBody) = safeCall { api.update(id, body) }
    override suspend fun delete(id: String) = safeCall { api.delete(id); Unit }
}

class DummyJsonRepository(
    private val api: DummyApi = Network.dummyApi
) : ProductRepository {
    override suspend fun load() =
        safeCall { api.getProducts(limit = 30, skip = 0).products.map { it.toProduct() } }

    // DummyJSON lần nào cũng trả về id 195, nên đặt id tạm để không bị trùng
    override suspend fun create(body: ProductBody) =
        safeCall { api.add(body.toDummy()).toProduct().copy(id = "tam-${System.nanoTime()}") }

    override suspend fun update(id: String, body: ProductBody) =
        safeCall { api.update(id, body.toDummy()).toProduct() }

    override suspend fun delete(id: String) =
        safeCall { api.delete(id); Unit }
}
