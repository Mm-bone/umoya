package com.example.umoya.navigate

sealed class Routes(val route: String) {
    object Splash : Routes("splash")
    object Onboarding : Routes("onboarding")
    object Login : Routes("login")
    object Register : Routes("register")
    object Dashboard : Routes("dashboard")
    object UserDashboard : Routes("user_dashboard")
    object MeterMonitoring : Routes("meter_monitoring")
    object Billing : Routes("billing")
    object DeliveryTracking : Routes("delivery_tracking")
    object Profile : Routes("profile")
    object Notifications : Routes("notifications")
    object History : Routes("history")
    object AdminUserManagement : Routes("admin_user_management")
    object AdminOrderManagement : Routes("admin_order_management")
    object Settings : Routes("settings")
}

const val ROUTE_LOGIN = "login"
const val ROUTE_REGISTER = "register"
const val ROUTE_DASHBOARD = "dashboard"
const val ROUTE_USERDASHBOARD = "user_dashboard"
const val ROUTE_ADMIN_USER_MANAGEMENT = "admin_user_management"
const val ROUTE_SETTINGS = "settings"
