package com.example.quicksettings.widget

import android.content.Intent
import android.widget.RemoteViewsService

class GridWidgetServiceImpl : RemoteViewsService() {

    override fun onGetViewFactory(intent: Intent): RemoteViewsFactory {
        val appWidgetId = intent.getIntExtra(EXTRA_APPWIDGET_ID, 0)
        return GridRemoteViewsFactory(this.applicationContext, appWidgetId)
    }
}

const val EXTRA_APPWIDGET_ID = "appWidgetId"
const val EXTRA_SLOT_INDEX = "slot_index"
const val EXTRA_SLOT_NAME = "slot_name"
const val EXTRA_SLOT_URL = "slot_url"
const val EXTRA_IS_LINE_MSG = "is_line_msg"
const val ACTION_GRID_CLICK = "com.example.quicksettings.ACTION_GRID_CLICK"
