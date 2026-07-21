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
        private const val REQUEST_SETTINGS = 1002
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
        // 遷移舊格式資料到新格式（如果還沒遷移過）
        migrateOldDataIfNeeded()

        // 統一槽位 1-45
        // 1-30: YouTube/richlink
        // 31-45: LINE 訊息
        val slots = (1..45).map { i ->
            val name = prefs.getString(SettingsActivity.getSlotNameKey(i), getDefaultSlotName(i)) ?: getDefaultSlotName(i)
            val url = prefs.getString(SettingsActivity.getSlotUrlKey(i), "") ?: ""
            SlotData(name, url)
        }

        // 更新 UI - YouTube 1-30
        binding.textYoutube1.text = slots[0].displayText
        binding.textYoutube2.text = slots[1].displayText
        binding.textYoutube3.text = slots[2].displayText
        binding.textYoutube4.text = slots[3].displayText
        binding.textYoutube5.text = slots[4].displayText
        binding.textYoutube6.text = slots[5].displayText
        binding.textYoutube7.text = slots[6].displayText
        binding.textYoutube8.text = slots[7].displayText
        binding.textYoutube9.text = slots[8].displayText
        binding.textYoutube10.text = slots[9].displayText
        binding.textYoutube11.text = slots[10].displayText
        binding.textYoutube12.text = slots[11].displayText
        binding.textYoutube13.text = slots[12].displayText
        binding.textYoutube14.text = slots[13].displayText
        binding.textYoutube15.text = slots[14].displayText
        binding.textYoutube16.text = slots[15].displayText
        binding.textYoutube17.text = slots[16].displayText
        binding.textYoutube18.text = slots[17].displayText
        binding.textYoutube19.text = slots[18].displayText
        binding.textYoutube20.text = slots[19].displayText
        binding.textYoutube21.text = slots[20].displayText
        binding.textYoutube22.text = slots[21].displayText
        binding.textYoutube23.text = slots[22].displayText
        binding.textYoutube24.text = slots[23].displayText
        binding.textYoutube25.text = slots[24].displayText
        binding.textYoutube26.text = slots[25].displayText
        binding.textYoutube27.text = slots[26].displayText
        binding.textYoutube28.text = slots[27].displayText
        binding.textYoutube29.text = slots[28].displayText
        binding.textYoutube30.text = slots[29].displayText

        // 更新 UI - LINE 訊息 1-15 (slot 31-45)
        binding.textLineMsg1.text = slots[30].displayText
        binding.textLineMsg2.text = slots[31].displayText
        binding.textLineMsg3.text = slots[32].displayText
        binding.textLineMsg4.text = slots[33].displayText
        binding.textLineMsg5.text = slots[34].displayText
        binding.textLineMsg6.text = slots[35].displayText
        binding.textLineMsg7.text = slots[36].displayText
        binding.textLineMsg8.text = slots[37].displayText
        binding.textLineMsg9.text = slots[38].displayText
        binding.textLineMsg10.text = slots[39].displayText
        binding.textLineMsg11.text = slots[40].displayText
        binding.textLineMsg12.text = slots[41].displayText
        binding.textLineMsg13.text = slots[42].displayText
        binding.textLineMsg14.text = slots[43].displayText
        binding.textLineMsg15.text = slots[44].displayText

        // 更新熱點文字
        updateHotspotText()

        // 套用檢視設定
        applyViewSettings()

        // 設定點擊事件
        setupClickListeners(slots)
    }

    data class SlotData(val name: String, val url: String) {
        val isLineMsg: Boolean get() = name.isNotBlank() && url.isBlank()
        val isRichlink: Boolean get() = name.isNotBlank() && url.isNotBlank()
        val displayText: String get() = name.ifBlank { "" }
    }

    private fun applyViewSettings() {
        try {
            val gridColumns = prefs.getInt(SettingsActivity.KEY_GRID_COLUMNS, SettingsActivity.DEFAULT_GRID_COLUMNS)
            val fontSize = prefs.getInt(SettingsActivity.KEY_FONT_SIZE, SettingsActivity.DEFAULT_FONT_SIZE).toFloat()

            // 設定 GridLayout 行數
            binding.gridLayout.columnCount = gridColumns

            // 設定所有文字尺寸 - 使用 binding 直接取得 view
            setFontSizeForAllCards(fontSize)
        } catch (e: Exception) {
            DebugLog.e("MainActivity", "applyViewSettings failed", e)
        }
    }

    private fun setFontSizeForAllCards(fontSize: Float) {
        // YouTube cards - 直接使用 binding
        binding.textYoutube1.textSize = fontSize
        binding.textYoutube2.textSize = fontSize
        binding.textYoutube3.textSize = fontSize
        binding.textYoutube4.textSize = fontSize
        binding.textYoutube5.textSize = fontSize
        binding.textYoutube6.textSize = fontSize
        binding.textYoutube7.textSize = fontSize
        binding.textYoutube8.textSize = fontSize
        binding.textYoutube9.textSize = fontSize
        binding.textYoutube10.textSize = fontSize
        binding.textYoutube11.textSize = fontSize
        binding.textYoutube12.textSize = fontSize
        binding.textYoutube13.textSize = fontSize
        binding.textYoutube14.textSize = fontSize
        binding.textYoutube15.textSize = fontSize
        binding.textYoutube16.textSize = fontSize
        binding.textYoutube17.textSize = fontSize
        binding.textYoutube18.textSize = fontSize
        binding.textYoutube19.textSize = fontSize
        binding.textYoutube20.textSize = fontSize
        binding.textYoutube21.textSize = fontSize
        binding.textYoutube22.textSize = fontSize
        binding.textYoutube23.textSize = fontSize
        binding.textYoutube24.textSize = fontSize
        binding.textYoutube25.textSize = fontSize
        binding.textYoutube26.textSize = fontSize
        binding.textYoutube27.textSize = fontSize
        binding.textYoutube28.textSize = fontSize
        binding.textYoutube29.textSize = fontSize
        binding.textYoutube30.textSize = fontSize

        // LINE message cards
        binding.textLineMsg1.textSize = fontSize
        binding.textLineMsg2.textSize = fontSize
        binding.textLineMsg3.textSize = fontSize
        binding.textLineMsg4.textSize = fontSize
        binding.textLineMsg5.textSize = fontSize
        binding.textLineMsg6.textSize = fontSize
        binding.textLineMsg7.textSize = fontSize
        binding.textLineMsg8.textSize = fontSize
        binding.textLineMsg9.textSize = fontSize
        binding.textLineMsg10.textSize = fontSize
        binding.textLineMsg11.textSize = fontSize
        binding.textLineMsg12.textSize = fontSize
        binding.textLineMsg13.textSize = fontSize
        binding.textLineMsg14.textSize = fontSize
        binding.textLineMsg15.textSize = fontSize
    }

    private fun setupClickListeners(slots: List<SlotData>) {
        // YouTube 按鈕 (slot 1-30) - 統一處理
        for (i in 1..30) {
            val slotIndex = i - 1
            val cardId = resources.getIdentifier("cardYoutube$i", "id", packageName)
            val card = binding.root.findViewById<androidx.cardview.widget.CardView>(cardId)
            card?.setOnClickListener {
                if (editMode) handleCardClick("cardYoutube_$i", "slot", i)
                else handleSlotClick(slots[slotIndex])
            }
            card?.setOnLongClickListener {
                showSlotEditDialog(i, slots[slotIndex]) { name, url -> saveSlot(i, name, url) }
                true
            }
        }

        // LINE 訊息按鈕 (slot 31-45) - 統一處理
        for (i in 31..45) {
            val slotIndex = i - 1
            val lineIndex = i - 30  // 1-15
            val cardId = resources.getIdentifier("cardLineMsg$lineIndex", "id", packageName)
            val card = binding.root.findViewById<androidx.cardview.widget.CardView>(cardId)
            card?.setOnClickListener {
                if (editMode) handleCardClick("cardLineMsg_$lineIndex", "slot", i)
                else handleSlotClick(slots[slotIndex])
            }
            card?.setOnLongClickListener {
                showSlotEditDialog(i, slots[slotIndex]) { name, url -> saveSlot(i, name, url) }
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

    // 處理統一槽位的點擊
    private fun handleSlotClick(slot: SlotData) {
        when {
            slot.isRichlink -> openYouTube(slot.url)
            slot.isLineMsg -> sendLineMsg(slot.name)
            else -> Toast.makeText(this, "請先長按設定內容", Toast.LENGTH_SHORT).show()
        }
    }

    // 儲存統一槽位
    private fun saveSlot(index: Int, name: String, url: String) {
        prefs.edit()
            .putString(SettingsActivity.getSlotNameKey(index), name)
            .putString(SettingsActivity.getSlotUrlKey(index), url)
            .apply()
        DebugLog.i("MainActivity", "Slot $index saved: $name | $url")
        notifyGridWidgets()
    }

    // 統一編輯對話框
    private fun showSlotEditDialog(index: Int, slot: SlotData, onSave: (String, String) -> Unit) {
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(40, 20, 40, 20)
        }

        val nameInput = EditText(this).apply {
            setText(slot.name)
            hint = "名稱/訊息"
        }
        val urlInput = EditText(this).apply {
            setText(slot.url)
            hint = "URL (留空為 LINE 訊息)"
        }

        layout.addView(nameInput)
        layout.addView(urlInput)

        AlertDialog.Builder(this)
            .setTitle("設定捷徑 ${index}")
            .setMessage("名稱：LINE 訊息\n名稱 + URL：richlink")
            .setView(layout)
            .setPositiveButton("儲存") { _, _ ->
                val name = nameInput.text.toString().trim()
                val url = urlInput.text.toString().trim()
                onSave(name, url)
                loadAndBindData()
            }
            .setNegativeButton("取消", null)
            .show()
    }

    private fun openSettings() {
        startActivityForResult(Intent(this, SettingsActivity::class.java), REQUEST_SETTINGS)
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
            val firstCardId = firstSelectedCard!!
            val slot1Index = getSlotIndexFromCardId(firstCardId)
            val slot2Index = getSlotIndexFromCardId(cardId)
            if (slot1Index > 0 && slot2Index > 0) {
                swapCards(slot1Index, slot2Index)
            }
            // Stay in edit mode for continuous swapping
            firstSelectedCard = null
            selectedCards.clear()
            updateCardSelectionUI()
        }
    }

    // 從卡片 ID 轉換為槽位索引
    private fun getSlotIndexFromCardId(cardId: String): Int {
        return when {
            cardId.startsWith("cardYoutube_") -> {
                val num = cardId.substringAfter("cardYoutube_").toIntOrNull() ?: 0
                num  // slot 1-30
            }
            cardId.startsWith("cardLineMsg_") -> {
                val num = cardId.substringAfter("cardLineMsg_").toIntOrNull() ?: 0
                30 + num  // slot 31-45
            }
            else -> 0
        }
    }

    // 統一的 swapCards - 所有槽位都可以交換
    private fun swapCards(slot1Index: Int, slot2Index: Int) {
        val name1 = prefs.getString(SettingsActivity.getSlotNameKey(slot1Index), "") ?: ""
        val url1 = prefs.getString(SettingsActivity.getSlotUrlKey(slot1Index), "") ?: ""
        val name2 = prefs.getString(SettingsActivity.getSlotNameKey(slot2Index), "") ?: ""
        val url2 = prefs.getString(SettingsActivity.getSlotUrlKey(slot2Index), "") ?: ""

        prefs.edit()
            .putString(SettingsActivity.getSlotNameKey(slot1Index), name2)
            .putString(SettingsActivity.getSlotUrlKey(slot1Index), url2)
            .putString(SettingsActivity.getSlotNameKey(slot2Index), name1)
            .putString(SettingsActivity.getSlotUrlKey(slot2Index), url1)
            .apply()

        DebugLog.i("MainActivity", "Swapped slot $slot1Index with slot $slot2Index")
        loadAndBindData()
        notifyGridWidgets()
    }

    // 通知所有 5x5 網格 Widget 更新
    private fun notifyGridWidgets() {
        val appWidgetManager = AppWidgetManager.getInstance(this)
        val gridProvider = ComponentName(this, com.example.quicksettings.widget.Grid25WidgetProvider::class.java)
        val gridWidgetIds = appWidgetManager.getAppWidgetIds(gridProvider)
        if (gridWidgetIds.isNotEmpty()) {
            val intent = Intent(AppWidgetManager.ACTION_APPWIDGET_UPDATE).apply {
                component = gridProvider
                putExtra(AppWidgetManager.EXTRA_APPWIDGET_IDS, gridWidgetIds)
            }
            sendBroadcast(intent)
            DebugLog.i("MainActivity", "Notified ${gridWidgetIds.size} grid widgets to update")
        }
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
        if (requestCode == REQUEST_SETTINGS && resultCode == RESULT_OK) {
            recreate()
            return
        }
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

    // 遷移舊格式資料到新格式（如果還沒遷移過）
    private fun migrateOldDataIfNeeded() {
        val migrated = prefs.getBoolean("data_migrated_to_slots", false)
        if (migrated) return

        val editor = prefs.edit()

        // 遷移 LINE 訊息 (line_msg_1-15 -> slot_name_31-45)
        for (i in 1..15) {
            val oldKey = "line_msg_$i"
            val newNameKey = SettingsActivity.getSlotNameKey(30 + i)
            val oldValue = prefs.getString(oldKey, null)
            if (oldValue != null && oldValue.isNotBlank()) {
                editor.putString(newNameKey, oldValue)
                DebugLog.i("MainActivity", "Migrated line_msg_$i -> $newNameKey: $oldValue")
            }
        }

        // 遷移 YouTube 名稱 (youtube_name_1-30 -> slot_name_1-30)
        for (i in 1..30) {
            val oldNameKey = "youtube_name_$i"
            val oldIdKey = "youtube_id_$i"
            val newNameKey = SettingsActivity.getSlotNameKey(i)
            val newUrlKey = SettingsActivity.getSlotUrlKey(i)
            val oldName = prefs.getString(oldNameKey, null)
            val oldId = prefs.getString(oldIdKey, null)
            if (oldName != null && oldName.isNotBlank()) {
                editor.putString(newNameKey, oldName)
                if (oldId.isNullOrBlank()) {
                    editor.putString(newUrlKey, "")
                } else {
                    editor.putString(newUrlKey, oldId)
                }
                DebugLog.i("MainActivity", "Migrated youtube_$i -> slot $i: $oldName / $oldId")
            }
        }

        editor.putBoolean("data_migrated_to_slots", true)
        editor.apply()
    }

    // 統一槽位預設值（1-30 YouTube, 31-45 LINE）
    private fun getDefaultSlotName(i: Int) = when(i) {
        1 -> "richlink 1"
        2 -> "richlink 2"
        3 -> "richlink 3"
        4 -> "richlink 4"
        5 -> "richlink 5"
        6 -> "richlink 6"
        7 -> "richlink 7"
        8 -> "richlink 8"
        9 -> "richlink 9"
        10 -> "richlink 10"
        11 -> "richlink 11"
        12 -> "richlink 12"
        13 -> "richlink 13"
        14 -> "richlink 14"
        15 -> "richlink 15"
        16 -> "richlink 16"
        17 -> "richlink 17"
        18 -> "richlink 18"
        19 -> "richlink 19"
        20 -> "richlink 20"
        21 -> "richlink 21"
        22 -> "richlink 22"
        23 -> "richlink 23"
        24 -> "richlink 24"
        25 -> "richlink 25"
        26 -> "richlink 26"
        27 -> "richlink 27"
        28 -> "richlink 28"
        29 -> "richlink 29"
        30 -> "richlink 30"
        31 -> "請幫我開門"  // LINE
        32 -> "我到了"     // LINE
        33 -> "訊息33"
        34 -> "訊息34"
        35 -> "訊息35"
        36 -> "訊息36"
        37 -> "訊息37"
        38 -> "訊息38"
        39 -> "訊息39"
        40 -> "訊息40"
        41 -> "訊息41"
        42 -> "訊息42"
        43 -> "訊息43"
        44 -> "訊息44"
        45 -> "訊息45"
        else -> "slot $i"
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
}