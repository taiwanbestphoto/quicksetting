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

    private var editMode = false
    private var firstSelectedCard: String? = null
    private var selectedCards = mutableSetOf<String>()

    data class Location(val name: String, val lat: Double, val lng: Double, val address: String = "")

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        prefs = getSharedPreferences(SettingsActivity.PREFS_NAME, MODE_PRIVATE)
        DebugLog.init(this)
        DebugLog.i("MainActivity", "App started")

        setupVersionInfo()
        setupEditModeButton()
        loadAndBindData()
    }

    private fun setupEditModeButton() {
        binding.btnEditMode.setOnClickListener {
            toggleEditMode()
        }
    }

    override fun onResume() {
        super.onResume()
        loadAndBindData()
    }

    private fun loadAndBindData() {
        // LINE 訊息 1-15
        val lineMsgs = (1..15).map { i ->
            prefs.getString(SettingsActivity.getLineMsgKey(i), getDefaultLineMsg(i)) ?: getDefaultLineMsg(i)
        }

        // YouTube 1-30 (名稱 + 影片ID)
        val youtubeSlots = (1..30).map { i ->
            val name = prefs.getString("youtube_name_$i", "richlink $i") ?: "richlink $i"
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
        binding.textLineMsg11.text = lineMsgs[10]
        binding.textLineMsg12.text = lineMsgs[11]
        binding.textLineMsg13.text = lineMsgs[12]
        binding.textLineMsg14.text = lineMsgs[13]
        binding.textLineMsg15.text = lineMsgs[14]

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
        binding.textYoutube11.text = youtubeSlots[10].first
        binding.textYoutube12.text = youtubeSlots[11].first
        binding.textYoutube13.text = youtubeSlots[12].first
        binding.textYoutube14.text = youtubeSlots[13].first
        binding.textYoutube15.text = youtubeSlots[14].first
        binding.textYoutube16.text = youtubeSlots[15].first
        binding.textYoutube17.text = youtubeSlots[16].first
        binding.textYoutube18.text = youtubeSlots[17].first
        binding.textYoutube19.text = youtubeSlots[18].first
        binding.textYoutube20.text = youtubeSlots[19].first
        binding.textYoutube21.text = youtubeSlots[20].first
        binding.textYoutube22.text = youtubeSlots[21].first
        binding.textYoutube23.text = youtubeSlots[22].first
        binding.textYoutube24.text = youtubeSlots[23].first
        binding.textYoutube25.text = youtubeSlots[24].first
        binding.textYoutube26.text = youtubeSlots[25].first
        binding.textYoutube27.text = youtubeSlots[26].first
        binding.textYoutube28.text = youtubeSlots[27].first
        binding.textYoutube29.text = youtubeSlots[28].first
        binding.textYoutube30.text = youtubeSlots[29].first

        // 更新熱點文字
        updateHotspotText()

        // 設定點擊事件
        setupClickListeners(lineMsgs, youtubeSlots)
    }

    private fun setupClickListeners(lineMsgs: List<String>, youtubeSlots: List<Pair<String, String>>) {
        // LINE 訊息按鈕 - 編輯模式選取，否則發送，長按修改
        binding.cardLineMsg1.setOnClickListener { if (editMode) handleCardClick("cardLineMsg_1", "cardLineMsg", 1) else sendLineMsg(lineMsgs[0]) }
        binding.cardLineMsg1.setOnLongClickListener { showEditDialog(1, lineMsgs[0], "LINE訊息") { msg -> saveLineMsg(1, msg) }; true }
        binding.cardLineMsg2.setOnClickListener { if (editMode) handleCardClick("cardLineMsg_2", "cardLineMsg", 2) else sendLineMsg(lineMsgs[1]) }
        binding.cardLineMsg2.setOnLongClickListener { showEditDialog(2, lineMsgs[1], "LINE訊息") { msg -> saveLineMsg(2, msg) }; true }
        binding.cardLineMsg3.setOnClickListener { if (editMode) handleCardClick("cardLineMsg_3", "cardLineMsg", 3) else sendLineMsg(lineMsgs[2]) }
        binding.cardLineMsg3.setOnLongClickListener { showEditDialog(3, lineMsgs[2], "LINE訊息") { msg -> saveLineMsg(3, msg) }; true }
        binding.cardLineMsg4.setOnClickListener { if (editMode) handleCardClick("cardLineMsg_4", "cardLineMsg", 4) else sendLineMsg(lineMsgs[3]) }
        binding.cardLineMsg4.setOnLongClickListener { showEditDialog(4, lineMsgs[3], "LINE訊息") { msg -> saveLineMsg(4, msg) }; true }
        binding.cardLineMsg5.setOnClickListener { if (editMode) handleCardClick("cardLineMsg_5", "cardLineMsg", 5) else sendLineMsg(lineMsgs[4]) }
        binding.cardLineMsg5.setOnLongClickListener { showEditDialog(5, lineMsgs[4], "LINE訊息") { msg -> saveLineMsg(5, msg) }; true }
        binding.cardLineMsg6.setOnClickListener { if (editMode) handleCardClick("cardLineMsg_6", "cardLineMsg", 6) else sendLineMsg(lineMsgs[5]) }
        binding.cardLineMsg6.setOnLongClickListener { showEditDialog(6, lineMsgs[5], "LINE訊息") { msg -> saveLineMsg(6, msg) }; true }
        binding.cardLineMsg7.setOnClickListener { if (editMode) handleCardClick("cardLineMsg_7", "cardLineMsg", 7) else sendLineMsg(lineMsgs[6]) }
        binding.cardLineMsg7.setOnLongClickListener { showEditDialog(7, lineMsgs[6], "LINE訊息") { msg -> saveLineMsg(7, msg) }; true }
        binding.cardLineMsg8.setOnClickListener { if (editMode) handleCardClick("cardLineMsg_8", "cardLineMsg", 8) else sendLineMsg(lineMsgs[7]) }
        binding.cardLineMsg8.setOnLongClickListener { showEditDialog(8, lineMsgs[7], "LINE訊息") { msg -> saveLineMsg(8, msg) }; true }
        binding.cardLineMsg9.setOnClickListener { if (editMode) handleCardClick("cardLineMsg_9", "cardLineMsg", 9) else sendLineMsg(lineMsgs[8]) }
        binding.cardLineMsg9.setOnLongClickListener { showEditDialog(9, lineMsgs[8], "LINE訊息") { msg -> saveLineMsg(9, msg) }; true }
        binding.cardLineMsg10.setOnClickListener { if (editMode) handleCardClick("cardLineMsg_10", "cardLineMsg", 10) else sendLineMsg(lineMsgs[9]) }
        binding.cardLineMsg10.setOnLongClickListener { showEditDialog(10, lineMsgs[9], "LINE訊息") { msg -> saveLineMsg(10, msg) }; true }
        binding.cardLineMsg11.setOnClickListener { if (editMode) handleCardClick("cardLineMsg_11", "cardLineMsg", 11) else sendLineMsg(lineMsgs[10]) }
        binding.cardLineMsg11.setOnLongClickListener { showEditDialog(11, lineMsgs[10], "LINE訊息") { msg -> saveLineMsg(11, msg) }; true }
        binding.cardLineMsg12.setOnClickListener { if (editMode) handleCardClick("cardLineMsg_12", "cardLineMsg", 12) else sendLineMsg(lineMsgs[11]) }
        binding.cardLineMsg12.setOnLongClickListener { showEditDialog(12, lineMsgs[11], "LINE訊息") { msg -> saveLineMsg(12, msg) }; true }
        binding.cardLineMsg13.setOnClickListener { if (editMode) handleCardClick("cardLineMsg_13", "cardLineMsg", 13) else sendLineMsg(lineMsgs[12]) }
        binding.cardLineMsg13.setOnLongClickListener { showEditDialog(13, lineMsgs[12], "LINE訊息") { msg -> saveLineMsg(13, msg) }; true }
        binding.cardLineMsg14.setOnClickListener { if (editMode) handleCardClick("cardLineMsg_14", "cardLineMsg", 14) else sendLineMsg(lineMsgs[13]) }
        binding.cardLineMsg14.setOnLongClickListener { showEditDialog(14, lineMsgs[13], "LINE訊息") { msg -> saveLineMsg(14, msg) }; true }
        binding.cardLineMsg15.setOnClickListener { if (editMode) handleCardClick("cardLineMsg_15", "cardLineMsg", 15) else sendLineMsg(lineMsgs[14]) }
        binding.cardLineMsg15.setOnLongClickListener { showEditDialog(15, lineMsgs[14], "LINE訊息") { msg -> saveLineMsg(15, msg) }; true }

        // YouTube 按鈕 - 編輯模式選取，否則開啟，長按修改
        for (i in 1..30) {
            val index = i - 1
            val cardId = resources.getIdentifier("cardYoutube$i", "id", packageName)
            val card = binding.root.findViewById<androidx.cardview.widget.CardView>(cardId)
            card?.setOnClickListener {
                if (editMode) handleCardClick("cardYoutube_$i", "cardYoutube", i)
                else openYouTube(youtubeSlots[index].second)
            }
            card?.setOnLongClickListener {
                showYouTubeEditDialog(i, youtubeSlots[index].first, youtubeSlots[index].second) { name, id -> saveYouTube(i, name, id) }
                true
            }
        }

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

    private fun toggleEditMode() {
        editMode = !editMode
        selectedCards.clear()
        firstSelectedCard = null
        binding.btnEditMode.text = if (editMode) "完成" else "編輯"
        updateCardSelectionUI()
    }

    private fun updateCardSelectionUI() {
        // Reset all cards to normal state
        for (i in 1..15) {
            val cardId = resources.getIdentifier("cardLineMsg$i", "id", packageName)
            binding.root.findViewById<com.google.android.material.card.MaterialCardView>(cardId)?.strokeWidth = 0
        }
        for (i in 1..30) {
            val cardId = resources.getIdentifier("cardYoutube$i", "id", packageName)
            binding.root.findViewById<com.google.android.material.card.MaterialCardView>(cardId)?.strokeWidth = 0
        }
        // Highlight selected cards
        for (cardId in selectedCards) {
            binding.root.findViewById<com.google.android.material.card.MaterialCardView>(resources.getIdentifier(cardId, "id", packageName))?.strokeWidth = 4
        }
    }

    private fun handleCardClick(cardId: String, type: String, index: Int) {
        if (!editMode) return

        if (firstSelectedCard == null) {
            // First selection
            firstSelectedCard = cardId
            selectedCards.add(cardId)
            updateCardSelectionUI()
        } else if (firstSelectedCard == cardId) {
            // Clicking same card - deselect
            firstSelectedCard = null
            selectedCards.remove(cardId)
            updateCardSelectionUI()
        } else {
            // Second selection - swap
            val firstType = firstSelectedCard!!.substringBeforeLast("_")
            val firstIndex = firstSelectedCard!!.substringAfterLast("_").toIntOrNull() ?: 0
            swapCards(firstType, firstIndex, type, index)
            firstSelectedCard = null
            selectedCards.clear()
            editMode = false
            binding.btnEditMode.text = "編輯"
            updateCardSelectionUI()
        }
    }

    private fun swapCards(type1: String, index1: Int, type2: String, index2: Int) {
        when {
            type1 == "cardLineMsg" && type2 == "cardLineMsg" -> {
                val msg1 = prefs.getString(SettingsActivity.getLineMsgKey(index1), "") ?: ""
                val msg2 = prefs.getString(SettingsActivity.getLineMsgKey(index2), "") ?: ""
                prefs.edit()
                    .putString(SettingsActivity.getLineMsgKey(index1), msg2)
                    .putString(SettingsActivity.getLineMsgKey(index2), msg1)
                    .apply()
            }
            type1 == "cardYoutube" && type2 == "cardYoutube" -> {
                val name1 = prefs.getString("youtube_name_$index1", "") ?: ""
                val id1 = prefs.getString("youtube_id_$index1", "") ?: ""
                val name2 = prefs.getString("youtube_name_$index2", "") ?: ""
                val id2 = prefs.getString("youtube_id_$index2", "") ?: ""
                prefs.edit()
                    .putString("youtube_name_$index1", name2)
                    .putString("youtube_id_$index1", id2)
                    .putString("youtube_name_$index2", name1)
                    .putString("youtube_id_$index2", id1)
                    .apply()
            }
        }
        loadAndBindData()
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
            .setTitle("設定 richlink $index")
            .setMessage("貼入 richlink 完整網址")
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