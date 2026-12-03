package ru.schoolbellwidget

import android.app.Activity
import android.content.Context
import android.os.Bundle
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val prefs = getSharedPreferences(
            "schedule",
            Context.MODE_PRIVATE
        )

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(32, 32, 32, 32)
        }

        layout.addView(TextView(this).apply {
            text = "Школьный звонок"
            textSize = 26f
        })

        layout.addView(TextView(this).apply {
            text = "Школа №60 • Кольцово\nВыбери свой класс"
            textSize = 18f
        })

        listOf("8А", "8Б").forEach { schoolClass ->
            layout.addView(Button(this).apply {
                text = schoolClass

                setOnClickListener {
                    prefs.edit()
                        .putString("school_class", schoolClass)
                        .apply()

                    (layout.getChildAt(1) as TextView).text =
                        "Выбран класс: $schoolClass"
                }
            })
        }

        setContentView(layout)
    }
}
