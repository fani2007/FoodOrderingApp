package com.example.foodordering.model

/**
 * Data class representing a food menu item.
 *
 * @param id unique identifier for the item
 * @param name name of the food
 * @param price price per unit (in IDR)
 * @param description short description of the food
 * @param emoji emoji used as visual representation (since no images/database)
 */
data class FoodItem(
    val id: Int,
    val name: String,
    val price: Int,
    val description: String,
    val emoji: String
)

/**
 * Hardcoded sample menu data (in-memory, no database).
 */
val sampleMenu = listOf(
    FoodItem(
        id = 1,
        name = "Nasi Goreng Spesial",
        price = 25000,
        description = "Nasi goreng dengan telur, ayam, dan kerupuk khas Indonesia.",
        emoji = "\uD83C\uDF5B" // 🍛
    ),
    FoodItem(
        id = 2,
        name = "Mie Ayam Bakso",
        price = 20000,
        description = "Mie ayam dengan tambahan bakso sapi dan pangsit goreng.",
        emoji = "\uD83C\uDF5C" // 🍜
    ),
    FoodItem(
        id = 3,
        name = "Ayam Geprek Sambal",
        price = 22000,
        description = "Ayam crispy yang digeprek dengan sambal bawang pedas.",
        emoji = "\uD83C\uDF57" // 🍗
    ),
    FoodItem(
        id = 4,
        name = "Sate Ayam Madura",
        price = 28000,
        description = "10 tusuk sate ayam dengan bumbu kacang dan lontong.",
        emoji = "\uD83C\uDF62" // 🍢
    ),
    FoodItem(
        id = 5,
        name = "Gado-Gado",
        price = 18000,
        description = "Salad sayuran khas Indonesia dengan saus kacang.",
        emoji = "\uD83E\uDD57" // 🥗
    ),
    FoodItem(
        id = 6,
        name = "Soto Ayam",
        price = 19000,
        description = "Soto ayam kuning hangat dengan suwiran ayam dan telur.",
        emoji = "\uD83C\uDF72" // 🍲
    ),
    FoodItem(
        id = 7,
        name = "Bakso Urat",
        price = 17000,
        description = "Bakso sapi urat dengan kuah kaldu gurih dan mie.",
        emoji = "\uD83C\uDF5C" // 🍜
    ),
    FoodItem(
        id = 8,
        name = "Es Teh Manis",
        price = 5000,
        description = "Minuman teh manis dingin, cocok untuk menemani makan.",
        emoji = "\uD83E\uDD64" // 🥤
    )
)
