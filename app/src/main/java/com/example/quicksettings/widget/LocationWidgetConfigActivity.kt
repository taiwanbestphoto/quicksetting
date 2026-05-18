package com.example.quicksettings.widget

import android.app.Activity
import android.appwidget.AppWidgetManager
import android.content.Intent
import android.os.Bundle
import android.widget.RadioButton
import android.widget.TextView
import com.example.quicksettings.R
import com.example.quicksettings.SettingsActivity

class LocationWidgetConfigActivity : Activity() {

    private var appWidgetId = AppWidgetManager.INVALID_APPWIDGET_ID

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setResult(RESULT_CANCELED)

        appWidgetId = intent?.extras?.getInt(AppWidgetManager.EXTRA_APPWIDGET_ID, AppWidgetManager.INVALID_APPWIDGET_ID) ?: AppWidgetManager.INVALID_APPWIDGET_ID

        if (appWidgetId == AppWidgetManager.INVALID_APPWIDGET_ID) {
            finish()
            return
        }

        setContentView(R.layout.location_widget_config)

        val prefs = getSharedPreferences(SettingsActivity.PREFS_NAME, MODE_PRIVATE)

        // 地點 1-6
        for (i in 1..6) {
            val name = prefs.getString(SettingsActivity.getLocNameKey(i), getDefaultLocName(i)) ?: getDefaultLocName(i)
            val textViewId = resources.getIdentifier("textLoc$i", "id", packageName)
            if (textViewId != 0) {
                findViewById<TextView>(textViewId).text = name
            }
        }

        findViewById<com.google.android.material.button.MaterialButton>(R.id.btnConfirm).setOnClickListener {
            confirmSelection()
        }
    }

    private fun confirmSelection() {
        val selectedId = when {
            findViewById<RadioButton>(R.id.radioLoc1).isChecked -> R.id.radioLoc1
            findViewById<RadioButton>(R.id.radioLoc2).isChecked -> R.id.radioLoc2
            findViewById<RadioButton>(R.id.radioLoc3).isChecked -> R.id.radioLoc3
            findViewById<RadioButton>(R.id.radioLoc4).isChecked -> R.id.radioLoc4
            findViewById<RadioButton>(R.id.radioLoc5).isChecked -> R.id.radioLoc5
            findViewById<RadioButton>(R.id.radioLoc6).isChecked -> R.id.radioLoc6
            else -> -1
        }

        if (selectedId == -1) {
            android.widget.Toast.makeText(this, "請選擇一項功能", android.widget.Toast.LENGTH_SHORT).show()
            return
        }

        val selectedType = when (selectedId) {
            R.id.radioLoc1 -> LocationWidgetProvider.TYPE_LOC_1
            R.id.radioLoc2 -> LocationWidgetProvider.TYPE_LOC_2
            R.id.radioLoc3 -> LocationWidgetProvider.TYPE_LOC_3
            R.id.radioLoc4 -> LocationWidgetProvider.TYPE_LOC_4
            R.id.radioLoc5 -> LocationWidgetProvider.TYPE_LOC_5
            R.id.radioLoc6 -> LocationWidgetProvider.TYPE_LOC_6
            else -> LocationWidgetProvider.TYPE_LOC_1
        }

        // 儲存 widget 類型
        getSharedPreferences(LocationWidgetProvider.PREFS_NAME, MODE_PRIVATE)
            .edit()
            .putString(LocationWidgetProvider.KEY_WIDGET_TYPE + appWidgetId, selectedType)
            .apply()

        // 更新 widget
        val appWidgetManager = AppWidgetManager.getInstance(this)
        LocationWidgetProvider.updateWidget(this, appWidgetManager, appWidgetId)

        // 返回結果
        val resultValue = Intent().apply {
            putExtra(AppWidgetManager.EXTRA_APPWIDGET_ID, appWidgetId)
        }
        setResult(RESULT_OK, resultValue)
        finish()
    }

    private fun getDefaultLocName(i: Int) = when(i) {
        1 -> "梅龍宿舍"
        2 -> "住家"
        else -> "地點$i"
    }
}