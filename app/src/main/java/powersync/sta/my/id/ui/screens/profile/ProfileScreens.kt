package powersync.sta.my.id.ui.screens.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import powersync.sta.my.id.PrimaryColor
import powersync.sta.my.id.ui.components.AppTextField
import powersync.sta.my.id.ui.navigation.Screen


@Composable
fun ProfileScreen(navController: NavController) {
    Column(
        modifier = Modifier.fillMaxSize().padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(20.dp))
        Box(
            modifier = Modifier.size(100.dp).clip(CircleShape).background(Color.LightGray),
            contentAlignment = Alignment.Center
        ) {
            Icon(Icons.Filled.Person, null, modifier = Modifier.size(60.dp), tint = Color.White)
        }
        Spacer(modifier = Modifier.height(16.dp))
        Text("Budi Santoso", fontSize = 22.sp, fontWeight = FontWeight.Bold)
        Text("budi.santoso@email.com", color = Color.Gray)

        Spacer(modifier = Modifier.height(32.dp))

        ProfileMenuItem(Icons.Outlined.Edit, "Edit Profil") { navController.navigate(Screen.UpdateProfile.route) }
        ProfileMenuItem(Icons.Outlined.Lock, "Ganti Password") { navController.navigate(Screen.UpdatePassword.route) }
        ProfileMenuItem(Icons.Outlined.Info, "Tentang Aplikasi") {}
        Spacer(modifier = Modifier.height(20.dp))
        ProfileMenuItem(Icons.Outlined.Logout, "Keluar", isDestructive = true) {
            navController.navigate(Screen.Login.route) {
                popUpTo(Screen.Dashboard.route) { inclusive = true }
            }
        }
    }
}

@Composable
fun ProfileMenuItem(icon: ImageVector, title: String, isDestructive: Boolean = false, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().padding(vertical = 6.dp).clickable { onClick() },
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(2.dp)
    ) {
        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, null, tint = if (isDestructive) Color.Red else PrimaryColor)
            Spacer(modifier = Modifier.width(16.dp))
            Text(title, color = if (isDestructive) Color.Red else Color.Black, fontWeight = FontWeight.Medium)
            Spacer(modifier = Modifier.weight(1f))
            Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, null, tint = Color.Gray)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UpdateProfileScreen(navController: NavController) {
    var name by remember { mutableStateOf("Budi Santoso") }
    var email by remember { mutableStateOf("budi.santoso@email.com") }

    Scaffold(topBar = { TopAppBar(title = { Text("Update Profil") }, navigationIcon = { IconButton(onClick = { navController.popBackStack() }) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null) } }) }) { p ->
        Column(modifier = Modifier.padding(p).padding(20.dp)) {
            AppTextField(value = name, onValueChange = { name = it }, label = "Nama Lengkap", icon = Icons.Outlined.Person)
            Spacer(modifier = Modifier.height(16.dp))
            AppTextField(value = email, onValueChange = { email = it }, label = "Email", icon = Icons.Outlined.Email)
            Spacer(modifier = Modifier.height(24.dp))
            Button(onClick = { navController.popBackStack() }, modifier = Modifier.fillMaxWidth()) { Text("Simpan Perubahan") }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun UpdatePasswordScreen(navController: NavController) {
    var oldPass by remember { mutableStateOf("") }
    var newPass by remember { mutableStateOf("") }

    Scaffold(topBar = { TopAppBar(title = { Text("Ganti Password") }, navigationIcon = { IconButton(onClick = { navController.popBackStack() }) { Icon(Icons.AutoMirrored.Filled.ArrowBack, null) } }) }) { p ->
        Column(modifier = Modifier.padding(p).padding(20.dp)) {
            AppTextField(value = oldPass, onValueChange = { oldPass = it }, label = "Password Lama", icon = Icons.Outlined.Lock, isPassword = true)
            Spacer(modifier = Modifier.height(16.dp))
            AppTextField(value = newPass, onValueChange = { newPass = it }, label = "Password Baru", icon = Icons.Outlined.Lock, isPassword = true)
            Spacer(modifier = Modifier.height(24.dp))
            Button(onClick = { navController.popBackStack() }, modifier = Modifier.fillMaxWidth()) { Text("Update Password") }
        }
    }
}