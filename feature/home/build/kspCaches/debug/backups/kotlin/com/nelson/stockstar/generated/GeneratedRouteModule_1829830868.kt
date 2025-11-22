package com.nelson.stockstar.generated

import com.nelson.stockstar.core.navigation.RouteModule
import com.nelson.stockstar.core.navigation.RouteRegistry
import com.nelson.stockstar.feature.home.HomeRoute
import com.nelson.stockstar.feature.home.HomeScreen
import com.nelson.stockstar.feature.home.SplashRoute
import com.nelson.stockstar.feature.home.SplashScreen

public class GeneratedRouteModule_1829830868 : RouteModule {
  override fun register() {
    val registry = RouteRegistry
    registry.register(HomeRoute::class) { route ->
      HomeScreen()
    }
    registry.register(SplashRoute::class) { route ->
      SplashScreen()
    }
  }
}
