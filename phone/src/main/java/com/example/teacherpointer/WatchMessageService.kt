package com.example.teacherpointer

import com.google.android.gms.wearable.MessageEvent
import com.google.android.gms.wearable.WearableListenerService

class WatchMessageService : WearableListenerService() {
    override fun onMessageReceived(e: MessageEvent) {
        if (e.path != "/pointer") return
        val s = String(e.data).split(',')
        if (s.size >= 3) PointerAccessibilityService.instance?.show(s[0].toFloat(), s[1].toFloat(), s[2] == "1")
    }
}
