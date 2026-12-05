
package com.myremote.app

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(24, 32, 24, 32)
            setBackgroundColor(0xFF101827.toInt())
        }

        val title = TextView(this).apply {
            text = "MY REMOTE"
            textSize = 30f
            setTextColor(0xFFFFFFFF.toInt())
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "Private Phone Connection"
            textSize = 16f
            setTextColor(0xFFB8C5DC.toInt())
            gravity = Gravity.CENTER
        }

        layout.addView(title)
        layout.addView(subtitle)

        addButton(layout, "Screen View")
        addButton(layout, "Touch Control")
        addButton(layout, "File Transfer")
        addButton(layout, "Connect Phone")

        setContentView(layout)
    }

    private fun addButton(
        layout: LinearLayout,
        label: String
    ) {
        val button = Button(this).apply {
            text = label
            textSize = 16f
        }

        layout.addView(
            button,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        )
    }
}
