package com.example.foodordering.navigation

/**
 * Type-safe definition of navigation routes.
 */
sealed class Screen(val route: String) {
    object MenuList : Screen("menu_list")
    object MenuDetail : Screen("menu_detail/{itemId}") {
        const val ARG_ITEM_ID = "itemId"
        fun createRoute(itemId: Int) = "menu_detail/$itemId"
    }
    object OrderSummary : Screen("order_summary")
}
