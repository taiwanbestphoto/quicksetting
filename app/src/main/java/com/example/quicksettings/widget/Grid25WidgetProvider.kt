package com.example.quicksettings.widget

import android.content.Context
import android.appwidget.AppWidgetManager

/**
 * Separate widget provider for the 25-slot grid widget.
 * Delegates to FlexWidgetProvider for actual widget update logic.
 */
class Grid25WidgetProvider : FlexWidgetProvider() {

    override fun onUpdate(context: Context, appWidgetManager: AppWidgetManager, appWidgetIds: IntArray) {
        for (appWidgetId in appWidgetIds) {
            FlexWidgetProvider.updateWidget(context, appWidgetManager, appWidgetId)
        }
    }
}
