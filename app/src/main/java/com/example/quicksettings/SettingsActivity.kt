package com.example.quicksettings

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.quicksettings.databinding.ActivitySettingsBinding

class SettingsActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySettingsBinding
    private lateinit var prefs: SharedPreferences

    companion object {
        const val PREFS_NAME = "quick_settings_prefs"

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
        // Settings page now uses long-press on main screen to edit
        // Only Debug mode and About are available here
    }

    private fun setupListeners() {
        binding.btnSave.setOnClickListener {
            saveSettings()
        }

        binding.btnBack.setOnClickListener {
            finish()
        }

        binding.btnAbout.setOnClickListener {
            showAboutDialog()
        }
    }

    private fun setupDebugSection() {
        // 初始化 Debug 開關狀態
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
        // 如果開啟，刷新 Log 顯示
        if (binding.switchDebug.isChecked) {
            binding.editLog.setText(DebugLog.getLogText())
        }
    }

    override fun onResume() {
        super.onResume()
        // 如果 Debug 模式開啟，刷新 Log
        if (binding.switchDebug.isChecked) {
            binding.editLog.setText(DebugLog.getLogText())
        }
    }

    override fun onPause() {
        super.onPause()
        // 離開時保存 Log
        DebugLog.saveLog(this)
    }


    private fun saveSettings() {
        // Settings are now edited via long-press on main screen
        // This button is kept for compatibility but does nothing
        Toast.makeText(this, "編輯請長按主畫面按鈕", Toast.LENGTH_SHORT).show()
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
            • 10 個 LINE 訊息快捷
            • 10 個地點捷徑
            • 7 個系統設定快捷

            適用：Xiaomi HyperOS 3
        """.trimIndent()

        androidx.appcompat.app.AlertDialog.Builder(this)
            .setTitle("關於本機")
            .setMessage(aboutText)
            .setPositiveButton("確定", null)
            .show()
    }
}