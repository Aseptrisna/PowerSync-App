package powersync.sta.my.id.ui.screens.device

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import powersync.sta.my.id.BackgroundColor
import powersync.sta.my.id.PrimaryColor
import powersync.sta.my.id.data.Device
import powersync.sta.my.id.data.DeviceType
import powersync.sta.my.id.data.MockData
import powersync.sta.my.id.ui.components.AppTextField

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddDeviceScreen(navController: NavController) {
    var deviceName by remember { mutableStateOf("") }
    var roomName by remember { mutableStateOf("") }
    var selectedType by remember { mutableStateOf(DeviceType.LIGHT) }
    var expanded by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Tambah Perangkat") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                }
            )
        }
    ) { p ->
        Column(modifier = Modifier.padding(p).padding(20.dp)) {
            AppTextField(value = deviceName, onValueChange = { deviceName = it }, label = "Nama Perangkat", icon = Icons.Outlined.Devices)
            Spacer(modifier = Modifier.height(16.dp))
            AppTextField(value = roomName, onValueChange = { roomName = it }, label = "Ruangan", icon = Icons.Outlined.MeetingRoom)

            Spacer(modifier = Modifier.height(16.dp))
            Text("Tipe Perangkat", fontWeight = FontWeight.Bold)
            Spacer(modifier = Modifier.height(8.dp))

            Box(modifier = Modifier.fillMaxWidth()) {
                OutlinedButton(onClick = { expanded = true }, modifier = Modifier.fillMaxWidth()) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(selectedType.icon, null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(selectedType.name)
                    }
                }
                DropdownMenu(expanded = expanded, onDismissRequest = { expanded = false }) {
                    DeviceType.values().forEach { type ->
                        DropdownMenuItem(
                            text = { Text(type.name) },
                            leadingIcon = { Icon(type.icon, null) },
                            onClick = {
                                selectedType = type
                                expanded = false
                            }
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.weight(1f))
            Button(
                onClick = {
                    val newId = (MockData.devices.size + 1).toString()
                    MockData.devices.add(
                        Device(
                            newId,
                            deviceName,
                            selectedType,
                            false,
                            0f,
                            roomName
                        )
                    )
                    navController.popBackStack()
                },
                modifier = Modifier.fillMaxWidth().height(50.dp),
                enabled = deviceName.isNotEmpty() && roomName.isNotEmpty()
            ) {
                Text("Simpan Perangkat")
            }
        }
    }
}

// --- DEVICE DETAIL SCREEN ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DeviceDetailScreen(navController: NavController, deviceId: String?) {
    val deviceIndex = MockData.devices.indexOfFirst { it.id == deviceId }
    if (deviceIndex == -1) return
    val device = MockData.devices[deviceIndex]
    var selectedTab by remember { mutableStateOf(0) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(device.name) },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, "Back")
                    }
                },
                actions = { IconButton(onClick = { }) { Icon(Icons.Default.Settings, null) } }
            )
        }
    ) { p ->
        Column(modifier = Modifier.padding(p)) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(if (device.isOn) PrimaryColor.copy(alpha = 0.1f) else Color.Gray.copy(alpha = 0.1f))
                    .padding(32.dp),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = device.type.icon,
                        contentDescription = null,
                        modifier = Modifier.size(80.dp),
                        tint = if (device.isOn) PrimaryColor else Color.Gray
                    )
                    Spacer(modifier = Modifier.height(16.dp))
                    Text(
                        if (device.isOn) "ON" else "OFF",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (device.isOn) PrimaryColor else Color.Gray
                    )
                    Switch(
                        checked = device.isOn,
                        onCheckedChange = { MockData.devices[deviceIndex] = device.copy(isOn = it) }
                    )
                }
            }

            TabRow(selectedTabIndex = selectedTab) {
                Tab(selected = selectedTab == 0, onClick = { selectedTab = 0 }, text = { Text("Kontrol") })
                Tab(selected = selectedTab == 1, onClick = { selectedTab = 1 }, text = { Text("Jadwal") })
                Tab(selected = selectedTab == 2, onClick = { selectedTab = 2 }, text = { Text("Riwayat") })
            }

            Box(modifier = Modifier.padding(16.dp)) {
                when (selectedTab) {
                    0 -> DeviceControlPanel(device, onUpdate = { updated -> MockData.devices[deviceIndex] = updated })
                    1 -> ScheduleList(deviceId ?: "")
                    2 -> HistoryList()
                }
            }
        }
    }
}

@Composable
fun DeviceControlPanel(device: Device, onUpdate: (Device) -> Unit) {
    Column {
        if (device.type == DeviceType.LIGHT) {
            Text("Kecerahan", fontWeight = FontWeight.Bold)
            Slider(value = device.brightness, onValueChange = { onUpdate(device.copy(brightness = it)) }, valueRange = 0f..100f)
            Text("${device.brightness.toInt()}%")
        } else if (device.type == DeviceType.AC) {
            Text("Temperatur", fontWeight = FontWeight.Bold)
            Row(verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.Center, modifier = Modifier.fillMaxWidth()) {
                IconButton(onClick = { }) { Icon(Icons.Default.Remove, null) }
                Text("24°C", fontSize = 32.sp, fontWeight = FontWeight.Bold)
                IconButton(onClick = { }) { Icon(Icons.Default.Add, null) }
            }
        } else {
            Text("Tidak ada kontrol tambahan.", color = Color.Gray)
        }
    }
}

@Composable
fun ScheduleList(deviceId: String) {
    val schedules = MockData.schedules.filter { it.deviceId == deviceId }
    LazyColumn {
        item {
            Button(onClick = { }, modifier = Modifier.fillMaxWidth()) { Text("Tambah Jadwal Baru") }
            Spacer(modifier = Modifier.height(16.dp))
        }
        items(schedules) { schedule ->
            Card(modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp), colors = CardDefaults.cardColors(containerColor = BackgroundColor)) {
                Row(modifier = Modifier.padding(16.dp), horizontalArrangement = Arrangement.SpaceBetween, verticalAlignment = Alignment.CenterVertically) {
                    Column {
                        Text(schedule.time, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        Text(schedule.action, color = if(schedule.action == "Nyalakan") Color.Green else Color.Red)
                    }
                    Switch(checked = schedule.isActive, onCheckedChange = {})
                }
            }
        }
    }
}

@Composable
fun HistoryList() {
    LazyColumn {
        items(MockData.history) { log ->
            Row(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp), verticalAlignment = Alignment.CenterVertically) {
                Icon(Icons.Outlined.History, null, tint = Color.Gray)
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text(log.action + " - " + log.deviceName, fontWeight = FontWeight.Bold)
                    Text(log.timestamp, fontSize = 12.sp, color = Color.Gray)
                }
            }
            Divider(color = Color.LightGray.copy(alpha = 0.5f))
        }
    }
}