package com.example.foodordering.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.foodordering.model.rememberOrderState
import com.example.foodordering.model.sampleMenu
import com.example.foodordering.ui.screens.MenuDetailScreen
import com.example.foodordering.ui.screens.MenuListScreen
import com.example.foodordering.ui.screens.OrderSummaryScreen

/**
 * Top-level navigation host.
 *
 * State hoisting: orderState is created HERE (top-level), then passed down
 * to all screens. Mutations done in one screen become visible to the others.
 */
@Composable
fun FoodAppNavHost() {
    val navController = rememberNavController()

    // Hoist OrderState to the highest level — all three screens share it.
    val orderState = rememberOrderState(menu = sampleMenu)

    NavHost(
        navController = navController,
        startDestination = Screen.MenuList.route
    ) {
        composable(Screen.MenuList.route) {
            MenuListScreen(
                orderState = orderState,
                onItemClick = { itemId ->
                    navController.navigate(Screen.MenuDetail.createRoute(itemId))
                },
                onSummaryClick = {
                    navController.navigate(Screen.OrderSummary.route)
                }
            )
        }

        composable(
            route = Screen.MenuDetail.route,
            arguments = listOf(
                navArgument(Screen.MenuDetail.ARG_ITEM_ID) {
                    type = NavType.IntType
                }
            )
        ) { backStackEntry ->
            val itemId = backStackEntry.arguments?.getInt(Screen.MenuDetail.ARG_ITEM_ID) ?: -1
            MenuDetailScreen(
                itemId = itemId,
                orderState = orderState,
                onBack = { navController.popBackStack() },
                onSummaryClick = {
                    navController.navigate(Screen.OrderSummary.route)
                }
            )
        }

        composable(Screen.OrderSummary.route) {
            OrderSummaryScreen(
                orderState = orderState,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
