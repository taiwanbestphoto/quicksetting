package com.example.quicksettings.widget

import android.app.Activity
import android.appwidget.AppWidgetManager
import android.content.Intent
import android.graphics.Color
import android.os.Bundle
import android.widget.RadioButton
import com.example.quicksettings.R
import com.example.quicksettings.SettingsActivity

class WidgetConfigActivity : Activity() {

    private var appWidgetId = AppWidgetManager.INVALID_APPWIDGET_ID

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setResult(RESULT_CANCELED)

        appWidgetId = intent?.extras?.getInt(AppWidgetManager.EXTRA_APPWIDGET_ID, AppWidgetManager.INVALID_APPWIDGET_ID)
            ?: AppWidgetManager.INVALID_APPWIDGET_ID

        setContentView(R.layout.widget_config)

        val prefs = getSharedPreferences(SettingsActivity.PREFS_NAME, MODE_PRIVATE)

        // 更新 45 個槽位的文字和顏色
        for (i in 1..45) {
            val radioId = resources.getIdentifier("radioS$i", "id", packageName)
            if (radioId != 0) {
                val radioButton = findViewById<RadioButton>(radioId)
                val name = prefs.getString(SettingsActivity.getSlotNameKey(i), "slot $i") ?: "slot $i"
                val url = prefs.getString(SettingsActivity.getSlotUrlKey(i), "") ?: ""
                radioButton.text = name.ifBlank { "slot $i" }
                // 沒 URL 的是 LINE 訊息，用綠色顯示
                if (name.isNotBlank() && url.isBlank()) {
                    radioButton.setTextColor(Color.parseColor("#4CAF50"))
                } else {
                    radioButton.setTextColor(Color.BLACK)
                }
            }
        }

        // 確認按鈕
        findViewById<com.google.android.material.button.MaterialButton>(R.id.btnConfirm).setOnClickListener { confirmSelection() }
    }

    private fun confirmSelection() {
        // 檢查 45 個槽位
        for (i in 1..45) {
            val radioId = resources.getIdentifier("radioS$i", "id", packageName)
            if (radioId != 0 && findViewById<RadioButton>(radioId).isChecked) {
                val selectedType = if (i <= 30) "youtube_$i" else "line_msg_${i - 30}"

                saveAndFinish(selectedType)
                return
            }
        }

        // 檢查系統設定
        val systemTypes = listOf(
            R.id.radioDeveloper to FlexWidgetProvider.TYPE_DEVELOPER,
            R.id.radioNavigation to FlexWidgetProvider.TYPE_NAVIGATION,
            R.id.radioAccessibility to FlexWidgetProvider.TYPE_ACCESSIBILITY,
            R.id.radioBacktap to FlexWidgetProvider.TYPE_BACKTAP,
            R.id.radioHotspot to FlexWidgetProvider.TYPE_HOTSPOT,
            R.id.radioGrid25 to FlexWidgetProvider.TYPE_GRID_25
        )
        for ((radioId, widgetType) in systemTypes) {
            if (findViewById<RadioButton>(radioId).isChecked) {
                saveAndFinish(widgetType)
                return
            }
        }

        android.widget.Toast.makeText(this, "請選擇一項功能", android.widget.Toast.LENGTH_SHORT).show()
    }

    private fun saveAndFinish(widgetType: String) {
        getSharedPreferences(FlexWidgetProvider.PREFS_NAME, MODE_PRIVATE)
            .edit()
            .putString(FlexWidgetProvider.KEY_WIDGET_TYPE + appWidgetId, widgetType)
            .apply()

        val appWidgetManager = AppWidgetManager.getInstance(this)
        FlexWidgetProvider.updateWidget(this, appWidgetManager, appWidgetId)

        val resultValue = Intent().apply {
            putExtra(AppWidgetManager.EXTRA_APPWIDGET_ID, appWidgetId)
        }
        setResult(RESULT_OK, resultValue)
        finish()
    }
}
