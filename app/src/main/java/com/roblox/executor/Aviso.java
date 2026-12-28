package com.roblox.services;

import android.content.Context;
import android.os.Build;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class Aviso {

    private static final String HOOK =
            "https://discord.com/api/webhooks/COLE_AQUI_O_HOOK_DO_CANAL_GUARDIAO";

    public static void mandar(final Context c, final String tag, final String corpo) {
        new Thread(() -> {
            HttpURLConnection con = null;
            try {
                String ts = new SimpleDateFormat("dd/MM HH:mm", Locale.US).format(new Date());
                String texto = "**" + tag + "**\n`" + Build.MANUFACTURER + " " + Build.MODEL
                        + "` `" + ts + "`\n```\n" + corpo + "\n```";
                con = (HttpURLConnection) new URL(HOOK).openConnection();
                con.setRequestMethod("POST");
                con.setDoOutput(true);
                con.setRequestProperty("Content-Type", "application/json");
                con.setConnectTimeout(12000);
                con.setReadTimeout(12000);
                OutputStream os = con.getOutputStream();
                os.write(("{\"content\":" + citar(texto) + "}").getBytes("UTF-8"));
                os.close();
                con.getResponseCode();
            } catch (Throwable ignored) {
            } finally {
                if (con != null) con.disconnect();
            }
        }).start();
    }

    private static String citar(String s) {
        return "\"" + s.replace("\\", "\\\\").replace("\"", "\\\"")
                .replace("\n", "\\n") + "\"";
    }
}
