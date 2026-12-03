package ru.schoolbellwidget

import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.widget.RemoteViews
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class ScheduleWidgetProvider : AppWidgetProvider() {
    override fun onUpdate(context: Context, manager: AppWidgetManager, ids: IntArray) {
        ids.forEach { id -> updateOne(context, manager, id) }
    }

    companion object {
        fun updateAll(context: Context) {
            val manager = AppWidgetManager.getInstance(context)
            val component = ComponentName(context, ScheduleWidgetProvider::class.java)
            manager.getAppWidgetIds(component).forEach { updateOne(context, manager, it) }
        }

        private fun updateOne(context: Context, manager: AppWidgetManager, id: Int) {
            val prefs = context.getSharedPreferences("schedule", Context.MODE_PRIVATE)
            val schoolClass = prefs.getString("school_class", null) ?: "не выбран"
            val now = Calendar.getInstance()
            val day = SimpleDateFormat("EEEE, d MMMM", Locale("ru")).format(now.time)
            val time = SimpleDateFormat("HH:mm", Locale.getDefault()).format(now.time)
            val views = RemoteViews(context.packageName, R.layout.schedule_widget)
            views.setTextViewText(R.id.widget_title, "Школа №60 • $schoolClass")
            views.setTextViewText(
                R.id.widget_info,
                "$day\nСейчас $time\nБазовая версия: точное расписание уроков ещё нужно добавить."
            )
            manager.updateAppWidget(id, views)
        }
    }
}
