package com.example.quicksettings

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.quicksettings.databinding.ActivitySettingsBinding
import org.json.JSONObject

class SettingsActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySettingsBinding
    private lateinit var prefs: SharedPreferences

    companion object {
        const val PREFS_NAME = "quick_settings_prefs"
        const val KEY_GRID_COLUMNS = "grid_columns"
        const val KEY_FONT_SIZE = "font_size"
        const val DEFAULT_GRID_COLUMNS = 5
        const val DEFAULT_FONT_SIZE = 12

        // 統一槽位鍵值（45個槽位）
        fun getSlotNameKey(i: Int) = "slot_name_$i"
        fun getSlotUrlKey(i: Int) = "slot_url_$i"

        // 舊的鍵值（保持向後相容）
        fun getLineMsgKey(i: Int) = "line_msg_$i"
        fun getLocNameKey(i: Int) = "loc_name_$i"
        fun getLocLatKey(i: Int) = "loc_lat_$i"
        fun getLocLngKey(i: Int) = "loc_lng_$i"
        fun getLocAddrKey(i: Int) = "loc_addr_$i"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySettingsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE)
        DebugLog.init(this)

        loadSettings()
        setupListeners()
        setupDebugSection()
    }

    private fun loadSettings() {
        // Load grid columns setting
        val gridColumns = prefs.getInt(KEY_GRID_COLUMNS, DEFAULT_GRID_COLUMNS)
        when (gridColumns) {
            3 -> binding.radio3Col.isChecked = true
            4 -> binding.radio4Col.isChecked = true
            else -> binding.radio5Col.isChecked = true
        }

        // Load font size setting
        val fontSize = prefs.getInt(KEY_FONT_SIZE, DEFAULT_FONT_SIZE)
        binding.sliderFontSize.value = fontSize.toFloat()
        binding.textFontSizeValue.text = "$fontSize SP"
    }

    private fun setupListeners() {
        binding.btnBack.setOnClickListener {
            finish()
        }

        binding.btnAbout.setOnClickListener {
            showAboutDialog()
        }

        binding.btnExportSettings.setOnClickListener {
            exportSettings()
        }

        binding.btnImportSettings.setOnClickListener {
            importSettings()
        }

        binding.btnSaveReturn.setOnClickListener {
            setResult(RESULT_OK)
            finish()
        }

        // Grid columns radio group
        binding.radioGroupGrid.setOnCheckedChangeListener { _, checkedId ->
            val columns = when (checkedId) {
                binding.radio3Col.id -> 3
                binding.radio4Col.id -> 4
                else -> 5
            }
            prefs.edit().putInt(KEY_GRID_COLUMNS, columns).apply()
            DebugLog.i("SettingsActivity", "Grid columns set to $columns")
        }

        // Font size slider
        binding.sliderFontSize.addOnChangeListener { _, value, fromUser ->
            val fontSize = value.toInt()
            binding.textFontSizeValue.text = "$fontSize SP"
            if (fromUser) {
                prefs.edit().putInt(KEY_FONT_SIZE, fontSize).apply()
                DebugLog.i("SettingsActivity", "Font size set to $fontSize SP")
            }
        }
    }

    private fun setupDebugSection() {
        binding.switchDebug.isChecked = DebugLog.isEnabled()
        updateDebugContentVisibility()

        binding.switchDebug.setOnCheckedChangeListener { _, isChecked ->
            DebugLog.setEnabled(this, isChecked)
            updateDebugContentVisibility()
            DebugLog.i("SettingsActivity", "Debug mode ${if (isChecked) "enabled" else "disabled"}")
        }

        binding.btnCopyLog.setOnClickListener {
            val logText = DebugLog.getLogText()
            if (logText.isNotEmpty()) {
                val clipboard = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                val clip = ClipData.newPlainText("Debug Log", logText)
                clipboard.setPrimaryClip(clip)
                Toast.makeText(this, "已複製到剪貼簿", Toast.LENGTH_SHORT).show()
                DebugLog.i("SettingsActivity", "Log copied to clipboard")
            } else {
                Toast.makeText(this, "沒有 Log 可複製", Toast.LENGTH_SHORT).show()
            }
        }

        binding.btnClearLog.setOnClickListener {
            DebugLog.clear()
            binding.editLog.setText("")
            Toast.makeText(this, "Log 已清除", Toast.LENGTH_SHORT).show()
            DebugLog.i("SettingsActivity", "Log cleared")
        }
    }

    private fun updateDebugContentVisibility() {
        binding.layoutDebugContent.visibility = if (binding.switchDebug.isChecked) {
            android.view.View.VISIBLE
        } else {
            android.view.View.GONE
        }
        if (binding.switchDebug.isChecked) {
            binding.editLog.setText(DebugLog.getLogText())
        }
    }

    override fun onResume() {
        super.onResume()
        if (binding.switchDebug.isChecked) {
            binding.editLog.setText(DebugLog.getLogText())
        }
    }

    override fun onPause() {
        super.onPause()
        DebugLog.saveLog(this)
    }

    private fun showAboutDialog() {
        val versionName = try {
            packageManager.getPackageInfo(packageName, 0).versionName
        } catch (e: Exception) {
            "1.0"
        }
        val dateFormat = java.text.SimpleDateFormat("yyyy-MM-dd HH:mm", java.util.Locale.getDefault())
        val buildTime = dateFormat.format(java.util.Date())

        val aboutText = """
            快速設定 v$versionName

            建置時間：$buildTime

            功能：
            • 30 個 richlink 捷徑
            • 15 個 LINE 訊息快捷
            • 7 個系統設定快捷

            適用：Xiaomi HyperOS 3
        """.trimIndent()

        androidx.appcompat.app.AlertDialog.Builder(this)
            .setTitle("關於本機")
            .setMessage(aboutText)
            .setPositiveButton("確定", null)
            .show()
    }

    private fun exportSettings() {
        try {
            val data = JSONObject()

            // LINE 訊息 1-15
            val lineMsgs = JSONObject()
            for (i in 1..15) {
                lineMsgs.put("msg_$i", prefs.getString(getLineMsgKey(i), "") ?: "")
            }
            data.put("line_messages", lineMsgs)

            // 地點（保留匯出結構）
            val locations = JSONObject()
            for (i in 1..10) {
                val loc = JSONObject()
                loc.put("name", prefs.getString(getLocNameKey(i), "") ?: "")
                loc.put("lat", prefs.getString(getLocLatKey(i), "") ?: "")
                loc.put("lng", prefs.getString(getLocLngKey(i), "") ?: "")
                loc.put("addr", prefs.getString(getLocAddrKey(i), "") ?: "")
                locations.put("loc_$i", loc)
            }
            data.put("locations", locations)

            // richlink 1-30
            val youtube = JSONObject()
            for (i in 1..30) {
                val yt = JSONObject()
                yt.put("name", prefs.getString("youtube_name_$i", "") ?: "")
                yt.put("id", prefs.getString("youtube_id_$i", "") ?: "")
                youtube.put("yt_$i", yt)
            }
            data.put("youtube", youtube)

            // 複製到剪貼簿
            val clipboard = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
            val clip = ClipData.newPlainText("QuickSettings Export", data.toString(2))
            clipboard.setPrimaryClip(clip)

            Toast.makeText(this, "已複製到剪貼簿（JSON格式）", Toast.LENGTH_SHORT).show()
            DebugLog.i("SettingsActivity", "Settings exported to clipboard")
        } catch (e: Exception) {
            Toast.makeText(this, "匯出失敗", Toast.LENGTH_SHORT).show()
            DebugLog.e("SettingsActivity", "Export failed", e)
        }
    }

    private fun importSettings() {
        try {
            val clipboard = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
            val clipData = clipboard.primaryClip
            if (clipData == null || clipData.itemCount == 0) {
                Toast.makeText(this, "剪貼簿是空的", Toast.LENGTH_SHORT).show()
                return
            }
            val jsonText = clipData.getItemAt(0).text.toString()
            val data = JSONObject(jsonText)

            // LINE 訊息
            val lineMsgs = data.optJSONObject("line_messages")
            if (lineMsgs != null) {
                for (i in 1..15) {
                    val msg = lineMsgs.optString("msg_$i", "")
                    prefs.edit().putString(getLineMsgKey(i), msg).apply()
                }
            }

            // 地點
            val locations = data.optJSONObject("locations")
            if (locations != null) {
                for (i in 1..10) {
                    val loc = locations.optJSONObject("loc_$i")
                    if (loc != null) {
                        prefs.edit()
                            .putString(getLocNameKey(i), loc.optString("name", ""))
                            .putString(getLocLatKey(i), loc.optString("lat", ""))
                            .putString(getLocLngKey(i), loc.optString("lng", ""))
                            .putString(getLocAddrKey(i), loc.optString("addr", ""))
                            .apply()
                    }
                }
            }

            // richlink
            val youtube = data.optJSONObject("youtube")
            if (youtube != null) {
                for (i in 1..30) {
                    val yt = youtube.optJSONObject("yt_$i")
                    if (yt != null) {
                        prefs.edit()
                            .putString("youtube_name_$i", yt.optString("name", ""))
                            .putString("youtube_id_$i", yt.optString("id", ""))
                            .apply()
                    }
                }
            }

            Toast.makeText(this, "已從剪貼簿匯入設定", Toast.LENGTH_SHORT).show()
            DebugLog.i("SettingsActivity", "Settings imported from clipboard")
        } catch (e: Exception) {
            Toast.makeText(this, "匯入失敗: ${e.message}", Toast.LENGTH_SHORT).show()
            DebugLog.e("SettingsActivity", "Import failed", e)
        }
    }
}