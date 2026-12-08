
package com.youdownlite.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.TextView
import android.widget.ScrollView

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        try {
            showTestScreen()
        } catch (e: Throwable) {
            showError(e)
        }
    }

    private fun showTestScreen() {
        val message = TextView(this).apply {
            text = "You Down Lite\n\nApplication started successfully!"
            textSize = 23f
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
            setPadding(30, 30, 30, 30)
        }

        message.setBackgroundColor(Color.rgb(16, 24, 32))
        setContentView(message)
    }

    private fun showError(e: Throwable) {
        val message = TextView(this).apply {
            text = "STARTUP ERROR\n\n" +
                    e.javaClass.name + "\n\n" +
                    (e.message ?: "No error message") +
                    "\n\n" + android.util.Log.getStackTraceString(e)
            textSize = 14f
            setTextColor(Color.WHITE)
            setPadding(20, 30, 20, 30)
        }

        message.setBackgroundColor(Color.rgb(120, 20, 20))

        val scroll = ScrollView(this)
        scroll.addView(message)
        setContentView(scroll)
    }
}
