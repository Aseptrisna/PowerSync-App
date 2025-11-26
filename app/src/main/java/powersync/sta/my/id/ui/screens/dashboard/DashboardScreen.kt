package powersync.sta.my.id.ui.screens.dashboard

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.outlined.Bolt
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale // Import required for scaling
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import powersync.sta.my.id.PrimaryColor
import powersync.sta.my.id.data.Device
import powersync.sta.my.id.data.MockData
import powersync.sta.my.id.ui.navigation.Screen


@Composable
fun DashboardScreen(navController: NavController) {
    val devices = MockData.devices
    val totalOn = devices.count { it.isOn }
    val totalEnergy = totalOn * 125

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = { navController.navigate(Screen.AddDevice.route) },
                containerColor = PrimaryColor,
                contentColor = Color.White
            ) {
                Icon(Icons.Filled.Add, "Add Device")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(horizontal = 20.dp)
        ) {
            Spacer(modifier = Modifier.height(20.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text("Halo, User", fontSize = 22.sp, fontWeight = FontWeight.Bold)
                    Text("Selamat Datang di PowerSync", fontSize = 14.sp, color = Color.Gray)
                }
                IconButton(onClick = { }) {
                    Icon(Icons.Outlined.Notifications, contentDescription = null)
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(containerColor = PrimaryColor),
                shape = RoundedCornerShape(16.dp)
            ) {
                Row(
                    modifier = Modifier.padding(20.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text("Penggunaan Listrik", color = Color.White.copy(alpha = 0.8f))
                        Text("$totalEnergy kWh", fontSize = 28.sp, fontWeight = FontWeight.Bold, color = Color.White)
                        Text("$totalOn perangkat aktif", color = Color.White.copy(alpha = 0.8f), fontSize = 12.sp)
                    }
                    Icon(Icons.Outlined.Bolt, contentDescription = null, tint = Color.White, modifier = Modifier.size(48.dp))
                }
            }

            Spacer(modifier = Modifier.height(20.dp))
            Text("Perangkat Anda", fontSize = 18.sp, fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(10.dp))

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(devices) { device ->
                    DeviceCard(device = device, onClick = {
                        navController.navigate(Screen.DeviceDetail.createRoute(device.id))
                    }, onToggle = {
                        val index = devices.indexOf(device)
                        devices[index] = device.copy(isOn = !device.isOn)
                    })
                }
                item { Spacer(modifier = Modifier.height(80.dp)) }
            }
        }
    }
}

@Composable
fun DeviceCard(device: Device, onClick: () -> Unit, onToggle: (Boolean) -> Unit) {
    Card(
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        shape = RoundedCornerShape(16.dp),
        modifier = Modifier.clickable { onClick() }.aspectRatio(1f)
    ) {
        Column(modifier = Modifier.padding(16.dp).fillMaxSize(), verticalArrangement = Arrangement.SpaceBetween) {
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Icon(
                    imageVector = device.type.icon,
                    contentDescription = null,
                    tint = if (device.isOn) PrimaryColor else Color.Gray
                )
                // PERBAIKAN: Menggunakan Modifier.scale() alih-alih parameter scale
                Switch(
                    checked = device.isOn,
                    onCheckedChange = { onToggle(it) },
                    modifier = Modifier.scale(0.7f)
                )
            }
            Column {
                Text(device.name, fontWeight = FontWeight.SemiBold, fontSize = 16.sp, maxLines = 1)
                Text(if (device.isOn) "ON" else "OFF", fontSize = 12.sp, color = if (device.isOn) PrimaryColor else Color.Gray)
            }
        }
    }
}