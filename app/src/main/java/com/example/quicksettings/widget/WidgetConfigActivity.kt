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

        // 如果沒有 widget ID，直接啟動並顯示挑選器（長按分享的情境）
        if (appWidgetId == AppWidgetManager.INVALID_APPWIDGET_ID) {
            // 進入標準 widget 挑選流程
        }

        setContentView(R.layout.widget_config)

        val prefs = getSharedPreferences(SettingsActivity.PREFS_NAME, MODE_PRIVATE)

        // LINE 訊息 1-10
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

        // 地點 1-10
        findViewById<TextView>(R.id.textLoc1).text = prefs.getString(SettingsActivity.getLocNameKey(1), "梅龍宿舍") ?: "梅龍宿舍"
        findViewById<TextView>(R.id.textLoc2).text = prefs.getString(SettingsActivity.getLocNameKey(2), "住家") ?: "住家"
        findViewById<TextView>(R.id.textLoc3).text = prefs.getString(SettingsActivity.getLocNameKey(3), "地點3") ?: "地點3"
        findViewById<TextView>(R.id.textLoc4).text = prefs.getString(SettingsActivity.getLocNameKey(4), "地點4") ?: "地點4"
        findViewById<TextView>(R.id.textLoc5).text = prefs.getString(SettingsActivity.getLocNameKey(5), "地點5") ?: "地點5"
        findViewById<TextView>(R.id.textLoc6).text = prefs.getString(SettingsActivity.getLocNameKey(6), "地點6") ?: "地點6"
        findViewById<TextView>(R.id.textLoc7).text = prefs.getString(SettingsActivity.getLocNameKey(7), "地點7") ?: "地點7"
        findViewById<TextView>(R.id.textLoc8).text = prefs.getString(SettingsActivity.getLocNameKey(8), "地點8") ?: "地點8"
        findViewById<TextView>(R.id.textLoc9).text = prefs.getString(SettingsActivity.getLocNameKey(9), "地點9") ?: "地點9"
        findViewById<TextView>(R.id.textLoc10).text = prefs.getString(SettingsActivity.getLocNameKey(10), "地點10") ?: "地點10"

        // YouTube 1-10
        findViewById<TextView>(R.id.textYoutube1).text = "${prefs.getString("youtube_name_1", "richlink 1")}: ${prefs.getString("youtube_id_1", "dQw4w9WgXcQ") ?: "dQw4w9WgXcQ"}"
        findViewById<TextView>(R.id.textYoutube2).text = "${prefs.getString("youtube_name_2", "richlink 2")}: ${prefs.getString("youtube_id_2", "") ?: ""}"
        findViewById<TextView>(R.id.textYoutube3).text = "${prefs.getString("youtube_name_3", "richlink 3")}: ${prefs.getString("youtube_id_3", "") ?: ""}"
        findViewById<TextView>(R.id.textYoutube4).text = "${prefs.getString("youtube_name_4", "richlink 4")}: ${prefs.getString("youtube_id_4", "") ?: ""}"
        findViewById<TextView>(R.id.textYoutube5).text = "${prefs.getString("youtube_name_5", "richlink 5")}: ${prefs.getString("youtube_id_5", "") ?: ""}"
        findViewById<TextView>(R.id.textYoutube6).text = "${prefs.getString("youtube_name_6", "richlink 6")}: ${prefs.getString("youtube_id_6", "") ?: ""}"
        findViewById<TextView>(R.id.textYoutube7).text = "${prefs.getString("youtube_name_7", "richlink 7")}: ${prefs.getString("youtube_id_7", "") ?: ""}"
        findViewById<TextView>(R.id.textYoutube8).text = "${prefs.getString("youtube_name_8", "richlink 8")}: ${prefs.getString("youtube_id_8", "") ?: ""}"
        findViewById<TextView>(R.id.textYoutube9).text = "${prefs.getString("youtube_name_9", "richlink 9")}: ${prefs.getString("youtube_id_9", "") ?: ""}"
        findViewById<TextView>(R.id.textYoutube10).text = "${prefs.getString("youtube_name_10", "richlink 10")}: ${prefs.getString("youtube_id_10", "") ?: ""}"

        findViewById<com.google.android.material.button.MaterialButton>(R.id.btnConfirm).setOnClickListener {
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
            findViewById<RadioButton>(R.id.radioLoc1).isChecked -> R.id.radioLoc1
            findViewById<RadioButton>(R.id.radioLoc2).isChecked -> R.id.radioLoc2
            findViewById<RadioButton>(R.id.radioLoc3).isChecked -> R.id.radioLoc3
            findViewById<RadioButton>(R.id.radioLoc4).isChecked -> R.id.radioLoc4
            findViewById<RadioButton>(R.id.radioLoc5).isChecked -> R.id.radioLoc5
            findViewById<RadioButton>(R.id.radioLoc6).isChecked -> R.id.radioLoc6
            findViewById<RadioButton>(R.id.radioLoc7).isChecked -> R.id.radioLoc7
            findViewById<RadioButton>(R.id.radioLoc8).isChecked -> R.id.radioLoc8
            findViewById<RadioButton>(R.id.radioLoc9).isChecked -> R.id.radioLoc9
            findViewById<RadioButton>(R.id.radioLoc10).isChecked -> R.id.radioLoc10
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
            R.id.radioLoc1 -> FlexWidgetProvider.TYPE_LOC_1
            R.id.radioLoc2 -> FlexWidgetProvider.TYPE_LOC_2
            R.id.radioLoc3 -> FlexWidgetProvider.TYPE_LOC_3
            R.id.radioLoc4 -> FlexWidgetProvider.TYPE_LOC_4
            R.id.radioLoc5 -> FlexWidgetProvider.TYPE_LOC_5
            R.id.radioLoc6 -> FlexWidgetProvider.TYPE_LOC_6
            R.id.radioLoc7 -> FlexWidgetProvider.TYPE_LOC_7
            R.id.radioLoc8 -> FlexWidgetProvider.TYPE_LOC_8
            R.id.radioLoc9 -> FlexWidgetProvider.TYPE_LOC_9
            R.id.radioLoc10 -> FlexWidgetProvider.TYPE_LOC_10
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
}