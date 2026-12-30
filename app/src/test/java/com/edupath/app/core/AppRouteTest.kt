package com.edupath.app.core

import com.edupath.app.core.navigation.AppRoute
import org.junit.Assert.assertEquals
import org.junit.Test

class AppRouteTest {
    @Test
    fun routesAreUnique() {
        val routes = AppRoute.entries.map { it.route }
        assertEquals(routes.size, routes.toSet().size)
    }
}
