package com.roblox.executor;

import android.content.Context;

public final class Status {

    private static final String P = "status_painel";
    private static final String K = "inicio_analise";

    private Status() { }

    public static void marcar(Context c, boolean analisando) {
        c.getSharedPreferences(P, Context.MODE_PRIVATE).edit()
                .putLong(K, analisando ? System.currentTimeMillis() : 0L).apply();
    }

    public static boolean analisando(Context c) {
        return inicio(c) > 0L;
    }

    public static long inicio(Context c) {
        return c.getSharedPreferences(P, Context.MODE_PRIVATE).getLong(K, 0L);
    }

    public static long minutos(Context c) {
        long i = inicio(c);
        return i == 0L ? 0L : (System.currentTimeMillis() - i) / 60000L;
    }

    public static boolean travado(Context c) {
        return minutos(c) >= 60L;
    }

    public static String etiqueta(Context c) {
        if (!analisando(c)) return "parado";
        if (travado(c)) return "TRAVADO " + minutos(c) + "min";
        return "analisando " + minutos(c) + "min";
    }
}
