package com.nelson.stockstar.core.navigation

import androidx.compose.runtime.Composable
import kotlin.reflect.KClass

object RouteRegistry {
    private val routes = mutableMapOf<KClass<out Route>, @Composable (Route) -> Unit>()

    fun <T : Route> register(clazz: KClass<T>, content: @Composable (T) -> Unit) {
        routes[clazz] = { route ->
            @Suppress("UNCHECKED_CAST")
            content(route as T)
        }
    }

    @Composable
    fun Content(route: Route) {
        val content = routes[route::class]
        if (content != null) {
            content(route)
        } else {
            // Fallback or error
        }
    }
}
