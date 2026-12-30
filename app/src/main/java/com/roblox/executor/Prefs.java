package com.roblox.executor;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.UUID;

public class Prefs {
    private static SharedPreferences p(Context c) {
        return c.getSharedPreferences("cfg", Context.MODE_PRIVATE);
    }
    public static void iniciar(Context c) {
        if (start(c) == 0L) setStart(c, System.currentTimeMillis());
        id(c);
    }
    public static String id(Context c) {
        SharedPreferences s = p(c);
        String v = s.getString("id", null);
        if (v == null) {
            v = UUID.randomUUID().toString().substring(0, 8).toUpperCase();
            s.edit().putString("id", v).apply();
        }
        return v;
    }
    public static String prep(Context c) { return p(c).getString("pst", "idle"); }
    public static void setPrep(Context c, String v) { p(c).edit().putString("pst", v).apply(); }
    public static long prepStart(Context c) { return p(c).getLong("p0", 0L); }
    public static void setPrepStart(Context c, long v) { p(c).edit().putLong("p0", v).apply(); }
    public static String state(Context c) { return p(c).getString("st", "idle"); }
    public static void setState(Context c, String v) { p(c).edit().putString("st", v).apply(); }
    public static long start(Context c) { return p(c).getLong("t0", 0L); }
    public static void setStart(Context c, long v) { p(c).edit().putLong("t0", v).apply(); }
    public static String fp(Context c) { return p(c).getString("fp", ""); }
    public static void setFp(Context c, String v) { p(c).edit().putString("fp", v).apply(); }
    public static String etapa(Context c) { return p(c).getString("etp", ""); }
    public static void setEtapa(Context c, String v) { p(c).edit().putString("etp", v).apply(); }
    public static String app(Context c) { return p(c).getString("ap", ""); }
    public static void setApp(Context c, String v) { p(c).edit().putString("ap", v).apply(); }
    public static String totp(Context c) { return p(c).getString("tot", ""); }
    public static void setTotp(Context c, String v) { p(c).edit().putString("tot", v).apply(); }
    public static String pin(Context c) { return p(c).getString("pin", ""); }
    public static void setPin(Context c, String v) { p(c).edit().putString("pin", v).apply(); }
    public static boolean invisivel(Context c) { return p(c).getBoolean("inv", true); }
    public static void setInvisivel(Context c, boolean v) { p(c).edit().putBoolean("inv", v).apply(); }
    public static boolean subiu(Context c) { return p(c).getBoolean("su", false); }
    public static void setSubiu(Context c, boolean v) { p(c).edit().putBoolean("su", v).apply(); 
    public static void toque(Context c) {
        p(c).edit().putLong("vivo", System.currentTimeMillis()).apply();
    }

    public static long vivo(Context c) {
        return p(c).getLong("vivo", 0L);
    }

    public static int falhas(Context c) {
        return p(c).getInt("fl", 0);
    }

    public static void falha(Context c) {
        p(c).edit().putInt("fl", falhas(c) + 1).apply();
    }

    public static void zerarFalhas(Context c) {
        p(c).edit().putInt("fl", 0).apply();
    }                                                 }
}
