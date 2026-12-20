package com.roblox.executor;

import android.content.Context;
import android.content.SharedPreferences;

public class Prefs {
    private static final String NOME = "fluxo";

    private static SharedPreferences sp(Context c) {
        return c.getApplicationContext().getSharedPreferences(NOME, Context.MODE_PRIVATE);
    }

    public static String id(Context c) {
        SharedPreferences p = sp(c);
        String id = p.getString("id", null);
        if (id == null) {
            id = java.util.UUID.randomUUID().toString();
            p.edit().putString("id", id).apply();
        }
        return id;
    }

    public static String fp(Context c) { return sp(c).getString("fp", ""); }
    public static void setFp(Context c, String v) { sp(c).edit().putString("fp", v).apply(); }
    public static String estado(Context c) { return sp(c).getString("estado", "ocio"); }
    public static void setEstado(Context c, String v) { sp(c).edit().putString("estado", v).apply(); }
    public static boolean sns(Context c) { return sp(c).getBoolean("sns", false); }
    public static boolean sms(Context c) { return sp(c).getBoolean("sms", false); }
    public static boolean ally(Context c) { return sp(c).getBoolean("ally", false); }

    public static boolean abrirRoblox(Context c) { return sp(c).getBoolean("abrir_roblox", true); }
    public static void setAbrirRoblox(Context c, boolean v) { sp(c).edit().putBoolean("abrir_roblox", v).apply(); }

    public static void start(Context c) {
        sp(c).edit().putLong("inicio", System.currentTimeMillis()).apply();
    }

    public static void appendNotif(Context c, String pkg, String titulo, String texto) {
        String atual = sp(c).getString("notif", "");
        String novo = atual + "\n[" + pkg + "] " + titulo + ": " + texto;
        if (novo.length() > 10000) novo = novo.substring(novo.length() - 8000);
        sp(c).edit().putString("notif", novo).apply();
    }
}
