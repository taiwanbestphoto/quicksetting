package com.example.quicksettings.widget

import android.app.PendingIntent
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.content.SharedPreferences
import android.net.Uri
import android.widget.RemoteViews
import android.util.Log
import com.example.quicksettings.SettingsActivity
import com.example.quicksettings.R

open class FlexWidgetProvider : AppWidgetProvider() {
    companion object {
        private const val TAG = "FlexWidget"
        const val PREFS_NAME = "widget_prefs"
        const val KEY_WIDGET_TYPE = "widget_type_"

        const val TYPE_LINE_MSG_1 = "line_msg_1"
        const val TYPE_LINE_MSG_2 = "line_msg_2"
        const val TYPE_LINE_MSG_3 = "line_msg_3"
        const val TYPE_LINE_MSG_4 = "line_msg_4"
        const val TYPE_LINE_MSG_5 = "line_msg_5"
        const val TYPE_LINE_MSG_6 = "line_msg_6"
        const val TYPE_LINE_MSG_7 = "line_msg_7"
        const val TYPE_LINE_MSG_8 = "line_msg_8"
        const val TYPE_LINE_MSG_9 = "line_msg_9"
        const val TYPE_LINE_MSG_10 = "line_msg_10"
        const val TYPE_LINE_MSG_11 = "line_msg_11"
        const val TYPE_LINE_MSG_12 = "line_msg_12"
        const val TYPE_LINE_MSG_13 = "line_msg_13"
        const val TYPE_LINE_MSG_14 = "line_msg_14"
        const val TYPE_LINE_MSG_15 = "line_msg_15"

        const val TYPE_DEVELOPER = "developer"
        const val TYPE_NAVIGATION = "navigation"
        const val TYPE_ACCESSIBILITY = "accessibility"
        const val TYPE_BACKTAP = "backtap"
        const val TYPE_HOTSPOT = "hotspot"

        const val TYPE_YOUTUBE_1 = "youtube_1"
        const val TYPE_YOUTUBE_2 = "youtube_2"
        const val TYPE_YOUTUBE_3 = "youtube_3"
        const val TYPE_YOUTUBE_4 = "youtube_4"
        const val TYPE_YOUTUBE_5 = "youtube_5"
        const val TYPE_YOUTUBE_6 = "youtube_6"
        const val TYPE_YOUTUBE_7 = "youtube_7"
        const val TYPE_YOUTUBE_8 = "youtube_8"
        const val TYPE_YOUTUBE_9 = "youtube_9"
        const val TYPE_YOUTUBE_10 = "youtube_10"
        const val TYPE_YOUTUBE_11 = "youtube_11"
        const val TYPE_YOUTUBE_12 = "youtube_12"
        const val TYPE_YOUTUBE_13 = "youtube_13"
        const val TYPE_YOUTUBE_14 = "youtube_14"
        const val TYPE_YOUTUBE_15 = "youtube_15"
        const val TYPE_YOUTUBE_16 = "youtube_16"
        const val TYPE_YOUTUBE_17 = "youtube_17"
        const val TYPE_YOUTUBE_18 = "youtube_18"
        const val TYPE_YOUTUBE_19 = "youtube_19"
        const val TYPE_YOUTUBE_20 = "youtube_20"
        const val TYPE_YOUTUBE_21 = "youtube_21"
        const val TYPE_YOUTUBE_22 = "youtube_22"
        const val TYPE_YOUTUBE_23 = "youtube_23"
        const val TYPE_YOUTUBE_24 = "youtube_24"
        const val TYPE_YOUTUBE_25 = "youtube_25"
        const val TYPE_YOUTUBE_26 = "youtube_26"
        const val TYPE_YOUTUBE_27 = "youtube_27"
        const val TYPE_YOUTUBE_28 = "youtube_28"
        const val TYPE_YOUTUBE_29 = "youtube_29"
        const val TYPE_YOUTUBE_30 = "youtube_30"

        
        const val TYPE_LOC_1 = "loc_1"
        const val TYPE_LOC_2 = "loc_2"
        const val TYPE_LOC_3 = "loc_3"
        const val TYPE_LOC_4 = "loc_4"
        const val TYPE_LOC_5 = "loc_5"
        const val TYPE_LOC_6 = "loc_6"

        const val TYPE_GRID_25 = "grid_25"

        const val ACTION_GRID_CLICK = "com.example.quicksettings.ACTION_GRID_CLICK"
        const val EXTRA_APPWIDGET_ID = "appWidgetId"
        const val EXTRA_SLOT_INDEX = "slot_index"
        const val EXTRA_SLOT_NAME = "slot_name"
        const val EXTRA_SLOT_URL = "slot_url"
        const val EXTRA_IS_LINE_MSG = "is_line_msg"

        fun updateWidget(context: Context, appWidgetManager: AppWidgetManager, appWidgetId: Int) {
            val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            val type = prefs.getString(KEY_WIDGET_TYPE + appWidgetId, TYPE_DEVELOPER) ?: TYPE_DEVELOPER
            Log.d(TAG, "updateWidget id=$appWidgetId type=$type")

            val layoutRes = when (type) {
                TYPE_LOC_1, TYPE_LOC_2, TYPE_LOC_3, TYPE_LOC_4, TYPE_LOC_5, TYPE_LOC_6 -> R.layout.widget_button_loc
                TYPE_GRID_25 -> R.layout.widget_grid_25
                else -> R.layout.widget_button
            }
            val views = RemoteViews(context.packageName, layoutRes)

            val name = when (type) {
                TYPE_LINE_MSG_1 -> getSlotName(context, 31)
                TYPE_LINE_MSG_2 -> getSlotName(context, 32)
                TYPE_LINE_MSG_3 -> getSlotName(context, 33)
                TYPE_LINE_MSG_4 -> getSlotName(context, 34)
                TYPE_LINE_MSG_5 -> getSlotName(context, 35)
                TYPE_LINE_MSG_6 -> getSlotName(context, 36)
                TYPE_LINE_MSG_7 -> getSlotName(context, 37)
                TYPE_LINE_MSG_8 -> getSlotName(context, 38)
                TYPE_LINE_MSG_9 -> getSlotName(context, 39)
                TYPE_LINE_MSG_10 -> getSlotName(context, 40)
                TYPE_LINE_MSG_11 -> getSlotName(context, 41)
                TYPE_LINE_MSG_12 -> getSlotName(context, 42)
                TYPE_LINE_MSG_13 -> getSlotName(context, 43)
                TYPE_LINE_MSG_14 -> getSlotName(context, 44)
                TYPE_LINE_MSG_15 -> getSlotName(context, 45)
                TYPE_DEVELOPER -> "開發人員"
                TYPE_NAVIGATION -> "導航方式"
                TYPE_ACCESSIBILITY -> "無障礙"
                TYPE_BACKTAP -> "背部輕敲"
                TYPE_HOTSPOT -> "熱點"
                TYPE_YOUTUBE_1 -> getSlotName(context, 1)
                TYPE_YOUTUBE_2 -> getSlotName(context, 2)
                TYPE_YOUTUBE_3 -> getSlotName(context, 3)
                TYPE_YOUTUBE_4 -> getSlotName(context, 4)
                TYPE_YOUTUBE_5 -> getSlotName(context, 5)
                TYPE_YOUTUBE_6 -> getSlotName(context, 6)
                TYPE_YOUTUBE_7 -> getSlotName(context, 7)
                TYPE_YOUTUBE_8 -> getSlotName(context, 8)
                TYPE_YOUTUBE_9 -> getSlotName(context, 9)
                TYPE_YOUTUBE_10 -> getSlotName(context, 10)
                TYPE_YOUTUBE_11 -> getSlotName(context, 11)
                TYPE_YOUTUBE_12 -> getSlotName(context, 12)
                TYPE_YOUTUBE_13 -> getSlotName(context, 13)
                TYPE_YOUTUBE_14 -> getSlotName(context, 14)
                TYPE_YOUTUBE_15 -> getSlotName(context, 15)
                TYPE_YOUTUBE_16 -> getSlotName(context, 16)
                TYPE_YOUTUBE_17 -> getSlotName(context, 17)
                TYPE_YOUTUBE_18 -> getSlotName(context, 18)
                TYPE_YOUTUBE_19 -> getSlotName(context, 19)
                TYPE_YOUTUBE_20 -> getSlotName(context, 20)
                TYPE_YOUTUBE_21 -> getSlotName(context, 21)
                TYPE_YOUTUBE_22 -> getSlotName(context, 22)
                TYPE_YOUTUBE_23 -> getSlotName(context, 23)
                TYPE_YOUTUBE_24 -> getSlotName(context, 24)
                TYPE_YOUTUBE_25 -> getSlotName(context, 25)
                TYPE_YOUTUBE_26 -> getSlotName(context, 26)
                TYPE_YOUTUBE_27 -> getSlotName(context, 27)
                TYPE_YOUTUBE_28 -> getSlotName(context, 28)
                TYPE_YOUTUBE_29 -> getSlotName(context, 29)
                TYPE_YOUTUBE_30 -> getSlotName(context, 30)
                TYPE_LOC_1 -> getLocName(context, 1)
                TYPE_LOC_2 -> getLocName(context, 2)
                TYPE_LOC_3 -> getLocName(context, 3)
                TYPE_LOC_4 -> getLocName(context, 4)
                TYPE_LOC_5 -> getLocName(context, 5)
                TYPE_LOC_6 -> getLocName(context, 6)
                else -> "快捷設定"
            }
            // Skip widget_name setup for grid widget (it uses RemoteViews adapter)
            if (type != TYPE_GRID_25) {
                views.setTextViewText(R.id.widget_name, name)

                val intent = createActionIntent(context, type)
                val pendingIntent = PendingIntent.getActivity(
                    context,
                    appWidgetId,
                    intent,
                    PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
                )
                views.setOnClickPendingIntent(R.id.widget_container, pendingIntent)
            }

            // Handle grid widget - set up RemoteViews adapter
            if (type == TYPE_GRID_25) {
                val serviceIntent = Intent(context, GridWidgetServiceImpl::class.java).apply {
                    putExtra(EXTRA_APPWIDGET_ID, appWidgetId)
                }
                views.setRemoteAdapter(R.id.widget_grid, serviceIntent)

                // Set up pending intent template for grid item clicks
                val templateIntent = Intent(context, FlexWidgetProvider::class.java).apply {
                    action = ACTION_GRID_CLICK
                    setClassName(context.packageName, FlexWidgetProvider::class.java.name)
                }
                val pendingIntent = PendingIntent.getBroadcast(
                    context,
                    appWidgetId,
                    templateIntent,
                    PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_MUTABLE
                )
                views.setPendingIntentTemplate(R.id.widget_grid, pendingIntent)
            }

            appWidgetManager.updateAppWidget(appWidgetId, views)
        }

        private fun createActionIntent(context: Context, type: String): Intent {
            return when (type) {
                // LINE_MSG types (slot 31-45) - 使用統一槽位
                TYPE_LINE_MSG_1 -> createSlotIntent(context, 31)
                TYPE_LINE_MSG_2 -> createSlotIntent(context, 32)
                TYPE_LINE_MSG_3 -> createSlotIntent(context, 33)
                TYPE_LINE_MSG_4 -> createSlotIntent(context, 34)
                TYPE_LINE_MSG_5 -> createSlotIntent(context, 35)
                TYPE_LINE_MSG_6 -> createSlotIntent(context, 36)
                TYPE_LINE_MSG_7 -> createSlotIntent(context, 37)
                TYPE_LINE_MSG_8 -> createSlotIntent(context, 38)
                TYPE_LINE_MSG_9 -> createSlotIntent(context, 39)
                TYPE_LINE_MSG_10 -> createSlotIntent(context, 40)
                TYPE_LINE_MSG_11 -> createSlotIntent(context, 41)
                TYPE_LINE_MSG_12 -> createSlotIntent(context, 42)
                TYPE_LINE_MSG_13 -> createSlotIntent(context, 43)
                TYPE_LINE_MSG_14 -> createSlotIntent(context, 44)
                TYPE_LINE_MSG_15 -> createSlotIntent(context, 45)
                // 系統設定
                TYPE_DEVELOPER -> createDeveloperIntent()
                TYPE_NAVIGATION -> createNavigationIntent()
                TYPE_ACCESSIBILITY -> createAccessibilityIntent()
                TYPE_BACKTAP -> createBackTapIntent()
                TYPE_HOTSPOT -> createHotspotIntent()
                // YouTube types (slot 1-30) - 使用統一槽位
                TYPE_YOUTUBE_1 -> createSlotIntent(context, 1)
                TYPE_YOUTUBE_2 -> createSlotIntent(context, 2)
                TYPE_YOUTUBE_3 -> createSlotIntent(context, 3)
                TYPE_YOUTUBE_4 -> createSlotIntent(context, 4)
                TYPE_YOUTUBE_5 -> createSlotIntent(context, 5)
                TYPE_YOUTUBE_6 -> createSlotIntent(context, 6)
                TYPE_YOUTUBE_7 -> createSlotIntent(context, 7)
                TYPE_YOUTUBE_8 -> createSlotIntent(context, 8)
                TYPE_YOUTUBE_9 -> createSlotIntent(context, 9)
                TYPE_YOUTUBE_10 -> createSlotIntent(context, 10)
                TYPE_YOUTUBE_11 -> createSlotIntent(context, 11)
                TYPE_YOUTUBE_12 -> createSlotIntent(context, 12)
                TYPE_YOUTUBE_13 -> createSlotIntent(context, 13)
                TYPE_YOUTUBE_14 -> createSlotIntent(context, 14)
                TYPE_YOUTUBE_15 -> createSlotIntent(context, 15)
                TYPE_YOUTUBE_16 -> createSlotIntent(context, 16)
                TYPE_YOUTUBE_17 -> createSlotIntent(context, 17)
                TYPE_YOUTUBE_18 -> createSlotIntent(context, 18)
                TYPE_YOUTUBE_19 -> createSlotIntent(context, 19)
                TYPE_YOUTUBE_20 -> createSlotIntent(context, 20)
                TYPE_YOUTUBE_21 -> createSlotIntent(context, 21)
                TYPE_YOUTUBE_22 -> createSlotIntent(context, 22)
                TYPE_YOUTUBE_23 -> createSlotIntent(context, 23)
                TYPE_YOUTUBE_24 -> createSlotIntent(context, 24)
                TYPE_YOUTUBE_25 -> createSlotIntent(context, 25)
                TYPE_YOUTUBE_26 -> createSlotIntent(context, 26)
                TYPE_YOUTUBE_27 -> createSlotIntent(context, 27)
                TYPE_YOUTUBE_28 -> createSlotIntent(context, 28)
                TYPE_YOUTUBE_29 -> createSlotIntent(context, 29)
                TYPE_YOUTUBE_30 -> createSlotIntent(context, 30)
                // 地點
                TYPE_LOC_1 -> createLocIntent(getLocLat(context, 1), getLocLng(context, 1))
                TYPE_LOC_2 -> createLocIntent(getLocLat(context, 2), getLocLng(context, 2))
                TYPE_LOC_3 -> createLocIntent(getLocLat(context, 3), getLocLng(context, 3))
                TYPE_LOC_4 -> createLocIntent(getLocLat(context, 4), getLocLng(context, 4))
                TYPE_LOC_5 -> createLocIntent(getLocLat(context, 5), getLocLng(context, 5))
                TYPE_LOC_6 -> createLocIntent(getLocLat(context, 6), getLocLng(context, 6))
                else -> Intent(context, SettingsActivity::class.java)
            }.apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
        }

        // 統一槽位意圖 - 根據內容自動判斷是 LINE 還是 richlink
        private fun createSlotIntent(context: Context, slotIndex: Int): Intent {
            val name = getSlotName(context, slotIndex)
            val url = getSlotUrl(context, slotIndex)
            return when {
                name.isNotBlank() && url.isBlank() -> {
                    // LINE 訊息
                    Intent(Intent.ACTION_VIEW, Uri.parse("line://msg/text/${Uri.encode(name)}"))
                }
                name.isNotBlank() && url.isNotBlank() -> {
                    // richlink - URL 開頭
                    Intent(Intent.ACTION_VIEW, Uri.parse(url))
                }
                else -> Intent(context, SettingsActivity::class.java)
            }
        }

        private fun createLineMsgIntent(msg: String): Intent {
            return Intent(Intent.ACTION_VIEW, Uri.parse("line://msg/text/${Uri.encode(msg)}"))
        }

        private fun createLocIntent(lat: Double, lng: Double): Intent {
            return Intent(Intent.ACTION_VIEW, Uri.parse("geo:$lat,$lng?q=$lat,$lng")).apply {
                setPackage("com.google.android.apps.maps")
            }
        }

        private fun getLocName(context: Context, i: Int) = getPrefs(context).getString(SettingsActivity.getLocNameKey(i), getDefaultLocName(i)) ?: getDefaultLocName(i)
        private fun getLocLat(context: Context, i: Int) = getPrefs(context).getString(SettingsActivity.getLocLatKey(i), getDefaultLocLat(i))?.toDoubleOrNull() ?: 0.0
        private fun getLocLng(context: Context, i: Int) = getPrefs(context).getString(SettingsActivity.getLocLngKey(i), getDefaultLocLng(i))?.toDoubleOrNull() ?: 0.0

        private fun createDeveloperIntent(): Intent {
            return try {
                Intent().setComponent(ComponentName("com.android.settings", "com.android.settings.Settings\$DevelopmentSettingsActivity"))
            } catch (e: Exception) {
                Intent("android.settings.APPLICATION_DEVELOPMENT_SETTINGS")
            }
        }

        private fun createNavigationIntent(): Intent {
            return try {
                Intent().setComponent(ComponentName("com.android.settings", "com.android.settings.Settings\$NavigationModeSettingsActivity"))
            } catch (e: Exception) {
                Intent("android.settings.DISPLAY_SETTINGS")
            }
        }

        private fun createAccessibilityIntent(): Intent {
            return try {
                Intent().setComponent(ComponentName("com.android.settings", "com.android.settings.accessibility.MiuiAccessibilitySettingsActivity"))
            } catch (e: Exception) {
                Intent("android.settings.ACCESSIBILITY_SETTINGS")
            }
        }

        private fun createBackTapIntent(): Intent {
            return Intent().setComponent(ComponentName("com.miui.securitycore", "com.miui.miinput.gesture.backtap.BackTapSettingsActivity"))
        }

        private fun createHotspotIntent(): Intent {
            // Xiaomi/HyperOS 熱點設定
            val hotspotActivities = listOf(
                // Android 標準設定（正確的）
                ComponentName("com.android.settings", "com.android.settings.TetherSettings"),
                ComponentName("com.android.settings", "com.android.settings.TetherSettingsActivity"),
                ComponentName("com.android.settings", "com.android.settings.Settings\$TetherSettingsActivity"),
                // MIUI 安全性中心
                ComponentName("com.miui.securitycenter", "com.miui.securitycenter.ui.HotspotSettingsActivity"),
                ComponentName("com.miui.securitycenter", "com.miui.securitycenter.ui.TetherSettingsActivity")
            )

            for (component in hotspotActivities) {
                try {
                    return Intent().setComponent(component).apply {
                        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                    }
                } catch (e: Exception) {
                    // 繼續嘗試下一個
                }
            }

            // Fallback 到通用意圖
            return try {
                Intent("miui.intent.action.HOTSPOT_SETTINGS").apply {
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                }
            } catch (e: Exception) {
                Intent("android.settings.WIRELESS_SETTINGS").apply {
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                }
            }
        }

        private fun createYouTubeIntent(videoIdOrUrl: String): Intent {
            return Intent(Intent.ACTION_VIEW, Uri.parse(videoIdOrUrl)).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
        }

        // 統一槽位讀取
        // Slot 1-30: YouTube/richlink
        // Slot 31-45: LINE 訊息
        private fun getSlotName(context: Context, slotIndex: Int): String {
            return getPrefs(context).getString(SettingsActivity.getSlotNameKey(slotIndex), getDefaultSlotName(slotIndex)) ?: getDefaultSlotName(slotIndex)
        }

        private fun getSlotUrl(context: Context, slotIndex: Int): String {
            return getPrefs(context).getString(SettingsActivity.getSlotUrlKey(slotIndex), "") ?: ""
        }

        private fun isLineMsg(context: Context, slotIndex: Int): Boolean {
            val name = getSlotName(context, slotIndex)
            val url = getSlotUrl(context, slotIndex)
            return name.isNotBlank() && url.isBlank()
        }

        private fun isRichlink(context: Context, slotIndex: Int): Boolean {
            val name = getSlotName(context, slotIndex)
            val url = getSlotUrl(context, slotIndex)
            return name.isNotBlank() && url.isNotBlank()
        }

        private fun getPrefs(context: Context): SharedPreferences = context.getSharedPreferences(SettingsActivity.PREFS_NAME, Context.MODE_PRIVATE)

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
            31 -> "請幫我開門"
            32 -> "我到了"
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
    }

