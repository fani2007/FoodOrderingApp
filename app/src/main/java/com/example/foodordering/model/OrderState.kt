package com.example.foodordering.model

import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember

/**
 * Represents an order entry for a particular food item.
 * The `quantity` field is part of the data class so changes propagate
 * through mutableStateListOf when the entry is replaced.
 */
data class OrderEntry(
    val item: FoodItem,
    val quantity: Int
)

/**
 * Holds the user's current order state in-memory using mutableStateListOf.
 *
 * State hoisting principle: this class is created at the NavHost level and
 * passed down to screens. Screens never own the state — they only read it
 * and invoke callbacks that mutate it through this class.
 */
class OrderState(initial: List<FoodItem>) {

    // mutableStateListOf -> Compose-aware list. Any add/remove/replace
    // triggers recomposition of consumers automatically.
    val orders = mutableStateListOf<OrderEntry>().apply {
        addAll(initial.map { OrderEntry(it, 0) })
    }

    /** Returns the current quantity for the given itemId. */
    fun quantityOf(itemId: Int): Int =
        orders.firstOrNull { it.item.id == itemId }?.quantity ?: 0

    /** Returns the OrderEntry for a given itemId or null. */
    fun entryOf(itemId: Int): OrderEntry? =
        orders.firstOrNull { it.item.id == itemId }

    /** Increment the quantity by 1. */
    fun increment(itemId: Int) {
        val index = orders.indexOfFirst { it.item.id == itemId }
        if (index >= 0) {
            val current = orders[index]
            orders[index] = current.copy(quantity = current.quantity + 1)
        }
    }

    /** Decrement the quantity by 1. Quantity is never allowed to go below 0. */
    fun decrement(itemId: Int) {
        val index = orders.indexOfFirst { it.item.id == itemId }
        if (index >= 0) {
            val current = orders[index]
            if (current.quantity > 0) {
                orders[index] = current.copy(quantity = current.quantity - 1)
            }
        }
    }

    /** Reset all quantities back to 0. */
    fun clear() {
        for (i in orders.indices) {
            orders[i] = orders[i].copy(quantity = 0)
        }
    }

    /** Total number of items currently in the order. */
    val totalItems: Int
        get() = orders.sumOf { it.quantity }

    /** Total price of the order. */
    val totalPrice: Int
        get() = orders.sumOf { it.item.price * it.quantity }

    /** True if no item has been ordered yet. */
    val isEmpty: Boolean
        get() = totalItems == 0
}

/**
 * Composable helper that returns a remembered OrderState seeded with [menu].
 */
@Composable
fun rememberOrderState(menu: List<FoodItem>): OrderState =
    remember { OrderState(menu) }
