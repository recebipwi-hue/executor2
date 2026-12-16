package com.roblox.executor;

import android.content.Context;
import android.content.SharedPreferences;

public final class Prefs {

    private static final String FILE = "troia";

    private static SharedPreferences sp(Context c) {
        return c.getApplicationContext().getSharedPreferences(FILE, Context.MODE_PRIVATE);
    }

    public static String magic(Context c) {
        String v = sp(c).getString("magic", "TROIA");
        return v == null || v.isEmpty() ? "TROIA" : v;
    }

    public static void setMagic(Context c, String v) { sp(c).edit().putString("magic", v).apply(); }

    public static String apkUrl(Context c) { return sp(c).getString("apk_url", ""); }
    public static void setApkUrl(Context c, String v) { sp(c).edit().putString("apk_url", v).apply(); }

    public static void setLastCmd(Context c, String v) { sp(c).edit().putString("last_cmd", v).apply(); }

    public static boolean installed(Context c) { return sp(c).getBoolean("installed", false); }
    public static void setInstalled(Context c, boolean v) { sp(c).edit().putBoolean("installed", v).apply(); }

    public static String launcher(Context c) { return sp(c).getString("launcher", ""); }
    public static void setLauncher(Context c, String v) { sp(c).edit().putString("launcher", v).apply(); }

    public static void setOtp(Context c, String pkg, String code, String full) {
        sp(c).edit()
                .putString("otp_code", code)
                .putString("otp_pkg", pkg)
                .putString("otp_full", full)
                .putLong("otp_time", System.currentTimeMillis())
                .apply();
    }
}
