package com.example.teacherpointer

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {
    override fun onCreate(state: Bundle?) {
        super.onCreate(state)
        val status = TextView(this).apply { text = "1. Enable the service.\n2. Open the watch app and drag your finger."; textSize = 18f; setPadding(32, 32, 32, 24) }
        val enable = Button(this).apply { text = "Enable Teacher Pointer"; setOnClickListener { startActivity(Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS)) } }
        setContentView(LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; addView(status); addView(enable) })
    }
}