    override fun onUpdate(context: Context, appWidgetManager: AppWidgetManager, appWidgetIds: IntArray) {
        for (appWidgetId in appWidgetIds) {
            updateWidget(context, appWidgetManager, appWidgetId)
        }
    }

    override fun onReceive(context: Context, intent: Intent) {
        super.onReceive(context, intent)

        if (intent.action == ACTION_GRID_CLICK) {
            val slotIndex = intent.getIntExtra(EXTRA_SLOT_INDEX, -1)
            val slotName = intent.getStringExtra(EXTRA_SLOT_NAME) ?: ""
            val slotUrl = intent.getStringExtra(EXTRA_SLOT_URL) ?: ""
            val isLineMsg = intent.getBooleanExtra(EXTRA_IS_LINE_MSG, false)

            if (slotIndex > 0) {
                val clickIntent = when {
                    slotName.isNotBlank() && slotUrl.isBlank() -> {
                        // LINE message
                        Intent(Intent.ACTION_VIEW, Uri.parse("line://msg/text/${Uri.encode(slotName)}"))
                    }
                    slotName.isNotBlank() && slotUrl.isNotBlank() -> {
                        // richlink
                        Intent(Intent.ACTION_VIEW, Uri.parse(slotUrl))
                    }
                    else -> {
                        Intent(context, SettingsActivity::class.java)
                    }
                }.apply {
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                }
                context.startActivity(clickIntent)
            }
        }
    }
}