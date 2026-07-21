package com.example.quicksettings.widget

import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.RemoteViews
import android.widget.RemoteViewsService
import com.example.quicksettings.R
import com.example.quicksettings.SettingsActivity

class GridRemoteViewsFactory(
    private val context: Context,
    private val appWidgetId: Int
) : RemoteViewsService.RemoteViewsFactory {

    private var slotData: List<SlotItem> = emptyList()

    data class SlotItem(
        val slotIndex: Int,
        val name: String,
        val url: String,
        val isLineMsg: Boolean
    )

    override fun onCreate() {
        loadData()
    }

    override fun onDataSetChanged() {
        loadData()
    }

    private fun loadData() {
        val prefs = context.getSharedPreferences(SettingsActivity.PREFS_NAME, Context.MODE_PRIVATE)
        val items = mutableListOf<SlotItem>()

        for (i in 1..20) {
            val name = prefs.getString(SettingsActivity.getSlotNameKey(i), getDefaultSlotName(i)) ?: getDefaultSlotName(i)
            val url = prefs.getString(SettingsActivity.getSlotUrlKey(i), "") ?: ""
            val isLineMsg = name.isNotBlank() && url.isBlank()
            items.add(SlotItem(i, name, url, isLineMsg))
        }
        slotData = items
    }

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
        else -> "slot $i"
    }

    override fun getViewAt(position: Int): RemoteViews {
        val item = slotData[position]
        val views = RemoteViews(context.packageName, R.layout.widget_grid25_item)

        // Check if slot is empty
        val isEmpty = item.name.isBlank()

        if (isEmpty) {
            // Empty slot - hide text and make background transparent
            views.setTextViewText(R.id.widget_item_name, "")
            views.setInt(R.id.widget_item_container, "setBackgroundColor", android.graphics.Color.TRANSPARENT)
        } else {
            // Non-empty slot - show content
            views.setTextViewText(R.id.widget_item_name, item.name)

            // Set text color - all black
            views.setTextColor(R.id.widget_item_name, 0xFF333333.toInt())

            // Use fill-in intent for collection widget click handling
            val fillInIntent = Intent().apply {
                putExtra(FlexWidgetProvider.EXTRA_SLOT_INDEX, item.slotIndex)
                putExtra(FlexWidgetProvider.EXTRA_SLOT_NAME, item.name)
                putExtra(FlexWidgetProvider.EXTRA_SLOT_URL, item.url)
                putExtra(FlexWidgetProvider.EXTRA_IS_LINE_MSG, item.isLineMsg)
            }
            views.setOnClickFillInIntent(R.id.widget_item_container, fillInIntent)
        }

        return views
    }

    override fun getLoadingView(): RemoteViews? = null

    override fun getCount(): Int = slotData.size

    override fun getViewTypeCount(): Int = 1

    override fun getItemId(position: Int): Long = position.toLong()

    override fun hasStableIds(): Boolean = true

    override fun onDestroy() {
        slotData = emptyList()
    }
}
