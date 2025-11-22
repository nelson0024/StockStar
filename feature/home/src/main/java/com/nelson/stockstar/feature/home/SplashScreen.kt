package com.nelson.stockstar.feature.home

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import com.nelson.stockstar.core.navigation.Destination
import com.nelson.stockstar.core.navigation.NavStrategy
import com.nelson.stockstar.core.navigation.StockStarNavigator
import kotlinx.coroutines.delay

import com.nelson.stockstar.core.navigation.LocalNavigator

@Destination(SplashRoute::class)
@Composable
fun SplashScreen() {
    val navigator = LocalNavigator.current
    Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        Text("StockStar Splash")
    }

    LaunchedEffect(Unit) {
        delay(2000)
        // Replace splash with home
        navigator.replace(HomeRoute)
    }
}
