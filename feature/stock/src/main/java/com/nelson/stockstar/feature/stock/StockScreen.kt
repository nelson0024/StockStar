package com.nelson.stockstar.feature.stock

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

import com.nelson.stockstar.core.navigation.LocalNavigator

@Destination(StockListRoute::class)
@Composable
fun StockListScreen() {
    val navigator = LocalNavigator.current
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Stock List")
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = { navigator.navigate(StockDetailRoute("AAPL"), NavStrategy.Stack) }) {
            Text("Go to AAPL (Stack)")
        }
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = { navigator.navigate(StockDetailRoute("GOOG"), NavStrategy.NewActivity) }) {
            Text("Go to GOOG (New Activity)")
        }
    }
}

@Destination(StockDetailRoute::class)
@Composable
fun StockDetailScreen(route: StockDetailRoute) {
    val navigator = LocalNavigator.current
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text("Stock Detail: ${route.symbol}")
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = { navigator.pop() }) {
            Text("Back")
        }
        Spacer(modifier = Modifier.height(8.dp))
        Button(onClick = { navigator.navigate(StockDetailRoute("MSFT"), NavStrategy.Stack) }) {
            Text("Push MSFT (Stack)")
        }
    }
}
