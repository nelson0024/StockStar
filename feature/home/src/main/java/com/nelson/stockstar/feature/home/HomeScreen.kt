package com.nelson.stockstar.feature.home

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.nelson.stockstar.core.navigation.Destination
import com.nelson.stockstar.core.navigation.NavStrategy
import com.nelson.stockstar.core.navigation.StockStarNavigator
import com.nelson.stockstar.feature.stock.StockListRoute

import com.nelson.stockstar.core.navigation.LocalNavigator

@Destination(HomeRoute::class)
@Composable
fun HomeScreen() {
    val navigator = LocalNavigator.current
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Home Screen")
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = { navigator.navigate(StockListRoute, NavStrategy.Stack) }) {
            Text("Go to Stocks")
        }
    }
}
