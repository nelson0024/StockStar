package com.nelson.stockstar.core.navigation

import androidx.compose.runtime.staticCompositionLocalOf

val LocalNavigator = staticCompositionLocalOf<StockStarNavigator> {
    error("No Navigator provided")
}
