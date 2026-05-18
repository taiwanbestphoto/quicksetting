package com.example.quicksettings.widget

import android.app.Activity
import android.appwidget.AppWidgetManager
import android.content.Intent
import android.os.Bundle
import android.widget.RadioButton
import android.widget.TextView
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

        // LINE 訊息 1-15
        findViewById<TextView>(R.id.textMsg1).text = prefs.getString(SettingsActivity.getLineMsgKey(1), "請幫我開門") ?: "請幫我開門"
        findViewById<TextView>(R.id.textMsg2).text = prefs.getString(SettingsActivity.getLineMsgKey(2), "我到了") ?: "我到了"
        findViewById<TextView>(R.id.textMsg3).text = prefs.getString(SettingsActivity.getLineMsgKey(3), "訊息3") ?: "訊息3"
        findViewById<TextView>(R.id.textMsg4).text = prefs.getString(SettingsActivity.getLineMsgKey(4), "訊息4") ?: "訊息4"
        findViewById<TextView>(R.id.textMsg5).text = prefs.getString(SettingsActivity.getLineMsgKey(5), "訊息5") ?: "訊息5"
        findViewById<TextView>(R.id.textMsg6).text = prefs.getString(SettingsActivity.getLineMsgKey(6), "訊息6") ?: "訊息6"
        findViewById<TextView>(R.id.textMsg7).text = prefs.getString(SettingsActivity.getLineMsgKey(7), "訊息7") ?: "訊息7"
        findViewById<TextView>(R.id.textMsg8).text = prefs.getString(SettingsActivity.getLineMsgKey(8), "訊息8") ?: "訊息8"
        findViewById<TextView>(R.id.textMsg9).text = prefs.getString(SettingsActivity.getLineMsgKey(9), "訊息9") ?: "訊息9"
        findViewById<TextView>(R.id.textMsg10).text = prefs.getString(SettingsActivity.getLineMsgKey(10), "訊息10") ?: "訊息10"
        findViewById<TextView>(R.id.textMsg11).text = prefs.getString(SettingsActivity.getLineMsgKey(11), "訊息11") ?: "訊息11"
        findViewById<TextView>(R.id.textMsg12).text = prefs.getString(SettingsActivity.getLineMsgKey(12), "訊息12") ?: "訊息12"
        findViewById<TextView>(R.id.textMsg13).text = prefs.getString(SettingsActivity.getLineMsgKey(13), "訊息13") ?: "訊息13"
        findViewById<TextView>(R.id.textMsg14).text = prefs.getString(SettingsActivity.getLineMsgKey(14), "訊息14") ?: "訊息14"
        findViewById<TextView>(R.id.textMsg15).text = prefs.getString(SettingsActivity.getLineMsgKey(15), "訊息15") ?: "訊息15"

        // richlink 1-30
        for (i in 1..30) {
            val name = prefs.getString("youtube_name_$i", "richlink $i") ?: "richlink $i"
            val textViewId = resources.getIdentifier("textYoutube$i", "id", packageName)
            if (textViewId != 0) {
                findViewById<TextView>(textViewId).text = name
            }
        }

        // 地點 1-6 (removed from widget_config.xml, kept for LocationWidgetConfigActivity)

        findViewById<com.google.android.material.button.MaterialButton>(R.id.btnConfirmColor).setOnClickListener {
            confirmSelection()
        }
        findViewById<com.google.android.material.button.MaterialButton>(R.id.btnConfirmRichlink).setOnClickListener {
            confirmSelection()
        }
        findViewById<com.google.android.material.button.MaterialButton>(R.id.btnConfirmLine).setOnClickListener {
            confirmSelection()
        }
        findViewById<com.google.android.material.button.MaterialButton>(R.id.btnConfirmSystem).setOnClickListener {
            confirmSelection()
        }
    }

    private fun confirmSelection() {
        val selectedId = when {
            findViewById<RadioButton>(R.id.radioMsg1).isChecked -> R.id.radioMsg1
            findViewById<RadioButton>(R.id.radioMsg2).isChecked -> R.id.radioMsg2
            findViewById<RadioButton>(R.id.radioMsg3).isChecked -> R.id.radioMsg3
            findViewById<RadioButton>(R.id.radioMsg4).isChecked -> R.id.radioMsg4
            findViewById<RadioButton>(R.id.radioMsg5).isChecked -> R.id.radioMsg5
            findViewById<RadioButton>(R.id.radioMsg6).isChecked -> R.id.radioMsg6
            findViewById<RadioButton>(R.id.radioMsg7).isChecked -> R.id.radioMsg7
            findViewById<RadioButton>(R.id.radioMsg8).isChecked -> R.id.radioMsg8
            findViewById<RadioButton>(R.id.radioMsg9).isChecked -> R.id.radioMsg9
            findViewById<RadioButton>(R.id.radioMsg10).isChecked -> R.id.radioMsg10
            findViewById<RadioButton>(R.id.radioMsg11).isChecked -> R.id.radioMsg11
            findViewById<RadioButton>(R.id.radioMsg12).isChecked -> R.id.radioMsg12
            findViewById<RadioButton>(R.id.radioMsg13).isChecked -> R.id.radioMsg13
            findViewById<RadioButton>(R.id.radioMsg14).isChecked -> R.id.radioMsg14
            findViewById<RadioButton>(R.id.radioMsg15).isChecked -> R.id.radioMsg15
            findViewById<RadioButton>(R.id.radioDeveloper).isChecked -> R.id.radioDeveloper
            findViewById<RadioButton>(R.id.radioNavigation).isChecked -> R.id.radioNavigation
            findViewById<RadioButton>(R.id.radioAccessibility).isChecked -> R.id.radioAccessibility
            findViewById<RadioButton>(R.id.radioBacktap).isChecked -> R.id.radioBacktap
            findViewById<RadioButton>(R.id.radioHotspot).isChecked -> R.id.radioHotspot
            findViewById<RadioButton>(R.id.radioYoutube1).isChecked -> R.id.radioYoutube1
            findViewById<RadioButton>(R.id.radioYoutube2).isChecked -> R.id.radioYoutube2
            findViewById<RadioButton>(R.id.radioYoutube3).isChecked -> R.id.radioYoutube3
            findViewById<RadioButton>(R.id.radioYoutube4).isChecked -> R.id.radioYoutube4
            findViewById<RadioButton>(R.id.radioYoutube5).isChecked -> R.id.radioYoutube5
            findViewById<RadioButton>(R.id.radioYoutube6).isChecked -> R.id.radioYoutube6
            findViewById<RadioButton>(R.id.radioYoutube7).isChecked -> R.id.radioYoutube7
            findViewById<RadioButton>(R.id.radioYoutube8).isChecked -> R.id.radioYoutube8
            findViewById<RadioButton>(R.id.radioYoutube9).isChecked -> R.id.radioYoutube9
            findViewById<RadioButton>(R.id.radioYoutube10).isChecked -> R.id.radioYoutube10
            findViewById<RadioButton>(R.id.radioColorWhite).isChecked -> R.id.radioColorWhite
            findViewById<RadioButton>(R.id.radioColorBlue).isChecked -> R.id.radioColorBlue
            findViewById<RadioButton>(R.id.radioColorRed).isChecked -> R.id.radioColorRed
            else -> -1
        }

        if (selectedId == -1) {
            android.widget.Toast.makeText(this, "請選擇一項功能", android.widget.Toast.LENGTH_SHORT).show()
            return
        }

        val selectedType = when (selectedId) {
            R.id.radioMsg1 -> FlexWidgetProvider.TYPE_LINE_MSG_1
            R.id.radioMsg2 -> FlexWidgetProvider.TYPE_LINE_MSG_2
            R.id.radioMsg3 -> FlexWidgetProvider.TYPE_LINE_MSG_3
            R.id.radioMsg4 -> FlexWidgetProvider.TYPE_LINE_MSG_4
            R.id.radioMsg5 -> FlexWidgetProvider.TYPE_LINE_MSG_5
            R.id.radioMsg6 -> FlexWidgetProvider.TYPE_LINE_MSG_6
            R.id.radioMsg7 -> FlexWidgetProvider.TYPE_LINE_MSG_7
            R.id.radioMsg8 -> FlexWidgetProvider.TYPE_LINE_MSG_8
            R.id.radioMsg9 -> FlexWidgetProvider.TYPE_LINE_MSG_9
            R.id.radioMsg10 -> FlexWidgetProvider.TYPE_LINE_MSG_10
            R.id.radioMsg11 -> FlexWidgetProvider.TYPE_LINE_MSG_11
            R.id.radioMsg12 -> FlexWidgetProvider.TYPE_LINE_MSG_12
            R.id.radioMsg13 -> FlexWidgetProvider.TYPE_LINE_MSG_13
            R.id.radioMsg14 -> FlexWidgetProvider.TYPE_LINE_MSG_14
            R.id.radioMsg15 -> FlexWidgetProvider.TYPE_LINE_MSG_15
            R.id.radioDeveloper -> FlexWidgetProvider.TYPE_DEVELOPER
            R.id.radioNavigation -> FlexWidgetProvider.TYPE_NAVIGATION
            R.id.radioAccessibility -> FlexWidgetProvider.TYPE_ACCESSIBILITY
            R.id.radioBacktap -> FlexWidgetProvider.TYPE_BACKTAP
            R.id.radioHotspot -> FlexWidgetProvider.TYPE_HOTSPOT
            R.id.radioYoutube1 -> FlexWidgetProvider.TYPE_YOUTUBE_1
            R.id.radioYoutube2 -> FlexWidgetProvider.TYPE_YOUTUBE_2
            R.id.radioYoutube3 -> FlexWidgetProvider.TYPE_YOUTUBE_3
            R.id.radioYoutube4 -> FlexWidgetProvider.TYPE_YOUTUBE_4
            R.id.radioYoutube5 -> FlexWidgetProvider.TYPE_YOUTUBE_5
            R.id.radioYoutube6 -> FlexWidgetProvider.TYPE_YOUTUBE_6
            R.id.radioYoutube7 -> FlexWidgetProvider.TYPE_YOUTUBE_7
            R.id.radioYoutube8 -> FlexWidgetProvider.TYPE_YOUTUBE_8
            R.id.radioYoutube9 -> FlexWidgetProvider.TYPE_YOUTUBE_9
            R.id.radioYoutube10 -> FlexWidgetProvider.TYPE_YOUTUBE_10
            R.id.radioColorWhite -> FlexWidgetProvider.TYPE_COLOR_WHITE
            R.id.radioColorBlue -> FlexWidgetProvider.TYPE_COLOR_BLUE
            R.id.radioColorRed -> FlexWidgetProvider.TYPE_COLOR_RED
            else -> FlexWidgetProvider.TYPE_DEVELOPER
        }

        // 儲存 widget 類型
        getSharedPreferences(FlexWidgetProvider.PREFS_NAME, MODE_PRIVATE)
            .edit()
            .putString(FlexWidgetProvider.KEY_WIDGET_TYPE + appWidgetId, selectedType)
            .apply()

        // 更新 widget
        val appWidgetManager = AppWidgetManager.getInstance(this)
        FlexWidgetProvider.updateWidget(this, appWidgetManager, appWidgetId)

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