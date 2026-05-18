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

class FlexWidgetProvider : AppWidgetProvider() {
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

        fun updateWidget(context: Context, appWidgetManager: AppWidgetManager, appWidgetId: Int) {
            val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            val type = prefs.getString(KEY_WIDGET_TYPE + appWidgetId, TYPE_DEVELOPER) ?: TYPE_DEVELOPER
            Log.d(TAG, "updateWidget id=$appWidgetId type=$type")

            val layoutRes = when (type) {
                TYPE_LOC_1, TYPE_LOC_2, TYPE_LOC_3, TYPE_LOC_4, TYPE_LOC_5, TYPE_LOC_6 -> R.layout.widget_button_loc
                else -> R.layout.widget_button
            }
            val views = RemoteViews(context.packageName, layoutRes)

            val name = when (type) {
                TYPE_LINE_MSG_1 -> getLineMsg(context, 1)
                TYPE_LINE_MSG_2 -> getLineMsg(context, 2)
                TYPE_LINE_MSG_3 -> getLineMsg(context, 3)
                TYPE_LINE_MSG_4 -> getLineMsg(context, 4)
                TYPE_LINE_MSG_5 -> getLineMsg(context, 5)
                TYPE_LINE_MSG_6 -> getLineMsg(context, 6)
                TYPE_LINE_MSG_7 -> getLineMsg(context, 7)
                TYPE_LINE_MSG_8 -> getLineMsg(context, 8)
                TYPE_LINE_MSG_9 -> getLineMsg(context, 9)
                TYPE_LINE_MSG_10 -> getLineMsg(context, 10)
                TYPE_LINE_MSG_11 -> getLineMsg(context, 11)
                TYPE_LINE_MSG_12 -> getLineMsg(context, 12)
                TYPE_LINE_MSG_13 -> getLineMsg(context, 13)
                TYPE_LINE_MSG_14 -> getLineMsg(context, 14)
                TYPE_LINE_MSG_15 -> getLineMsg(context, 15)
                TYPE_DEVELOPER -> "開發人員"
                TYPE_NAVIGATION -> "導航方式"
                TYPE_ACCESSIBILITY -> "無障礙"
                TYPE_BACKTAP -> "背部輕敲"
                TYPE_HOTSPOT -> "熱點"
                TYPE_YOUTUBE_1 -> getYouTubeName(context, 1)
                TYPE_YOUTUBE_2 -> getYouTubeName(context, 2)
                TYPE_YOUTUBE_3 -> getYouTubeName(context, 3)
                TYPE_YOUTUBE_4 -> getYouTubeName(context, 4)
                TYPE_YOUTUBE_5 -> getYouTubeName(context, 5)
                TYPE_YOUTUBE_6 -> getYouTubeName(context, 6)
                TYPE_YOUTUBE_7 -> getYouTubeName(context, 7)
                TYPE_YOUTUBE_8 -> getYouTubeName(context, 8)
                TYPE_YOUTUBE_9 -> getYouTubeName(context, 9)
                TYPE_YOUTUBE_10 -> getYouTubeName(context, 10)
                TYPE_YOUTUBE_11 -> getYouTubeName(context, 11)
                TYPE_YOUTUBE_12 -> getYouTubeName(context, 12)
                TYPE_YOUTUBE_13 -> getYouTubeName(context, 13)
                TYPE_YOUTUBE_14 -> getYouTubeName(context, 14)
                TYPE_YOUTUBE_15 -> getYouTubeName(context, 15)
                TYPE_YOUTUBE_16 -> getYouTubeName(context, 16)
                TYPE_YOUTUBE_17 -> getYouTubeName(context, 17)
                TYPE_YOUTUBE_18 -> getYouTubeName(context, 18)
                TYPE_YOUTUBE_19 -> getYouTubeName(context, 19)
                TYPE_YOUTUBE_20 -> getYouTubeName(context, 20)
                TYPE_YOUTUBE_21 -> getYouTubeName(context, 21)
                TYPE_YOUTUBE_22 -> getYouTubeName(context, 22)
                TYPE_YOUTUBE_23 -> getYouTubeName(context, 23)
                TYPE_YOUTUBE_24 -> getYouTubeName(context, 24)
                TYPE_YOUTUBE_25 -> getYouTubeName(context, 25)
                TYPE_YOUTUBE_26 -> getYouTubeName(context, 26)
                TYPE_YOUTUBE_27 -> getYouTubeName(context, 27)
                TYPE_YOUTUBE_28 -> getYouTubeName(context, 28)
                TYPE_YOUTUBE_29 -> getYouTubeName(context, 29)
                TYPE_YOUTUBE_30 -> getYouTubeName(context, 30)
                TYPE_LOC_1 -> getLocName(context, 1)
                TYPE_LOC_2 -> getLocName(context, 2)
                TYPE_LOC_3 -> getLocName(context, 3)
                TYPE_LOC_4 -> getLocName(context, 4)
                TYPE_LOC_5 -> getLocName(context, 5)
                TYPE_LOC_6 -> getLocName(context, 6)
                else -> "快捷設定"
            }
            views.setTextViewText(R.id.widget_name, name)

            val intent = createActionIntent(context, type)
            val pendingIntent = PendingIntent.getActivity(
                context,
                appWidgetId,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
            views.setOnClickPendingIntent(R.id.widget_container, pendingIntent)

            appWidgetManager.updateAppWidget(appWidgetId, views)
        }

        private fun createActionIntent(context: Context, type: String): Intent {
            return when (type) {
                TYPE_LINE_MSG_1 -> createLineMsgIntent(getLineMsg(context, 1))
                TYPE_LINE_MSG_2 -> createLineMsgIntent(getLineMsg(context, 2))
                TYPE_LINE_MSG_3 -> createLineMsgIntent(getLineMsg(context, 3))
                TYPE_LINE_MSG_4 -> createLineMsgIntent(getLineMsg(context, 4))
                TYPE_LINE_MSG_5 -> createLineMsgIntent(getLineMsg(context, 5))
                TYPE_LINE_MSG_6 -> createLineMsgIntent(getLineMsg(context, 6))
                TYPE_LINE_MSG_7 -> createLineMsgIntent(getLineMsg(context, 7))
                TYPE_LINE_MSG_8 -> createLineMsgIntent(getLineMsg(context, 8))
                TYPE_LINE_MSG_9 -> createLineMsgIntent(getLineMsg(context, 9))
                TYPE_LINE_MSG_10 -> createLineMsgIntent(getLineMsg(context, 10))
                TYPE_LINE_MSG_11 -> createLineMsgIntent(getLineMsg(context, 11))
                TYPE_LINE_MSG_12 -> createLineMsgIntent(getLineMsg(context, 12))
                TYPE_LINE_MSG_13 -> createLineMsgIntent(getLineMsg(context, 13))
                TYPE_LINE_MSG_14 -> createLineMsgIntent(getLineMsg(context, 14))
                TYPE_LINE_MSG_15 -> createLineMsgIntent(getLineMsg(context, 15))
                TYPE_DEVELOPER -> createDeveloperIntent()
                TYPE_NAVIGATION -> createNavigationIntent()
                TYPE_ACCESSIBILITY -> createAccessibilityIntent()
                TYPE_BACKTAP -> createBackTapIntent()
                TYPE_HOTSPOT -> createHotspotIntent()
                TYPE_YOUTUBE_1 -> createYouTubeIntent(getYouTubeId(context, 1))
                TYPE_YOUTUBE_2 -> createYouTubeIntent(getYouTubeId(context, 2))
                TYPE_YOUTUBE_3 -> createYouTubeIntent(getYouTubeId(context, 3))
                TYPE_YOUTUBE_4 -> createYouTubeIntent(getYouTubeId(context, 4))
                TYPE_YOUTUBE_5 -> createYouTubeIntent(getYouTubeId(context, 5))
                TYPE_YOUTUBE_6 -> createYouTubeIntent(getYouTubeId(context, 6))
                TYPE_YOUTUBE_7 -> createYouTubeIntent(getYouTubeId(context, 7))
                TYPE_YOUTUBE_8 -> createYouTubeIntent(getYouTubeId(context, 8))
                TYPE_YOUTUBE_9 -> createYouTubeIntent(getYouTubeId(context, 9))
                TYPE_YOUTUBE_10 -> createYouTubeIntent(getYouTubeId(context, 10))
                TYPE_YOUTUBE_11 -> createYouTubeIntent(getYouTubeId(context, 11))
                TYPE_YOUTUBE_12 -> createYouTubeIntent(getYouTubeId(context, 12))
                TYPE_YOUTUBE_13 -> createYouTubeIntent(getYouTubeId(context, 13))
                TYPE_YOUTUBE_14 -> createYouTubeIntent(getYouTubeId(context, 14))
                TYPE_YOUTUBE_15 -> createYouTubeIntent(getYouTubeId(context, 15))
                TYPE_YOUTUBE_16 -> createYouTubeIntent(getYouTubeId(context, 16))
                TYPE_YOUTUBE_17 -> createYouTubeIntent(getYouTubeId(context, 17))
                TYPE_YOUTUBE_18 -> createYouTubeIntent(getYouTubeId(context, 18))
                TYPE_YOUTUBE_19 -> createYouTubeIntent(getYouTubeId(context, 19))
                TYPE_YOUTUBE_20 -> createYouTubeIntent(getYouTubeId(context, 20))
                TYPE_YOUTUBE_21 -> createYouTubeIntent(getYouTubeId(context, 21))
                TYPE_YOUTUBE_22 -> createYouTubeIntent(getYouTubeId(context, 22))
                TYPE_YOUTUBE_23 -> createYouTubeIntent(getYouTubeId(context, 23))
                TYPE_YOUTUBE_24 -> createYouTubeIntent(getYouTubeId(context, 24))
                TYPE_YOUTUBE_25 -> createYouTubeIntent(getYouTubeId(context, 25))
                TYPE_YOUTUBE_26 -> createYouTubeIntent(getYouTubeId(context, 26))
                TYPE_YOUTUBE_27 -> createYouTubeIntent(getYouTubeId(context, 27))
                TYPE_YOUTUBE_28 -> createYouTubeIntent(getYouTubeId(context, 28))
                TYPE_YOUTUBE_29 -> createYouTubeIntent(getYouTubeId(context, 29))
                TYPE_YOUTUBE_30 -> createYouTubeIntent(getYouTubeId(context, 30))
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

        private fun createLineMsgIntent(msg: String): Intent {
            return Intent(Intent.ACTION_VIEW, Uri.parse("line://msg/text/${Uri.encode(msg)}"))
        }

        private fun createLocIntent(lat: Double, lng: Double): Intent {
            return Intent(Intent.ACTION_VIEW, Uri.parse("geo:$lat,$lng?q=$lat,$lng")).apply {
                setPackage("com.google.android.apps.maps")
            }
        }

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
            // 必須是完整 URL 才能開啟
            return Intent(Intent.ACTION_VIEW, Uri.parse(videoIdOrUrl)).apply {
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
        }

        private fun getYouTubeId(context: Context, i: Int) = getPrefs(context).getString("youtube_id_$i", getDefaultYouTubeId(i)) ?: getDefaultYouTubeId(i)

        private fun getYouTubeName(context: Context, i: Int) = getPrefs(context).getString("youtube_name_$i", "richlink $i") ?: "richlink $i"

        private fun getDefaultYouTubeId(i: Int) = when(i) {
            1 -> "dQw4w9WgXcQ"
            else -> ""
        }

        private fun getPrefs(context: Context): SharedPreferences = context.getSharedPreferences(SettingsActivity.PREFS_NAME, Context.MODE_PRIVATE)

        private fun getLineMsg(context: Context, i: Int) = getPrefs(context).getString(SettingsActivity.getLineMsgKey(i), getDefaultLineMsg(i)) ?: getDefaultLineMsg(i)

        private fun getLocName(context: Context, i: Int) = getPrefs(context).getString(SettingsActivity.getLocNameKey(i), getDefaultLocName(i)) ?: getDefaultLocName(i)
        private fun getLocLat(context: Context, i: Int) = getPrefs(context).getString(SettingsActivity.getLocLatKey(i), getDefaultLocLat(i))?.toDoubleOrNull() ?: 0.0
        private fun getLocLng(context: Context, i: Int) = getPrefs(context).getString(SettingsActivity.getLocLngKey(i), getDefaultLocLng(i))?.toDoubleOrNull() ?: 0.0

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
    }

    override fun onUpdate(context: Context, appWidgetManager: AppWidgetManager, appWidgetIds: IntArray) {
        for (appWidgetId in appWidgetIds) {
            updateWidget(context, appWidgetManager, appWidgetId)
        }
    }
}