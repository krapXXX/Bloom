package dev.arina.bloom.model

data class CartItem(
    val bouquet: Bouquet,
    val quantity: Int = 1
) {
    val totalPrice: Int
        get() = bouquet.price * quantity
}