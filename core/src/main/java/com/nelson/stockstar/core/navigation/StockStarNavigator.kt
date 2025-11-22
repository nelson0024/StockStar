package com.nelson.stockstar.core.navigation

import android.content.Context
import android.content.Intent
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.SnapshotStateList

class StockStarNavigator(private val applicationContext: Context) {

    private val _stack = mutableStateListOf<Route>()
    val stack: SnapshotStateList<Route> = _stack

    var lastAction by mutableStateOf(NavAction.Push)
        private set

    fun navigate(route: Route, strategy: NavStrategy = NavStrategy.Stack) {
        when (strategy) {
            NavStrategy.Stack -> {
                lastAction = NavAction.Push
                _stack.add(route)
            }
            NavStrategy.NewActivity -> {
                val intent = Intent(applicationContext, RouteActivity::class.java).apply {
                    putExtra("route", route)
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                }
                applicationContext.startActivity(intent)
            }
        }
    }

    fun pop() {
        if (_stack.isNotEmpty()) {
            lastAction = NavAction.Pop
            _stack.removeAt(_stack.lastIndex)
        }
    }

    fun replace(route: Route) {
        if (_stack.isNotEmpty()) {
            _stack.removeAt(_stack.lastIndex)
        }
        lastAction = NavAction.Replace
        _stack.add(route)
    }
}

enum class NavAction {
    Push, Pop, Replace
}
