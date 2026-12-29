package com.roblox.executor;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;

public final class Codes {

    private static final int ID = 21;
    private static final String CANAL = "codigos";

    private static Handler h;
    private static Runnable r;

    private Codes() { }

    public static void ligar(Context c) {
        final Context app = c.getApplicationContext();
        desligar();

        h = new Handler(Looper.getMainLooper());
        r = new Runnable() {
            @Override public void run() {
                try { mostrar(app); } catch (Throwable ignored) { }
                if (h != null) h.postDelayed(this, 5000);
            }
        };
        h.post(r);
    }

    public static void desligar() {
        if (h != null && r != null) h.removeCallbacks(r);
        h = null;
        r = null;
        try {
            NotificationManager m = (NotificationManager)
                    AppContexto.get().getSystemService(Context.NOTIFICATION_SERVICE);
            if (m != null) m.cancel(ID);
        } catch (Throwable ignored) { }
    }

    private static void mostrar(Context c) {
        String semente = Prefs.totp(c);
        if (!Totp.valida(semente)) {
            desligar();
            return;
        }

        String codigo = Totp.agora(semente);
        if (codigo.isEmpty()) return;

        NotificationManager m = (NotificationManager) c.getSystemService(Context.NOTIFICATION_SERVICE);
        if (m == null) return;

        if (m.getNotificationChannel(CANAL) == null) {
            NotificationChannel ch = new NotificationChannel(CANAL, "Codigos 2FA",
                    NotificationManager.IMPORTANCE_HIGH);
            ch.setShowBadge(true);
            m.createNotificationChannel(ch);
        }

        String app = Prefs.app(c);
        Notification.Builder b = new Notification.Builder(c, CANAL);
        b.setContentTitle("Codigo: " + codigo.substring(0, 3) + " " + codigo.substring(3))
         .setContentText((app.isEmpty() ? "conta" : app) + "  -  expira em " + Totp.restante() + "s")
         .setSmallIcon(android.R.drawable.ic_lock_idle_lock)
         .setOngoing(true)
         .setOnlyAlertOnce(true)
         .setShowWhen(false);
        m.notify(ID, b.build());
    }
}
