package com.phillopateer.smartid

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(28, 28, 28, 28)
            setBackgroundColor(Color.rgb(12, 12, 15))
        }

        val title = TextView(this).apply {
            text = "PHILLOPATEER"
            textSize = 28f
            setTextColor(Color.rgb(255, 145, 0))
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "SMART ID"
            textSize = 18f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val description = TextView(this).apply {
            text = "\nYour Digital Identity\n\nConnect. Discover. Explore."
            textSize = 16f
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        root.addView(title)
        root.addView(subtitle)
        root.addView(description)

        setContentView(root)
    }
}