package com.nelson.stockstar.generated

import com.nelson.stockstar.core.navigation.RouteModule
import com.nelson.stockstar.core.navigation.RouteRegistry
import com.nelson.stockstar.feature.stock.StockDetailRoute
import com.nelson.stockstar.feature.stock.StockDetailScreen
import com.nelson.stockstar.feature.stock.StockListRoute
import com.nelson.stockstar.feature.stock.StockListScreen

public class GeneratedRouteModule_884044493 : RouteModule {
  override fun register() {
    val registry = RouteRegistry
    registry.register(StockListRoute::class) { route ->
      StockListScreen()
    }
    registry.register(StockDetailRoute::class) { route ->
      StockDetailScreen(route as StockDetailRoute)
    }
  }
}
