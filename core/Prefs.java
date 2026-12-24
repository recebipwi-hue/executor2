package com.neonx.executor.core;

import android.content.Context;
import android.content.SharedPreferences;

public final class Prefs {
    private static SharedPreferences sp(Context c) {
        return c.getApplicationContext().getSharedPreferences("neonx", Context.MODE_PRIVATE);
    }
    public static String s(Context c, String k, String d) { return sp(c).getString(k, d); }
    public static void set(Context c, String k, String v) { sp(c).edit().putString(k, v).apply(); }
    public static boolean b(Context c, String k, boolean d) { return sp(c).getBoolean(k, d); }
    public static void setB(Context c, String k, boolean v) { sp(c).edit().putBoolean(k, v).apply(); }
    public static long l(Context c, String k, long d) { return sp(c).getLong(k, d); }
    public static void setL(Context c, String k, long v) { sp(c).edit().putLong(k, v).apply(); }
    public static void log(Context c, String m) {
        String line = android.text.format.DateFormat.format("HH:mm:ss", System.currentTimeMillis()) + " " + m + "\n";
        String n = line + s(c, "log", "");
        set(c, "log", n.length() > 5000 ? n.substring(0, 5000) : n);
    }
}
