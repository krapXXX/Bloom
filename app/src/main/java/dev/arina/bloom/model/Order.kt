package dev.arina.bloom.model

import java.util.UUID

data class Order(
    val customerName: String,
    val phone: String,
    val address: String,
    val deliveryMethod: String,
    val paymentMethod: String,
    val comment: String,
    val items: List<CartItem>,
    val deliveryPrice: Int,

    val id: String = UUID.randomUUID()
        .toString()
        .take(8)
        .uppercase()
) {

    val subtotal: Int
        get() = items.sumOf {
            it.totalPrice
        }

    val totalPrice: Int
        get() = subtotal + deliveryPrice

    val totalQuantity: Int
        get() = items.sumOf {
            it.quantity
        }
}