package com.nelson.stockstar.core.navigation

/**
 * Defines how a navigation should be performed.
 */
sealed interface NavStrategy {
    /**
     * Push the route onto the current Compose stack.
     */
    data object Stack : NavStrategy

    /**
     * Start a new Activity for the route.
     */
    data object NewActivity : NavStrategy
}
