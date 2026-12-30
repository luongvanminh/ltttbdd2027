package com.minhlv.thuchanhbuoi9.data.model

// Đơn hàng kèm các sản phẩm đã mua
data class OrderWithItems(
    val order: OrderModel,
    val items: List<OrderItemModel>
)

// Kết quả thanh toán thành công
data class CheckoutResult(
    val orderId: Int,
    val soldOut: List<ProductModel>     // sản phẩm vừa được mua hết
)
