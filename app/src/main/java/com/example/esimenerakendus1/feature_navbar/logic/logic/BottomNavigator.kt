package com.example.esimenerakendus1.feature_navbar.logic.logic

import androidx.navigation.NavHostController
import com.example.esimenerakendus1.navigation.AppDestinations

class BottomBarNavigator(
    private val navController: NavHostController
) {
    fun goHome() {
        navController.navigate(AppDestinations.HOME) {
            launchSingleTop = true
        }
    }
    fun goCreate() {
        navController.navigate(AppDestinations.CREATE) {
            launchSingleTop = true
        }
    }
    fun goProfile() {
        navController.navigate(AppDestinations.PROFILE) {
            launchSingleTop = true
        }
    }
}