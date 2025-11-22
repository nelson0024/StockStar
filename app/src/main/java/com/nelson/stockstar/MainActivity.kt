package com.nelson.stockstar

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import com.nelson.stockstar.core.navigation.LocalNavigator
import com.nelson.stockstar.core.navigation.NavStrategy
import com.nelson.stockstar.core.navigation.Route
import com.nelson.stockstar.core.navigation.StockStarNavHost
import com.nelson.stockstar.core.navigation.StockStarNavigator
import com.nelson.stockstar.core.theme.StockStarTheme
import com.nelson.stockstar.core.extensions.getParcelableExtraCompat

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Routes are now registered via StockStarApplication and KSP


        // Get initial route from Intent or default to SplashRoute
        val initialRoute = intent.getParcelableExtraCompat<Route>("route") ?: com.nelson.stockstar.feature.home.SplashRoute

        setContent {
            StockStarTheme {
                val navigator = remember { StockStarNavigator(applicationContext) }
                
                LaunchedEffect(Unit) {
                    if (navigator.stack.isEmpty()) {
                        navigator.navigate(initialRoute, NavStrategy.Stack)
                    }
                }

                CompositionLocalProvider(LocalNavigator provides navigator) {
                    StockStarNavHost(navigator)
                }
            }
        }
    }
}