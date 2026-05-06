package com.example.quicksettings

import android.appwidget.AppWidgetManager
import android.content.ComponentName
import android.content.Intent
import android.content.SharedPreferences
import android.net.Uri
import android.os.Bundle
import android.provider.Settings
import android.view.ViewGroup
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.example.quicksettings.databinding.ActivityMainBinding
import com.example.quicksettings.widget.FlexWidgetProvider
import com.example.quicksettings.widget.WidgetConfigActivity
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class MainActivity : AppCompatActivity() {

    companion object {
        private const val REQUEST_PICK_WIDGET = 1001
    }

    private lateinit var binding: ActivityMainBinding
    private lateinit var prefs: SharedPreferences

    data class Location(val name: String, val lat: Double, val lng: Double, val address: String = "")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        prefs = getSharedPreferences(SettingsActivity.PREFS_NAME, MODE_PRIVATE)
        DebugLog.init(this)
        DebugLog.i("MainActivity", "App started")

        setupVersionInfo()
        loadAndBindData()
    }

    override fun onResume() {
        super.onResume()
        loadAndBindData()
    }

    private fun loadAndBindData() {
        // LINE 訊息 1-10
        val lineMsgs = (1..10).map { i ->
            prefs.getString(SettingsActivity.getLineMsgKey(i), getDefaultLineMsg(i)) ?: getDefaultLineMsg(i)
        }

        // 地點 1-10
        val locations = (1..10).map { i ->
            Location(
                prefs.getString(SettingsActivity.getLocNameKey(i), getDefaultLocName(i)) ?: getDefaultLocName(i),
                prefs.getString(SettingsActivity.getLocLatKey(i), getDefaultLocLat(i))?.toDoubleOrNull() ?: 0.0,
                prefs.getString(SettingsActivity.getLocLngKey(i), getDefaultLocLng(i))?.toDoubleOrNull() ?: 0.0,
                prefs.getString(SettingsActivity.getLocAddrKey(i), "") ?: ""
            )
        }

        // YouTube 1-10 (名稱 + 影片ID)
        val youtubeSlots = (1..10).map { i ->
            val name = prefs.getString("youtube_name_$i", "YouTube $i") ?: "YouTube $i"
            val videoId = prefs.getString("youtube_id_$i", getDefaultYouTubeId(i)) ?: getDefaultYouTubeId(i)
            Pair(name, videoId)
        }

        // 更新 UI - LINE 訊息
        binding.textLineMsg1.text = lineMsgs[0]
        binding.textLineMsg2.text = lineMsgs[1]
        binding.textLineMsg3.text = lineMsgs[2]
        binding.textLineMsg4.text = lineMsgs[3]
        binding.textLineMsg5.text = lineMsgs[4]
        binding.textLineMsg6.text = lineMsgs[5]
        binding.textLineMsg7.text = lineMsgs[6]
        binding.textLineMsg8.text = lineMsgs[7]
        binding.textLineMsg9.text = lineMsgs[8]
        binding.textLineMsg10.text = lineMsgs[9]

        // 更新 UI - 地點
        binding.textLocation1.text = locations[0].name
        binding.textLocation2.text = locations[1].name
        binding.textLocation3.text = locations[2].name
        binding.textLocation4.text = locations[3].name
        binding.textLocation5.text = locations[4].name
        binding.textLocation6.text = locations[5].name
        binding.textLocation7.text = locations[6].name
        binding.textLocation8.text = locations[7].name
        binding.textLocation9.text = locations[8].name
        binding.textLocation10.text = locations[9].name

        // 更新 UI - YouTube
        binding.textYoutube1.text = youtubeSlots[0].first
        binding.textYoutube2.text = youtubeSlots[1].first
        binding.textYoutube3.text = youtubeSlots[2].first
        binding.textYoutube4.text = youtubeSlots[3].first
        binding.textYoutube5.text = youtubeSlots[4].first
        binding.textYoutube6.text = youtubeSlots[5].first
        binding.textYoutube7.text = youtubeSlots[6].first
        binding.textYoutube8.text = youtubeSlots[7].first
        binding.textYoutube9.text = youtubeSlots[8].first
        binding.textYoutube10.text = youtubeSlots[9].first

        // 更新熱點文字
        updateHotspotText()

        // 設定點擊事件
        setupClickListeners(lineMsgs, locations, youtubeSlots)
    }

    private fun setupClickListeners(lineMsgs: List<String>, locations: List<Location>, youtubeSlots: List<Pair<String, String>>) {
        // LINE 訊息按鈕 - 點擊發送，長按修改
        binding.cardLineMsg1.setOnClickListener { sendLineMsg(lineMsgs[0]) }
        binding.cardLineMsg1.setOnLongClickListener { showEditDialog(1, lineMsgs[0], "LINE訊息") { msg -> saveLineMsg(1, msg) }; true }
        binding.cardLineMsg2.setOnClickListener { sendLineMsg(lineMsgs[1]) }
        binding.cardLineMsg2.setOnLongClickListener { showEditDialog(2, lineMsgs[1], "LINE訊息") { msg -> saveLineMsg(2, msg) }; true }
        binding.cardLineMsg3.setOnClickListener { sendLineMsg(lineMsgs[2]) }
        binding.cardLineMsg3.setOnLongClickListener { showEditDialog(3, lineMsgs[2], "LINE訊息") { msg -> saveLineMsg(3, msg) }; true }
        binding.cardLineMsg4.setOnClickListener { sendLineMsg(lineMsgs[3]) }
        binding.cardLineMsg4.setOnLongClickListener { showEditDialog(4, lineMsgs[3], "LINE訊息") { msg -> saveLineMsg(4, msg) }; true }
        binding.cardLineMsg5.setOnClickListener { sendLineMsg(lineMsgs[4]) }
        binding.cardLineMsg5.setOnLongClickListener { showEditDialog(5, lineMsgs[4], "LINE訊息") { msg -> saveLineMsg(5, msg) }; true }
        binding.cardLineMsg6.setOnClickListener { sendLineMsg(lineMsgs[5]) }
        binding.cardLineMsg6.setOnLongClickListener { showEditDialog(6, lineMsgs[5], "LINE訊息") { msg -> saveLineMsg(6, msg) }; true }
        binding.cardLineMsg7.setOnClickListener { sendLineMsg(lineMsgs[6]) }
        binding.cardLineMsg7.setOnLongClickListener { showEditDialog(7, lineMsgs[6], "LINE訊息") { msg -> saveLineMsg(7, msg) }; true }
        binding.cardLineMsg8.setOnClickListener { sendLineMsg(lineMsgs[7]) }
        binding.cardLineMsg8.setOnLongClickListener { showEditDialog(8, lineMsgs[7], "LINE訊息") { msg -> saveLineMsg(8, msg) }; true }
        binding.cardLineMsg9.setOnClickListener { sendLineMsg(lineMsgs[8]) }
        binding.cardLineMsg9.setOnLongClickListener { showEditDialog(9, lineMsgs[8], "LINE訊息") { msg -> saveLineMsg(9, msg) }; true }
        binding.cardLineMsg10.setOnClickListener { sendLineMsg(lineMsgs[9]) }
        binding.cardLineMsg10.setOnLongClickListener { showEditDialog(10, lineMsgs[9], "LINE訊息") { msg -> saveLineMsg(10, msg) }; true }

        // 地點按鈕 - 點擊開啟地圖，長按修改
        binding.cardLocation1.setOnClickListener { openMaps(locations[0]) }
        binding.cardLocation1.setOnLongClickListener { showLocationEditDialog(1, locations[0]) { n, lat, lng, addr -> saveLocation(1, n, lat, lng, addr) }; true }
        binding.cardLocation2.setOnClickListener { openMaps(locations[1]) }
        binding.cardLocation2.setOnLongClickListener { showLocationEditDialog(2, locations[1]) { n, lat, lng, addr -> saveLocation(2, n, lat, lng, addr) }; true }
        binding.cardLocation3.setOnClickListener { openMaps(locations[2]) }
        binding.cardLocation3.setOnLongClickListener { showLocationEditDialog(3, locations[2]) { n, lat, lng, addr -> saveLocation(3, n, lat, lng, addr) }; true }
        binding.cardLocation4.setOnClickListener { openMaps(locations[3]) }
        binding.cardLocation4.setOnLongClickListener { showLocationEditDialog(4, locations[3]) { n, lat, lng, addr -> saveLocation(4, n, lat, lng, addr) }; true }
        binding.cardLocation5.setOnClickListener { openMaps(locations[4]) }
        binding.cardLocation5.setOnLongClickListener { showLocationEditDialog(5, locations[4]) { n, lat, lng, addr -> saveLocation(5, n, lat, lng, addr) }; true }
        binding.cardLocation6.setOnClickListener { openMaps(locations[5]) }
        binding.cardLocation6.setOnLongClickListener { showLocationEditDialog(6, locations[5]) { n, lat, lng, addr -> saveLocation(6, n, lat, lng, addr) }; true }
        binding.cardLocation7.setOnClickListener { openMaps(locations[6]) }
        binding.cardLocation7.setOnLongClickListener { showLocationEditDialog(7, locations[6]) { n, lat, lng, addr -> saveLocation(7, n, lat, lng, addr) }; true }
        binding.cardLocation8.setOnClickListener { openMaps(locations[7]) }
        binding.cardLocation8.setOnLongClickListener { showLocationEditDialog(8, locations[7]) { n, lat, lng, addr -> saveLocation(8, n, lat, lng, addr) }; true }
        binding.cardLocation9.setOnClickListener { openMaps(locations[8]) }
        binding.cardLocation9.setOnLongClickListener { showLocationEditDialog(9, locations[8]) { n, lat, lng, addr -> saveLocation(9, n, lat, lng, addr) }; true }
        binding.cardLocation10.setOnClickListener { openMaps(locations[9]) }
        binding.cardLocation10.setOnLongClickListener { showLocationEditDialog(10, locations[9]) { n, lat, lng, addr -> saveLocation(10, n, lat, lng, addr) }; true }

        // YouTube 按鈕 - 點擊開啟，長按修改
        binding.cardYoutube1.setOnClickListener { openYouTube(youtubeSlots[0].second) }
        binding.cardYoutube1.setOnLongClickListener { showYouTubeEditDialog(1, youtubeSlots[0].first, youtubeSlots[0].second) { name, id -> saveYouTube(1, name, id) }; true }
        binding.cardYoutube2.setOnClickListener { openYouTube(youtubeSlots[1].second) }
        binding.cardYoutube2.setOnLongClickListener { showYouTubeEditDialog(2, youtubeSlots[1].first, youtubeSlots[1].second) { name, id -> saveYouTube(2, name, id) }; true }
        binding.cardYoutube3.setOnClickListener { openYouTube(youtubeSlots[2].second) }
        binding.cardYoutube3.setOnLongClickListener { showYouTubeEditDialog(3, youtubeSlots[2].first, youtubeSlots[2].second) { name, id -> saveYouTube(3, name, id) }; true }
        binding.cardYoutube4.setOnClickListener { openYouTube(youtubeSlots[3].second) }
        binding.cardYoutube4.setOnLongClickListener { showYouTubeEditDialog(4, youtubeSlots[3].first, youtubeSlots[3].second) { name, id -> saveYouTube(4, name, id) }; true }
        binding.cardYoutube5.setOnClickListener { openYouTube(youtubeSlots[4].second) }
        binding.cardYoutube5.setOnLongClickListener { showYouTubeEditDialog(5, youtubeSlots[4].first, youtubeSlots[4].second) { name, id -> saveYouTube(5, name, id) }; true }
        binding.cardYoutube6.setOnClickListener { openYouTube(youtubeSlots[5].second) }
        binding.cardYoutube6.setOnLongClickListener { showYouTubeEditDialog(6, youtubeSlots[5].first, youtubeSlots[5].second) { name, id -> saveYouTube(6, name, id) }; true }
        binding.cardYoutube7.setOnClickListener { openYouTube(youtubeSlots[6].second) }
        binding.cardYoutube7.setOnLongClickListener { showYouTubeEditDialog(7, youtubeSlots[6].first, youtubeSlots[6].second) { name, id -> saveYouTube(7, name, id) }; true }
        binding.cardYoutube8.setOnClickListener { openYouTube(youtubeSlots[7].second) }
        binding.cardYoutube8.setOnLongClickListener { showYouTubeEditDialog(8, youtubeSlots[7].first, youtubeSlots[7].second) { name, id -> saveYouTube(8, name, id) }; true }
        binding.cardYoutube9.setOnClickListener { openYouTube(youtubeSlots[8].second) }
        binding.cardYoutube9.setOnLongClickListener { showYouTubeEditDialog(9, youtubeSlots[8].first, youtubeSlots[8].second) { name, id -> saveYouTube(9, name, id) }; true }
        binding.cardYoutube10.setOnClickListener { openYouTube(youtubeSlots[9].second) }
        binding.cardYoutube10.setOnLongClickListener { showYouTubeEditDialog(10, youtubeSlots[9].first, youtubeSlots[9].second) { name, id -> saveYouTube(10, name, id) }; true }

        // 系統設定按鈕
        binding.cardDeveloper.setOnClickListener { openDeveloperSettings() }
        binding.cardNavigation.setOnClickListener { openNavigationSettings() }
        binding.cardAccessibility.setOnClickListener { openAccessibilitySettings() }
        binding.cardBackTap.setOnClickListener { openBackTap() }
        binding.cardHotspot.setOnClickListener { toggleHotspot() }
        binding.cardLanguage.setOnClickListener { openLanguageSettings() }
        binding.cardInputMethod.setOnClickListener { openInputMethodSettings() }
        binding.cardSettings.setOnClickListener { openSettings() }
    }

    private fun openSettings() {
        startActivity(Intent(this, SettingsActivity::class.java))
    }

    private fun openDeveloperSettings() {
        try {
            Intent().setComponent(
                ComponentName("com.android.settings", "com.android.settings.Settings\$DevelopmentSettingsActivity")
            ).apply { addFlags(Intent.FLAG_ACTIVITY_NEW_TASK) }.let { startActivity(it) }
        } catch (e: Exception) {
            Toast.makeText(this, "無法開啟開發人員選項", Toast.LENGTH_SHORT).show()
        }
    }

    private fun openNavigationSettings() {
        try {
            Intent().setComponent(
                ComponentName("com.android.settings", "com.android.settings.Settings\$NavigationModeSettingsActivity")
            ).apply { addFlags(Intent.FLAG_ACTIVITY_NEW_TASK) }.let { startActivity(it) }
        } catch (e: Exception) {
            Toast.makeText(this, "無法開啟導航設定", Toast.LENGTH_SHORT).show()
        }
    }

    private fun openAccessibilitySettings() {
        try {
            Intent().setComponent(
                ComponentName("com.android.settings", "com.android.settings.accessibility.MiuiAccessibilitySettingsActivity")
            ).apply { addFlags(Intent.FLAG_ACTIVITY_NEW_TASK) }.let { startActivity(it) }
        } catch (e: Exception) {
            Toast.makeText(this, "無法開啟無障礙設定", Toast.LENGTH_SHORT).show()
        }
    }

    private fun openBackTap() {
        try {
            Intent().setComponent(
                ComponentName("com.miui.securitycore", "com.miui.miinput.gesture.backtap.BackTapSettingsActivity")
            ).apply { addFlags(Intent.FLAG_ACTIVITY_NEW_TASK) }.let { startActivity(it) }
        } catch (e: Exception) {
            Toast.makeText(this, "無法開啟背部輕敲設定", Toast.LENGTH_SHORT).show()
        }
    }

    private fun toggleHotspot() {
        DebugLog.d("Hotspot", "嘗試開啟熱點設定...")

        // Xiaomi/HyperOS 熱點設定的多种可能Activity
        val hotspotActivities = listOf(
            // Android 標準設定（正確的）
            ComponentName("com.android.settings", "com.android.settings.TetherSettings"),
            ComponentName("com.android.settings", "com.android.settings.TetherSettingsActivity"),
            ComponentName("com.android.settings", "com.android.settings.Settings\$TetherSettingsActivity"),
            // MIUI 安全性中心
            ComponentName("com.miui.securitycenter", "com.miui.securitycenter.ui.HotspotSettingsActivity"),
            ComponentName("com.miui.securitycenter", "com.miui.securitycenter.ui.TetherSettingsActivity"),
            ComponentName("com.miui.securitycenter", "com.miui.securitycenter.ui.HotspotMainActivity")
        )

        for (component in hotspotActivities) {
            try {
                DebugLog.d("Hotspot", "嘗試: ${component.flattenToString()}")
                Intent(Intent.ACTION_MAIN).setComponent(component).apply {
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                }.let { startActivity(it); DebugLog.i("Hotspot", "成功: ${component.flattenToString()}"); return }
            } catch (e: Exception) {
                DebugLog.w("Hotspot", "失敗 ${component.flattenToString()}: ${e.message}")
            }
        }

        // 嘗試 MIUI 特有的意圖 action
        val hotspotActions = listOf(
            "miui.intent.action.HOTSPOT_SETTINGS",
            "miui.intent.action.TETHER_SETTINGS",
            "android.settings.TETHER_SETTINGS"
        )

        for (action in hotspotActions) {
            try {
                DebugLog.d("Hotspot", "嘗試 Action: $action")
                Intent(action).apply {
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                }.let { startActivity(it); DebugLog.i("Hotspot", "成功 Action: $action"); return }
            } catch (e: Exception) {
                DebugLog.w("Hotspot", "失敗 Action $action: ${e.message}")
            }
        }

        // 最後嘗試通用無線設定
        try {
            DebugLog.d("Hotspot", "嘗試: android.settings.WIRELESS_SETTINGS")
            Intent("android.settings.WIRELESS_SETTINGS").apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }.let { startActivity(it); return }
        } catch (e: Exception) {
            DebugLog.e("Hotspot", "所有方法都失敗", e)
            Toast.makeText(this, "無法開啟熱點設定", Toast.LENGTH_SHORT).show()
        }
    }

    private fun openLanguageSettings() {
        try {
            Intent(Settings.ACTION_LOCALE_SETTINGS).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }.let { startActivity(it) }
        } catch (e: Exception) {
            Toast.makeText(this, "無法開啟語言設定", Toast.LENGTH_SHORT).show()
        }
    }

    private fun openInputMethodSettings() {
        try {
            Intent(Settings.ACTION_INPUT_METHOD_SETTINGS).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }.let { startActivity(it) }
        } catch (e: Exception) {
            Toast.makeText(this, "無法開啟輸入法設定", Toast.LENGTH_SHORT).show()
        }
    }

    private fun updateHotspotText() {
        binding.textHotspot.text = "熱點"
    }

    private fun setupVersionInfo() {
        val versionName = try {
            packageManager.getPackageInfo(packageName, 0).versionName
        } catch (e: Exception) {
            "1.0"
        }
        val dateFormat = SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault())
        val currentTime = dateFormat.format(Date())
        binding.textVersion.text = "v$versionName ($currentTime)"
    }

    private fun sendLineMsg(message: String) {
        try {
            val uri = Uri.parse("line://msg/text/${Uri.encode(message)}")
            Intent(Intent.ACTION_VIEW, uri).apply { addFlags(Intent.FLAG_ACTIVITY_NEW_TASK) }.let { startActivity(it) }
        } catch (e: Exception) {
            Toast.makeText(this, "無法開啟 LINE", Toast.LENGTH_SHORT).show()
        }
    }

    private fun openMaps(location: Location) {
        try {
            val hasCoords = location.lat != 0.0 && location.lng != 0.0
            val hasAddress = location.address.isNotBlank()

            // 沒座標也沒地址 → 無法開啟
            if (!hasCoords && !hasAddress) {
                Toast.makeText(this, "請先設定座標或地址", Toast.LENGTH_SHORT).show()
                return
            }

            val intent = if (!hasCoords && hasAddress) {
                // 只有地址，用網頁版搜尋
                Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com/maps/search/?api=1&query=${Uri.encode(location.address)}")).apply {
                    setPackage("com.google.android.apps.maps")
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                }
            } else if (hasCoords && hasAddress) {
                // 有座標也有地址，用座標並把地址當查詢
                Intent(Intent.ACTION_VIEW, Uri.parse("geo:${location.lat},${location.lng}?q=${Uri.encode(location.address)}")).apply {
                    setPackage("com.google.android.apps.maps")
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                }
            } else {
                // 只有座標
                Intent(Intent.ACTION_VIEW, Uri.parse("geo:${location.lat},${location.lng}?q=${location.lat},${location.lng}")).apply {
                    setPackage("com.google.android.apps.maps")
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                }
            }

            if (intent.resolveActivity(packageManager) != null) {
                startActivity(intent)
            } else {
                // fallback 到網頁版
                val url = when {
                    hasAddress -> "https://www.google.com/maps/search/?api=1&query=${Uri.encode(location.address)}"
                    else -> "https://www.google.com/maps/search/?api=1&query=${location.lat},${location.lng}"
                }
                startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)).apply { addFlags(Intent.FLAG_ACTIVITY_NEW_TASK) })
            }
        } catch (e: Exception) {
            Toast.makeText(this, "無法開啟地圖", Toast.LENGTH_SHORT).show()
        }
    }

    private fun showEditDialog(index: Int, currentValue: String, title: String, onSave: (String) -> Unit) {
        val editText = EditText(this).apply {
            setText(currentValue)
            hint = "請輸入新內容"
        }

        val type = if (title.contains("LINE")) {
            "line_msg_$index"
        } else {
            "line_msg_$index"
        }

        val dialog = AlertDialog.Builder(this)
            .setTitle("修改 $title ${index}")
            .setView(editText)
            .setPositiveButton("儲存") { _, _ ->
                val newValue = editText.text.toString().trim()
                if (newValue.isNotBlank()) {
                    onSave(newValue)
                    loadAndBindData()
                }
            }
            .setNeutralButton("分享到桌面") { _, _ ->
                // 開啟 Widget 設定讓用戶選擇
                openWidgetPicker(type)
            }
            .setNegativeButton("取消", null)
            .create()

        dialog.show()
    }

    private fun openWidgetPicker(type: String) {
        try {
            // 使用系統 widget picker 取得有效的 appWidgetId
            val componentName = ComponentName(this, FlexWidgetProvider::class.java)
            val intent = Intent(AppWidgetManager.ACTION_APPWIDGET_PICK).apply {
                putExtra(AppWidgetManager.EXTRA_APPWIDGET_PROVIDER, componentName)
            }
            pendingWidgetType = type
            startActivityForResult(intent, REQUEST_PICK_WIDGET)
            DebugLog.i("MainActivity", "openWidgetPicker started system picker, type=$type")
        } catch (e: Exception) {
            DebugLog.e("MainActivity", "openWidgetPicker failed", e)
            Toast.makeText(this, "無法新增 Widget", Toast.LENGTH_SHORT).show()
        }
    }

    private var pendingWidgetType: String = ""

    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == REQUEST_PICK_WIDGET && resultCode == RESULT_OK) {
            val appWidgetId = data?.getIntExtra(AppWidgetManager.EXTRA_APPWIDGET_ID, AppWidgetManager.INVALID_APPWIDGET_ID)
                ?: AppWidgetManager.INVALID_APPWIDGET_ID

            if (appWidgetId != AppWidgetManager.INVALID_APPWIDGET_ID) {
                // 系統已分配 appWidgetId，啟動 WidgetConfigActivity 讓使用者選擇類型
                val intent = Intent(this, WidgetConfigActivity::class.java).apply {
                    putExtra(AppWidgetManager.EXTRA_APPWIDGET_ID, appWidgetId)
                }
                pendingWidgetId = appWidgetId
                startActivity(intent)
                DebugLog.i("MainActivity", "onActivityResult: appWidgetId=$appWidgetId, starting WidgetConfigActivity")
            } else {
                Toast.makeText(this, "無法取得 Widget ID", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private var pendingWidgetId: Int = AppWidgetManager.INVALID_APPWIDGET_ID

    private fun showLocationEditDialog(index: Int, location: Location, onSave: (String, String, String, String) -> Unit) {
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(40, 20, 40, 20)
        }

        val nameInput = EditText(this).apply {
            setText(location.name)
            hint = "地點名稱"
        }
        val coordsInput = EditText(this).apply {
            setText(if (location.lat != 0.0 && location.lng != 0.0) "${location.lat}, ${location.lng}" else "")
            hint = "緯度,經度 (用逗號分隔)"
        }
        val addrInput = EditText(this).apply {
            setText(location.address)
            hint = "地址 (選填)"
        }

        layout.addView(nameInput)
        layout.addView(coordsInput)
        layout.addView(addrInput)

        AlertDialog.Builder(this)
            .setTitle("修改地點 $index")
            .setView(layout)
            .setPositiveButton("儲存") { _, _ ->
                val name = nameInput.text.toString().trim()
                val coords = coordsInput.text.toString().trim()
                val addr = addrInput.text.toString().trim()

                if (name.isBlank()) {
                    Toast.makeText(this, "請輸入地點名稱", Toast.LENGTH_SHORT).show()
                    return@setPositiveButton
                }

                var lat = ""
                var lng = ""

                if (coords.isNotBlank()) {
                    val parts = coords.split(",").map { it.trim() }
                    if (parts.size >= 2) {
                        lat = parts[0]
                        lng = parts[1]
                    } else {
                        Toast.makeText(this, "座標格式錯誤，請用逗號分隔", Toast.LENGTH_SHORT).show()
                        return@setPositiveButton
                    }
                }

                onSave(name, lat, lng, addr)
                loadAndBindData()
            }
            .setNeutralButton("分享到桌面") { _, _ ->
                val name = nameInput.text.toString().trim()
                val coords = coordsInput.text.toString().trim()
                val addr = addrInput.text.toString().trim()

                var lat = ""
                var lng = ""

                if (coords.isNotBlank()) {
                    val parts = coords.split(",").map { it.trim() }
                    if (parts.size >= 2) {
                        lat = parts[0]
                        lng = parts[1]
                    }
                }

                // 先儲存
                if (name.isNotBlank()) {
                    onSave(name, lat, lng, addr)
                    loadAndBindData()
                }

                // 開啟 Widget 挑選器
                openWidgetPicker("LOC_$index")
            }
            .setNegativeButton("取消", null)
            .show()
    }

    private fun saveLineMsg(index: Int, message: String) {
        prefs.edit().putString(SettingsActivity.getLineMsgKey(index), message).apply()
        DebugLog.i("MainActivity", "LINE訊息$index 已儲存: $message")
    }

    private fun saveLocation(index: Int, name: String, lat: String, lng: String, addr: String = "") {
        prefs.edit().apply {
            putString(SettingsActivity.getLocNameKey(index), name)
            putString(SettingsActivity.getLocLatKey(index), lat)
            putString(SettingsActivity.getLocLngKey(index), lng)
            putString(SettingsActivity.getLocAddrKey(index), addr)
            apply()
        }
        DebugLog.i("MainActivity", "地點$index 已儲存: $name ($lat, $lng) [$addr]")
    }

    private fun getDefaultLineMsg(i: Int) = when(i) {
        1 -> "請幫我開門"
        2 -> "我到了"
        else -> "訊息$i"
    }

    private fun getDefaultLocName(i: Int) = when(i) {
        1 -> "梅龍宿舍"
        2 -> "住家"
        else -> "地點$i"
    }

    private fun getDefaultLocLat(i: Int) = when(i) {
        1 -> "24.876776"
        2 -> "24.906760687782448"
        else -> ""
    }

    private fun getDefaultLocLng(i: Int) = when(i) {
        1 -> "121.193027"
        2 -> "121.17058151291108"
        else -> ""
    }

    private fun getDefaultYouTubeId(i: Int) = when(i) {
        1 -> "dQw4w9WgXcQ"
        else -> ""
    }

    private fun saveYouTube(index: Int, name: String, videoId: String) {
        prefs.edit().apply {
            putString("youtube_name_$index", name)
            putString("youtube_id_$index", videoId)
            apply()
        }
        DebugLog.i("MainActivity", "YouTube $index 已儲存: $name ($videoId)")
    }

    private fun openYouTube(videoIdOrUrl: String) {
        if (videoIdOrUrl.isBlank()) {
            Toast.makeText(this, "請先長按設定 YouTube 影片", Toast.LENGTH_SHORT).show()
            return
        }

        // 必須是完整 URL 才能開啟
        val isUrl = videoIdOrUrl.contains("://") || videoIdOrUrl.startsWith("youtu.be") ||
                    videoIdOrUrl.contains("youtube.com") || videoIdOrUrl.contains("maps.google")

        if (!isUrl) {
            Toast.makeText(this, "請輸入完整網址", Toast.LENGTH_SHORT).show()
            return
        }

        try {
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(videoIdOrUrl)).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
            startActivity(intent)
            DebugLog.i("MainActivity", "開啟 URL: $videoIdOrUrl")
        } catch (e: Exception) {
            Toast.makeText(this, "無法開啟", Toast.LENGTH_SHORT).show()
            DebugLog.e("MainActivity", "開啟失敗", e)
        }
    }

    private fun showYouTubeEditDialog(index: Int, currentName: String, currentVideoId: String, onSave: (String, String) -> Unit) {
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(40, 20, 40, 20)
        }

        val nameInput = EditText(this).apply {
            setText(currentName)
            hint = "自訂標題"
        }

        val videoInput = EditText(this).apply {
            setText(currentVideoId)
            hint = "YouTube 影片 ID 或完整網址"
        }

        layout.addView(nameInput)
        layout.addView(videoInput)

        AlertDialog.Builder(this)
            .setTitle("設定 YouTube $index")
            .setMessage("貼入 YouTube 完整網址")
            .setView(layout)
            .setPositiveButton("儲存") { _, _ ->
                val name = nameInput.text.toString().trim()
                val videoId = videoInput.text.toString().trim()
                if (name.isNotBlank()) {
                    onSave(name, videoId)
                    loadAndBindData()
                }
            }
            .setNegativeButton("取消", null)
            .show()
    }
}