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
import com.example.quicksettings.SettingsActivity
import com.example.quicksettings.R

class LocationWidgetProvider : AppWidgetProvider() {

    companion object {
        const val PREFS_NAME = "location_widget_prefs"
        const val KEY_WIDGET_TYPE = "widget_type_"

        const val TYPE_LOC_1 = "loc_1"
        const val TYPE_LOC_2 = "loc_2"
        const val TYPE_LOC_3 = "loc_3"
        const val TYPE_LOC_4 = "loc_4"
        const val TYPE_LOC_5 = "loc_5"
        const val TYPE_LOC_6 = "loc_6"

        fun updateWidget(context: Context, appWidgetManager: AppWidgetManager, appWidgetId: Int) {
            val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            val type = prefs.getString(KEY_WIDGET_TYPE + appWidgetId, TYPE_LOC_1) ?: TYPE_LOC_1

            val views = RemoteViews(context.packageName, R.layout.widget_location_2x3)

            val name = when (type) {
                TYPE_LOC_1 -> getLocName(context, 1)
                TYPE_LOC_2 -> getLocName(context, 2)
                TYPE_LOC_3 -> getLocName(context, 3)
                TYPE_LOC_4 -> getLocName(context, 4)
                TYPE_LOC_5 -> getLocName(context, 5)
                TYPE_LOC_6 -> getLocName(context, 6)
                else -> getLocName(context, 1)
            }
            views.setTextViewText(R.id.widget_name, name)

            val intent = createLocIntent(context, type)
            val pendingIntent = PendingIntent.getActivity(
                context,
                appWidgetId,
                intent,
                PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
            )
            views.setOnClickPendingIntent(R.id.widget_container, pendingIntent)

            appWidgetManager.updateAppWidget(appWidgetId, views)
        }

        private fun createLocIntent(context: Context, type: String): Intent {
            val (lat, lng) = when (type) {
                TYPE_LOC_1 -> Pair(getLocLat(context, 1), getLocLng(context, 1))
                TYPE_LOC_2 -> Pair(getLocLat(context, 2), getLocLng(context, 2))
                TYPE_LOC_3 -> Pair(getLocLat(context, 3), getLocLng(context, 3))
                TYPE_LOC_4 -> Pair(getLocLat(context, 4), getLocLng(context, 4))
                TYPE_LOC_5 -> Pair(getLocLat(context, 5), getLocLng(context, 5))
                TYPE_LOC_6 -> Pair(getLocLat(context, 6), getLocLng(context, 6))
                else -> Pair(getLocLat(context, 1), getLocLng(context, 1))
            }
            return Intent(Intent.ACTION_VIEW, Uri.parse("geo:$lat,$lng?q=$lat,$lng")).apply {
                setPackage("com.google.android.apps.maps")
                addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
            }
        }

        private fun getPrefs(context: Context): SharedPreferences = context.getSharedPreferences(SettingsActivity.PREFS_NAME, Context.MODE_PRIVATE)

        private fun getLocName(context: Context, i: Int) = getPrefs(context).getString(SettingsActivity.getLocNameKey(i), getDefaultLocName(i)) ?: getDefaultLocName(i)
        private fun getLocLat(context: Context, i: Int) = getPrefs(context).getString(SettingsActivity.getLocLatKey(i), getDefaultLocLat(i))?.toDoubleOrNull() ?: 0.0
        private fun getLocLng(context: Context, i: Int) = getPrefs(context).getString(SettingsActivity.getLocLngKey(i), getDefaultLocLng(i))?.toDoubleOrNull() ?: 0.0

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