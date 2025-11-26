package powersync.sta.my.id.ui.screens.auth

import android.widget.Toast
import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.NavGraphBuilder
import androidx.navigation.compose.composable
import androidx.navigation.navigation
import powersync.sta.my.id.PrimaryColor
import powersync.sta.my.id.R // Pastikan import R benar
import powersync.sta.my.id.ui.components.AppTextField
import powersync.sta.my.id.ui.navigation.Screen

// Fungsi untuk animasi masuk elemen UI
@OptIn(ExperimentalAnimationApi::class)
@Composable
fun AnimatedVisibility(
    visible: Boolean,
    delay: Int,
    content: @Composable AnimatedVisibilityScope.() -> Unit
) {
    AnimatedVisibility(
        visible = visible,
        enter = slideInVertically(
            initialOffsetY = { it / 2 },
            animationSpec = tween(durationMillis = 500, delayMillis = delay)
        ) + fadeIn(animationSpec = tween(durationMillis = 500, delayMillis = delay)),
        content = content
    )
}

fun NavGraphBuilder.authNavGraph(navController: NavController) {
    navigation(
        startDestination = Screen.Login.route,
        route = "auth_route" // Nama untuk nested graph ini
    ) {
        composable(Screen.Login.route) { LoginScreen(navController) }
        composable(Screen.Register.route) { RegisterScreen(navController) }
        composable(Screen.ForgotPassword.route) { ForgotPasswordScreen(navController) }
        composable(Screen.Activation.route) { ActivationScreen(navController) }
    }
}

//region Reusable Components (Sama seperti sebelumnya)
@Composable
fun AuthHeader(title: String, subtitle: String) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxWidth()
    ) {
        Text(
            text = title,
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary
        )
        Spacer(modifier = Modifier.height(8.dp))
        Text(
            text = subtitle,
            fontSize = 16.sp,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AuthScaffold(
    navController: NavController,
    content: @Composable (PaddingValues) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Kembali"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
            )
        },
        containerColor = MaterialTheme.colorScheme.surface
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 24.dp),
            contentAlignment = Alignment.Center
        ) {
            content(paddingValues)
        }
    }
}

@Composable
fun OtpTextField(
    modifier: Modifier = Modifier,
    otpText: String,
    otpCount: Int = 6,
    onOtpTextChange: (String) -> Unit
) {
    BasicTextField(
        modifier = modifier,
        value = otpText,
        onValueChange = {
            if (it.length <= otpCount && it.all { c -> c.isDigit() }) {
                onOtpTextChange(it)
            }
        },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword),
        decorationBox = {
            Row(horizontalArrangement = Arrangement.Center) {
                repeat(otpCount) { index ->
                    val char = when {
                        index < otpText.length -> otpText[index].toString()
                        else -> ""
                    }
                    val isFocused = otpText.length == index
                    Box(
                        modifier = Modifier
                            .width(50.dp)
                            .height(50.dp)
                            .padding(horizontal = 4.dp)
                            .border(
                                width = if (isFocused) 2.dp else 1.dp,
                                color = if (isFocused) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant,
                                shape = RoundedCornerShape(8.dp)
                            ),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = char,
                            style = MaterialTheme.typography.headlineMedium,
                            color = MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }
    )
}
//endregion

//region Screens with Animations
@Composable
fun LoginScreen(navController: NavController) {
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var animationStarted by remember { mutableStateOf(false) }

    // Memulai animasi saat komponen pertama kali muncul
    LaunchedEffect(Unit) {
        animationStarted = true
    }

    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.surface) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Spacer(modifier = Modifier.weight(0.2f))

            // Ilustrasi dengan animasi
            AnimatedVisibility(visible = animationStarted, enter = fadeIn(animationSpec = tween(1000))) {
                Image(
                    painter = painterResource(id = R.drawable.logo),
                    contentDescription = "Login Illustration",
                    modifier = Modifier
                        .fillMaxWidth(0.7f)
                        .clip(RoundedCornerShape(16.dp)),
                    contentScale = ContentScale.Fit
                )
            }

            Spacer(modifier = Modifier.weight(0.6f))

            // Header dengan animasi
            AnimatedVisibility(visible = animationStarted, delay = 100) { AuthHeader("Selamat Datang!", "Masuk untuk mengontrol rumah pintar Anda") }

            Spacer(modifier = Modifier.height(32.dp))

            // Input Fields dengan animasi berurutan
            AnimatedVisibility(visible = animationStarted, delay = 200) { AppTextField(email, { email = it }, "Email", Icons.Outlined.Email) }
            Spacer(modifier = Modifier.height(16.dp))
            AnimatedVisibility(visible = animationStarted, delay = 300) {
                AppTextField(
                    value = password,
                    onValueChange = { password = it },
                    label = "Password",
                    icon = Icons.Outlined.Lock,
                    isPassword = true,
                    isPasswordVisible = passwordVisible,
                    onVisibilityChange = { passwordVisible = !passwordVisible }
                )
            }

            // Tombol dengan animasi
            AnimatedVisibility(visible = animationStarted, delay = 400) {
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.End) {
                    TextButton(onClick = { navController.navigate(Screen.ForgotPassword.route) }) { Text("Lupa Password?") }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
            AnimatedVisibility(visible = animationStarted, delay = 500) {
                Button(
                    onClick = { navController.navigate(Screen.Dashboard.route) {
                        // Membersihkan backstack agar tidak bisa kembali ke layar auth
                        popUpTo("auth_route") { inclusive = true }
                    } },
                    modifier = Modifier.fillMaxWidth().height(50.dp), shape = RoundedCornerShape(12.dp)
                ) { Text("Masuk") }
            }

            Spacer(modifier = Modifier.weight(1f))

            // Link ke register dengan animasi
            AnimatedVisibility(visible = animationStarted, delay = 600) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text("Belum punya akun?", color = MaterialTheme.colorScheme.onSurfaceVariant)
                    TextButton(onClick = { navController.navigate(Screen.Register.route) }) { Text("Daftar di sini") }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}


@Composable
fun RegisterScreen(navController: NavController) {
    // State dan animasi bisa ditambahkan di sini juga seperti pada LoginScreen
    var name by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }

    AuthScaffold(navController = navController) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            AuthHeader("Buat Akun Baru", "Mulai perjalanan rumah pintar Anda")
            Spacer(modifier = Modifier.height(32.dp))
            AppTextField(name, { name = it }, "Nama Lengkap", Icons.Outlined.Person)
            Spacer(modifier = Modifier.height(16.dp))
            AppTextField(email, { email = it }, "Email", Icons.Outlined.Email)
            Spacer(modifier = Modifier.height(16.dp))
            AppTextField(password, { password = it }, "Password", Icons.Outlined.Lock, isPassword = true)
            Spacer(modifier = Modifier.height(16.dp))
            AppTextField(confirmPassword, { confirmPassword = it }, "Konfirmasi Password", Icons.Outlined.Lock, isPassword = true)
            Spacer(modifier = Modifier.height(24.dp))
            Button(
                onClick = { navController.navigate(Screen.Activation.route) },
                modifier = Modifier.fillMaxWidth().height(50.dp),
                shape = RoundedCornerShape(12.dp)
            ) { Text("Daftar") }
            Spacer(modifier = Modifier.height(8.dp))
            TextButton(onClick = { navController.popBackStack() }) { Text("Sudah punya akun? Masuk") }
        }
    }
}

