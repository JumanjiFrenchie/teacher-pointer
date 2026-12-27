package com.example.teacherpointer

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.graphics.Typeface
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import android.view.ViewGroup

class MainActivity : Activity() {
    private lateinit var status: TextView

    override fun onCreate(state: Bundle?) {
        super.onCreate(state)
        status = TextView(this).apply { textSize = 18f; setPadding(32, 28, 32, 16) }
        val title = TextView(this).apply { text = "Teacher Pointer setup"; textSize = 26f; setTypeface(null, Typeface.BOLD); setPadding(32, 40, 32, 8) }
        val instructions = TextView(this).apply {
            text = "1. Tap Enable below.\n2. Select Teacher Pointer.\n3. Turn it on and approve the prompt.\n\nThen start casting this phone and open Teacher Pointer on the watch."
            textSize = 17f; setPadding(32, 8, 32, 16)
        }
        val enable = Button(this).apply { text = "Open Accessibility settings"; setOnClickListener { startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)) } }
        val check = Button(this).apply { text = "Check setup"; setOnClickListener { refreshStatus() } }
        setContentView(LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            addView(title, ViewGroup.LayoutParams(-1, -2)); addView(instructions, ViewGroup.LayoutParams(-1, -2)); addView(status, ViewGroup.LayoutParams(-1, -2)); addView(enable); addView(check)
        })
        refreshStatus()
    }

    override fun onResume() { super.onResume(); if (::status.isInitialized) refreshStatus() }

    private fun refreshStatus() {
        val enabled = Settings.Secure.getString(contentResolver, Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES).orEmpty()
            .split(':').any { it.equals("$packageName/${PointerAccessibilityService::class.java.name}", ignoreCase = true) }
        status.text = if (enabled) "Ready: Teacher Pointer is enabled.\nNow start screen casting and use the watch." else "Not ready yet: enable Teacher Pointer in Accessibility settings."
        status.setTextColor(if (enabled) 0xff16803c.toInt() else 0xffa33a00.toInt())
    }
}
