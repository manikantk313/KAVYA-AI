package com.kavya.ai

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(20, 30, 20, 20)
        layout.setBackgroundColor(Color.WHITE)

        val title = TextView(this)
        title.text = "KAVYA AI"
        title.textSize = 28f
        title.setTextColor(Color.BLUE)
        title.gravity = Gravity.CENTER
        layout.addView(title)

        val chat = TextView(this)
        chat.text = "नमस्ते! मैं KAVYA हूँ। मुझसे कुछ भी पूछिए।"
        chat.textSize = 18f
        chat.setTextColor(Color.BLACK)
        chat.setPadding(10, 30, 10, 30)
        layout.addView(chat)

        val input = EditText(this)
        input.hint = "अपना सवाल लिखिए..."
        layout.addView(input)

        val send = Button(this)
        send.text = "Send"
        layout.addView(send)

        send.setOnClickListener {
            val question = input.text.toString().trim()
            if (question.isNotEmpty()) {
                chat.text = "आप: $question\n\nKAVYA: आपका सवाल मिल गया!"
                input.text.clear()
            }
        }

        setContentView(layout)
    }
}