@Composable
fun ForgotPasswordScreen(navController: NavController) {
    // ... (Sama seperti sebelumnya, tapi di dalam file ini)
    var email by remember { mutableStateOf("") }
    val context = LocalContext.current

    AuthScaffold(navController = navController) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(Icons.Outlined.LockReset, contentDescription = null, modifier = Modifier.size(64.dp), tint = PrimaryColor)
            Spacer(modifier = Modifier.height(16.dp))
            Text("Lupa Password", fontSize = 24.sp, fontWeight = FontWeight.Bold)
            Text(
                "Masukkan email Anda untuk menerima link reset password",
                textAlign = TextAlign.Center,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Spacer(modifier = Modifier.height(32.dp))
            AppTextField(email, { email = it }, label = "Email", icon = Icons.Outlined.Email)
            Spacer(modifier = Modifier.height(24.dp))
            Button(
                onClick = {
                    Toast.makeText(context, "Link reset dikirim ke email", Toast.LENGTH_SHORT).show()
                    navController.popBackStack()
                },
                modifier = Modifier.fillMaxWidth().height(50.dp),
                shape = RoundedCornerShape(12.dp)
            ) { Text("Kirim Link Reset") }
        }
    }
}

@Composable
fun ActivationScreen(navController: NavController) {
    // ... (Sama seperti sebelumnya, tapi di dalam file ini)
    var otp by remember { mutableStateOf("") }
    val context = LocalContext.current

    AuthScaffold(navController = navController) {
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            AuthHeader("Aktivasi Akun", "Masukkan 6 digit kode yang kami kirimkan ke email Anda")
            Spacer(modifier = Modifier.height(48.dp))
            OtpTextField(otpText = otp, onOtpTextChange = { otp = it })
            Spacer(modifier = Modifier.height(32.dp))
            Button(
                onClick = {
                    Toast.makeText(context, "Akun Berhasil Diaktifkan!", Toast.LENGTH_SHORT).show()
                    navController.navigate(Screen.Dashboard.route) {
                        popUpTo("auth_route") { inclusive = true }
                    }
                },
                modifier = Modifier.fillMaxWidth().height(50.dp),
                shape = RoundedCornerShape(12.dp)
            ) { Text("Verifikasi") }
        }
    }
}
//endregion
