package powersync.sta.my.id

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import powersync.sta.my.id.ui.components.BottomNavigationBar
import powersync.sta.my.id.ui.navigation.Screen
import powersync.sta.my.id.ui.screens.SplashScreen
import powersync.sta.my.id.ui.screens.auth.ActivationScreen
import powersync.sta.my.id.ui.screens.auth.ForgotPasswordScreen
import powersync.sta.my.id.ui.screens.auth.LoginScreen
import powersync.sta.my.id.ui.screens.auth.RegisterScreen
import powersync.sta.my.id.ui.screens.dashboard.DashboardScreen
import powersync.sta.my.id.ui.screens.device.AddDeviceScreen
import powersync.sta.my.id.ui.screens.device.DeviceDetailScreen
import powersync.sta.my.id.ui.screens.profile.ProfileScreen
import powersync.sta.my.id.ui.screens.profile.UpdatePasswordScreen
import powersync.sta.my.id.ui.screens.profile.UpdateProfileScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // Memanggil tema yang didefinisikan di bawah
            PowerSyncTheme {
                PowerSyncApp()
            }
        }
    }
}

@Composable
fun PowerSyncApp() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    Scaffold(
        bottomBar = {
            if (currentRoute == Screen.Dashboard.route || currentRoute == Screen.Profile.route) {
                BottomNavigationBar(navController, currentRoute)
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Splash.route,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Screen.Splash.route) { SplashScreen(navController) }
            composable(Screen.Login.route) { LoginScreen(navController) }
            composable(Screen.Register.route) { RegisterScreen(navController) }
            composable(Screen.ForgotPassword.route) { ForgotPasswordScreen(navController) }
            composable(Screen.Activation.route) { ActivationScreen(navController) }
            composable(Screen.Dashboard.route) { DashboardScreen(navController) }
            composable(Screen.AddDevice.route) { AddDeviceScreen(navController) }
            composable(Screen.DeviceDetail.route) { backStackEntry ->
                val deviceId = backStackEntry.arguments?.getString("deviceId")
                DeviceDetailScreen(navController, deviceId)
            }
            composable(Screen.Profile.route) { ProfileScreen(navController) }
            composable(Screen.UpdateProfile.route) { UpdateProfileScreen(navController) }
            composable(Screen.UpdatePassword.route) { UpdatePasswordScreen(navController) }
        }
    }
}

// --- DEFINISI TEMA LOKAL (Tambahkan ini untuk menghilangkan error PowerSyncTheme) ---

val PrimaryColor = Color(0xFF0066FF)
val SecondaryColor = Color(0xFF00E5FF)
val BackgroundColor = Color(0xFFF5F7FA)
val SurfaceColor = Color.White
val OnSurfaceColor = Color(0xFF1E293B)
val PrimaryVariant = Color(0xFF363A41)

@Composable
fun PowerSyncTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = PrimaryColor,
            secondary = SecondaryColor,
            background = BackgroundColor,
            surface = SurfaceColor,
            onSurface = OnSurfaceColor
        ),
        content = content
    )
}