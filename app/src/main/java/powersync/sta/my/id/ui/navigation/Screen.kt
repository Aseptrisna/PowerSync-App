package powersync.sta.my.id.ui.navigation

sealed class Screen(val route: String) {
    object Splash : Screen("splash")
    object Login : Screen("login")
    object Register : Screen("register")
    object ForgotPassword : Screen("forgot_password")
    object Activation : Screen("activation")
    object Dashboard : Screen("dashboard")
    object AddDevice : Screen("add_device")
    object DeviceDetail : Screen("device_detail/{deviceId}") {
        fun createRoute(deviceId: String) = "device_detail/$deviceId"
    }
    object Profile : Screen("profile")
    object UpdateProfile : Screen("update_profile")
    object UpdatePassword : Screen("update_password")
}