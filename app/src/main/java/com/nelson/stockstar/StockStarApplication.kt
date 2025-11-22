package com.nelson.stockstar

import android.app.Application
import com.nelson.stockstar.core.navigation.RouteModule
import java.util.ServiceLoader

class StockStarApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        
        // Discover and register routes
        val loader = ServiceLoader.load(RouteModule::class.java)
        loader.forEach { module ->
            module.register()
        }
    }
}
