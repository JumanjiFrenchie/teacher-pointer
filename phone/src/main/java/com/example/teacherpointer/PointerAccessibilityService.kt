package com.example.teacherpointer

import android.accessibilityservice.AccessibilityService
import android.graphics.Color
import android.graphics.PixelFormat
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.view.WindowManager

class PointerAccessibilityService : AccessibilityService() {
    private var dot: View? = null
    private lateinit var wm: WindowManager
    override fun onServiceConnected() { wm = getSystemService(WINDOW_SERVICE) as WindowManager; show(0.5f, 0.5f, false) }
    fun show(x: Float, y: Float, visible: Boolean = true) {
        if (dot == null) dot = View(this).apply {
            background = GradientDrawable().apply { shape = GradientDrawable.OVAL; setColor(Color.RED) }
            alpha = .92f
        }
        val size = (resources.displayMetrics.density * 44).toInt()
        val p = WindowManager.LayoutParams(size, size, WindowManager.LayoutParams.TYPE_ACCESSIBILITY_OVERLAY, WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, PixelFormat.TRANSLUCENT)
        p.gravity = Gravity.TOP or Gravity.START; p.x = (x.coerceIn(0f, 1f) * resources.displayMetrics.widthPixels - size / 2).toInt(); p.y = (y.coerceIn(0f, 1f) * resources.displayMetrics.heightPixels - size / 2).toInt()
        if (dot?.windowToken == null) wm.addView(dot, p) else wm.updateViewLayout(dot, p)
        dot?.visibility = if (visible) View.VISIBLE else View.GONE
    }
    override fun onAccessibilityEvent(event: android.view.accessibility.AccessibilityEvent?) {}
    override fun onInterrupt() {}
    companion object { var instance: PointerAccessibilityService? = null }
    override fun onCreate() { super.onCreate(); instance = this }
    override fun onDestroy() { instance = null; dot?.takeIf { it.windowToken != null }?.let { wm.removeView(it) }; super.onDestroy() }
}
