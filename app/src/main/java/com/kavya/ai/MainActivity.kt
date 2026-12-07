package com.kavya.ai

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER
        layout.setBackgroundColor(Color.WHITE)

        val title = TextView(this)
        title.text = "KAVYA AI"
        title.textSize = 32f
        title.setTextColor(Color.BLUE)
        title.gravity = Gravity.CENTER

        val message = TextView(this)
        message.text = "Hello! Main KAVYA hoon."
        message.textSize = 20f
        message.setTextColor(Color.BLACK)
        message.gravity = Gravity.CENTER

        layout.addView(title)
        layout.addView(message)
        setContentView(layout)
    }
}
