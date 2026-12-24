package com.neonx.executor.core;

import android.content.Context;

public final class Dedupe {
    public static boolean fresh(Context c, String sig) {
        String h = Crypto.md5(sig);
        String st = Prefs.s(c, "dedupe", "");
        if (st.contains(h)) return false;
        String n = h + "," + st;
        Prefs.set(c, "dedupe", n.length() > 4000 ? n.substring(0, 4000) : n);
        return true;
    }
}
