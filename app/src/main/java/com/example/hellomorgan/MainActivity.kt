package com.example.hellomorgan

import android.app.Activity
import android.graphics.Color
import android.os.Bundle
import android.view.Gravity
import android.widget.TextView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Texte centré, blanc, sur fond indigo
        val message = TextView(this).apply {
            text = "Morgan est le meilleur"
            textSize = 32f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
            setBackgroundColor(Color.parseColor("#312E81"))
            setPadding(48, 48, 48, 48)
        }

        setContentView(message)
    }
}
