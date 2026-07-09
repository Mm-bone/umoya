package com.example.umoya.navigate

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.umoya.screens.onboarding.OnboardingScreen
import com.example.umoya.screens.splashscreen.SplashScreen
import com.example.umoya.screens.login.LoginScreen
import com.example.umoya.screens.register.RegisterScreen
import com.example.umoya.screens.dashboard.DashboardScreen
import com.example.umoya.screens.meter.MeterMonitoringScreen
import com.example.umoya.screens.billing.BillingScreen
import com.example.umoya.screens.delivery.DeliveryTrackingScreen

import com.example.umoya.screens.profile.ProfileScreen
import com.example.umoya.screens.notifications.NotificationScreen
import com.example.umoya.screens.history.HistoryScreen
import com.example.umoya.screens.User.UserDashboardScreen
import com.example.umoya.screens.admin.AdminUserManagementScreen
import com.example.umoya.screens.admin.AdminOrderManagementScreen
import com.example.umoya.screens.settings.SettingsScreen

@Composable
fun AppNavHost() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = Routes.Splash.route) {
        composable(Routes.Splash.route) {
            SplashScreen(navController)
        }
        composable(Routes.Onboarding.route) {
            OnboardingScreen(navController)
        }
        composable(Routes.Login.route) {
            LoginScreen(navController)
        }
        composable(Routes.Register.route) {
            RegisterScreen(navController)
        }
        composable(Routes.Dashboard.route) {
            DashboardScreen(navController)
        }
        composable(Routes.UserDashboard.route) {
            UserDashboardScreen(navController)
        }
        composable(Routes.MeterMonitoring.route) {
            MeterMonitoringScreen(navController)
        }
        composable(Routes.Billing.route) {
            BillingScreen(navController)
        }
        composable(Routes.DeliveryTracking.route) {
            DeliveryTrackingScreen(navController)
        }
        composable(Routes.Profile.route) {
            ProfileScreen(navController)
        }
        composable(Routes.Notifications.route) {
            NotificationScreen(navController)
        }
        composable(Routes.History.route) {
            HistoryScreen(navController)
        }
        composable(Routes.AdminUserManagement.route) {
            AdminUserManagementScreen(navController)
        }
        composable(Routes.AdminOrderManagement.route) {
            AdminOrderManagementScreen(navController)
        }
        composable(Routes.Settings.route) {
            SettingsScreen(navController)
        }
    }
}
