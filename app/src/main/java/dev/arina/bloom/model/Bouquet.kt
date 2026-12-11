package dev.arina.bloom.model

data class Bouquet(

    val id: Int,

    val name: String,

    val price: Int,

    val description: String,

    val imageUrl: String,

    val category: Int,

    val gallery: List<String> = emptyList(),

    val isPopular: Boolean = false
)