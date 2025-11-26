package powersync.sta.my.id.data

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.ui.graphics.vector.ImageVector

data class Device(
    val id: String,
    val name: String,
    val type: DeviceType,
    var isOn: Boolean,
    var brightness: Float = 100f,
    val room: String
)

enum class DeviceType(val icon: ImageVector) {
    LIGHT(Icons.Outlined.Lightbulb),
    AC(Icons.Outlined.AcUnit),
    TV(Icons.Outlined.Tv),
    PUMP(Icons.Outlined.WaterDrop),
    FRIDGE(Icons.Outlined.Kitchen),
    OTHER(Icons.Outlined.DevicesOther)
}

data class Schedule(
    val id: String,
    val deviceId: String,
    val time: String,
    val action: String,
    val isActive: Boolean
)

data class HistoryLog(
    val deviceName: String,
    val action: String,
    val timestamp: String
)

// Singleton Object untuk Data Sementara
object MockData {
    val devices = mutableStateListOf(
        Device("1", "Lampu Ruang Tamu", DeviceType.LIGHT, true, 80f, "Ruang Tamu"),
        Device("2", "AC Kamar Utama", DeviceType.AC, false, 0f, "Kamar Tidur"),
        Device("3", "Smart TV", DeviceType.TV, false, 0f, "Ruang Keluarga"),
        Device("4", "Pompa Air", DeviceType.PUMP, true, 0f, "Halaman Belakang")
    )

    val schedules = mutableStateListOf(
        Schedule("1", "1", "06:00 AM", "Matikan", true),
        Schedule("2", "1", "06:00 PM", "Nyalakan", true),
        Schedule("3", "2", "09:00 PM", "Nyalakan", false)
    )

    val history = listOf(
        HistoryLog("Lampu Ruang Tamu", "Dinyalakan", "Hari ini, 18:00"),
        HistoryLog("Pompa Air", "Dimatikan", "Hari ini, 07:00"),
        HistoryLog("AC Kamar Utama", "Dimatikan", "Kemarin, 05:00")
    )
}