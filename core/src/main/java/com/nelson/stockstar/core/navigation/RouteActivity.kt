package com.nelson.stockstar.core.navigation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.nelson.stockstar.core.navigation.LocalNavigator
import com.nelson.stockstar.core.navigation.NavStrategy
import com.nelson.stockstar.core.navigation.Route
import com.nelson.stockstar.core.navigation.StockStarNavHost
import com.nelson.stockstar.core.navigation.StockStarNavigator
import com.nelson.stockstar.core.extensions.getParcelableExtraCompat

class RouteActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val route = intent.getParcelableExtraCompat<Route>("route")

        if (route == null) {
            finish()
            return
        }

        setContent {
            val navigator = remember { StockStarNavigator(applicationContext) }

            var isInitialized by remember { mutableStateOf(false) }

            LaunchedEffect(Unit) {
                if (navigator.stack.isEmpty()) {
                    navigator.navigate(route, NavStrategy.Stack)
                    isInitialized = true
                }
            }

            LaunchedEffect(navigator.stack.size) {
                if (isInitialized && navigator.stack.isEmpty()) {
                    finish()
                }
            }

            CompositionLocalProvider(LocalNavigator provides navigator) {
                StockStarNavHost(navigator)
            }
        }
    }
}
