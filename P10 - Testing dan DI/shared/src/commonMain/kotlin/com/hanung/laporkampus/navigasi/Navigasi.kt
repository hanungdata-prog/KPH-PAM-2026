package com.hanung.laporkampus.navigasi

import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController

fun pindahTab(nav: NavHostController, rute: Any) {
    nav.navigate(rute) {
        popUpTo(nav.graph.findStartDestination().id) {
            saveState = true
        }
        launchSingleTop = true
        restoreState = true
    }
}
