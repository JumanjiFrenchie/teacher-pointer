package com.example.teacherpointer.watch

import android.app.Activity
import android.os.Bundle
import android.view.MotionEvent
import android.view.View
import com.google.android.gms.wearable.Wearable

class WatchActivity : Activity() {
    private var visible = true
    override fun onCreate(state: Bundle?) { super.onCreate(state); setContentView(Pad()) }
    inner class Pad : View(this@WatchActivity) {
        init { setBackgroundColor(0xff202020.toInt()) }
        override fun onTouchEvent(e: MotionEvent): Boolean {
            if (e.action == MotionEvent.ACTION_UP) visible = !visible
            val x = (e.x / width).coerceIn(0f, 1f); val y = (e.y / height).coerceIn(0f, 1f)
            Wearable.getNodeClient(this@WatchActivity).connectedNodes.addOnSuccessListener { nodes ->
                nodes.forEach { node -> Wearable.getMessageClient(this@WatchActivity).sendMessage(node.id, "/pointer", "$x,$y,${if (visible) 1 else 0}".toByteArray()) }
            }
            return true
        }
    }
}
