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
import androidx.core.content.FileProvider
import com.example.quicksettings.databinding.ActivitySettingsBinding
import org.json.JSONObject
import java.io.File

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

        binding.btnExportSettings.setOnClickListener {
            exportSettings()
        }

        binding.btnInstallApk.setOnClickListener {
            installApkToPhone()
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
            • 10 個 YouTube 捷徑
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

    private fun exportSettings() {
        try {
            val data = JSONObject()

            // LINE 訊息
            val lineMsgs = JSONObject()
            for (i in 1..10) {
                lineMsgs.put("msg_$i", prefs.getString(getLineMsgKey(i), "") ?: "")
            }
            data.put("line_messages", lineMsgs)

            // 地點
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

            // YouTube
            val youtube = JSONObject()
            for (i in 1..10) {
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

    private fun installApkToPhone() {
        try {
            val apkFile = File(cacheDir, "app-debug.apk")

            // 如果快取中沒有，下載最新
            if (!apkFile.exists() || apkFile.length() == 0L) {
                // 複製 APK 到快取
                val srcApk = File(filesDir.parent, "app/build/outputs/apk/debug/app-debug.apk")
                if (srcApk.exists()) {
                    srcApk.copyTo(apkFile, overwrite = true)
                } else {
                    Toast.makeText(this, "APK 不存在，請先建置", Toast.LENGTH_SHORT).show()
                    return
                }
            }

            val apkUri = FileProvider.getUriForFile(
                this,
                "${packageName}.fileprovider",
                apkFile
            )

            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                type = "application/vnd.android.package-archive"
                putExtra(Intent.EXTRA_STREAM, apkUri)
                addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
            }

            startActivity(Intent.createChooser(shareIntent, "安裝到手機"))

        } catch (e: Exception) {
            Toast.makeText(this, "無法分享 APK: ${e.message}", Toast.LENGTH_LONG).show()
            DebugLog.e("SettingsActivity", "Install share failed", e)
        }
    }
}