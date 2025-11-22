package com.nelson.stockstar.feature.stock

import com.nelson.stockstar.core.navigation.Route
import kotlinx.parcelize.Parcelize

@Parcelize
data object StockListRoute : Route

@Parcelize
data class StockDetailRoute(val symbol: String) : Route
