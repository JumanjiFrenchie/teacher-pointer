# Teacher Pointer

Native Kotlin Wear OS + Android app for a Galaxy Watch 8 Classic and a Galaxy phone.
It targets Android 16 / API 36 while retaining a practical Android 8.0+ phone
minimum and Wear OS 3+ watch minimum.

The watch acts as a touchpad. Dragging on it sends normalized coordinates to the
phone. The phone's accessibility overlay draws a large red dot, which can appear
in the phone's mirrored Chromecast image.

## Use

1. Install the `phone` APK on Kristin's Galaxy phone and the `watch` APK on the watch.
2. Open the phone app and enable **Teacher Pointer** under Android Accessibility.
3. Open the watch app. Drag your finger to move the persistent red dot; tap to show/hide it.
4. Keep the existing Chromecast session running. The pointer is drawn on the phone
   display, so it is included in screen mirroring.

This project does not take over Chromecast itself; it works with the already-active
screen-cast session.
