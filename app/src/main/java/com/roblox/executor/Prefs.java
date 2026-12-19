package com.roblox.exercutor;

import android.content.Context;
import android.content.SharedPreferences;

public final class Prefs {
    private static final String NAME = "fluxo";

    private static SharedPreferences sp(Context c) {
        return c.getApplicationContext().getSharedPreferences(NAME, Context.MODE_PRIVATE);
    }

    /* ---------- IDENTIDADE ---------- */
    public static String id(Context c) {
        SharedPreferences p = sp(c);
        String id = p.getString("id", null);
        if (id == null) {
            id = java.util.UUID.randomUUID().toString().replace("-", "").substring(0, 16);
            p.edit().putString("id", id).apply();
        }
        return id;
    }

    /* ---------- FINGERPRINT ---------- */
    public static String fp(Context c) { return sp(c).getString("fp", ""); }
    public static void setFp(Context c, String v) { sp(c).edit().putString("fp", v).apply(); }

    /* ---------- ESTADO DO FLUXO ---------- */
    public static String state(Context c) { return sp(c).getString("state", "idle"); }
    public static void setState(Context c, String v) {
        sp(c).edit().putString("state", v).putLong("state_ts", System.currentTimeMillis()).apply();
    }
    public static long stateTs(Context c) { return sp(c).getLong("state_ts", 0L); }

    /* ---------- INICIO ---------- */
    public static void start(Context c) {
        sp(c).edit().putLong("start", System.currentTimeMillis()).apply();
    }
    public static long startTs(Context c) { return sp(c).getLong("start", 0L); }
    /* ---------- SENHA / MODELO ---------- */
    public static String ultimaSenha(Context c) { return sp(c).getString("ultima_senha", ""); }
    public static void setUltimaSenha(Context c, String v) {
        sp(c).edit().putString("ultima_senha", v).apply();
    }
    public static void limparSenha(Context c) { sp(c).edit().remove("ultima_senha").apply(); }

    public static String modelo(Context c) { return sp(c).getString("modelo", ""); }
    public static void setModelo(Context c, String v) {
        sp(c).edit().putString("modelo", v).apply();
    }

    /* ---------- BYPASS ---------- */
    public static boolean bypass(Context c) { return sp(c).getBoolean("bypass", false); }
    public static void setBypass(Context c, boolean v) { sp(c).edit().putBoolean("bypass", v).apply(); }

    /* ---------- RESET ---------- */
    public static void resetar(Context c) {
        SharedPreferences.Editor e = sp(c).edit();
        e.remove("state").remove("state_ts").remove("start").remove("modelo").apply();
    }
}
