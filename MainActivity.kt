package ru.schoolbellwidget

import android.app.Activity
import android.appwidget.AppWidgetManager
import android.content.ComponentName
import android.content.Context
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val prefs = getSharedPreferences("schedule", Context.MODE_PRIVATE)
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 28, 28, 28)
        }
        root.addView(TextView(this).apply {
            text = "Школьное расписание"
            textSize = 24f
        })
        root.addView(TextView(this).apply {
            text = "Школа №60 • Кольцово\nВыбери свой класс:"
            textSize = 16f
            setPadding(0, 18, 0, 18)
        })
        listOf("8А", "8Б").forEach { schoolClass ->
            root.addView(Button(this).apply {
                text = schoolClass
                setOnClickListener {
                    prefs.edit().putString("school_class", schoolClass).apply()
                    ScheduleWidgetProvider.updateAll(this@MainActivity)
                    setResult(RESULT_OK)
                    (root.getChildAt(1) as TextView).text =
                        "Выбран класс: $schoolClass\nДобавь виджет на главный экран."
                }
            })
        }
        root.addView(TextView(this).apply {
            text = "\nВажно: это базовый каркас. Перед использованием нужно внести и проверить точное расписание предметов и кабинетов."
            textSize = 14f
        })
        setContentView(root)
    }
}
