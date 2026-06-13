package com.akshata.oorido.data.model

data class Country(
    val id: Int,
    val name: String,
    val flagEmoji: String,
    val category: CountryCategory
)

enum class CountryCategory {
    HOME,
    FREQUENTLY_USED,
    REST_OF_WORLD
}
