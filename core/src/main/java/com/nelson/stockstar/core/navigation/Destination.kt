package com.nelson.stockstar.core.navigation

import kotlin.reflect.KClass

/**
 * Annotation to mark a Composable function as a navigation destination.
 * @param route The Route class associated with this destination.
 */
@Target(AnnotationTarget.FUNCTION)
@Retention(AnnotationRetention.SOURCE)
annotation class Destination(val route: KClass<out Route>)
