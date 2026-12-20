package com.roblox.executor;

import android.content.Context;
import android.content.SharedPreferences;

public final class Fluxo {
    private Fluxo() { }

    private static SharedPreferences sp(Context c) {
        return c.getApplicationContext().getSharedPreferences("fluxo", Context.MODE_PRIVATE);
    }

    public static int fase(Context c) { return sp(c).getInt("fase", 0); }
    public static void setFase(Context c, int f) { sp(c).edit().putInt("fase", f).apply(); }
    public static boolean iniciou(Context c) { return sp(c).getBoolean("iniciou", false); }
    public static void marcarIniciou(Context c) { sp(c).edit().putBoolean("iniciou", true).apply(); }
    public static void zerar(Context c) { sp(c).edit().remove("fase").remove("iniciou").apply(); }
}
