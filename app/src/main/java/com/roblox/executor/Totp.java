package com.roblox.executor;

import java.io.ByteArrayOutputStream;
import java.util.Locale;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

public final class Totp {

    private static final String ABC = "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567";
    private static final long PASSO = 30L;

    private Totp() { }

    public static boolean valida(String semente) {
        if (semente == null) return false;
        String s = limpar(semente);
        if (s.length() < 16 || s.length() > 64) return false;
        for (int i = 0; i < s.length(); i++) {
            if (ABC.indexOf(s.charAt(i)) < 0) return false;
        }
        return true;
    }

    public static String agora(String semente) {
        return gerar(semente, System.currentTimeMillis() / 1000L / PASSO);
    }

    public static long restante() {
        return PASSO - (System.currentTimeMillis() / 1000L % PASSO);
    }

    public static String limpar(String s) {
        if (s == null) return "";
        StringBuilder b = new StringBuilder();
        for (char c : s.toUpperCase(Locale.US).toCharArray()) {
            if (ABC.indexOf(c) >= 0) b.append(c);
            else if (c == '=' || c == ' ' || c == '-') continue;
        }
        return b.toString();
    }

    private static String gerar(String semente, long contador) {
        try {
            byte[] chave = base32(limpar(semente));
            if (chave.length == 0) return "";

            byte[] msg = new byte[8];
            long c = contador;
            for (int i = 7; i >= 0; i--) {
                msg[i] = (byte) (c & 0xFF);
                c >>= 8;
            }

            Mac mac = Mac.getInstance("HmacSHA1");
            mac.init(new SecretKeySpec(chave, "HmacSHA1"));
            byte[] h = mac.doFinal(msg);

            int off = h[h.length - 1] & 0x0F;
            int bin = ((h[off] & 0x7F) << 24)
                    | ((h[off + 1] & 0xFF) << 16)
                    | ((h[off + 2] & 0xFF) << 8)
                    | (h[off + 3] & 0xFF);

            return String.format(Locale.US, "%06d", bin % 1000000);
        } catch (Throwable t) {
            return "";
        }
    }

    private static byte[] base32(String s) {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        int buffer = 0;
        int bits = 0;
        for (int i = 0; i < s.length(); i++) {
            int v = ABC.indexOf(s.charAt(i));
            if (v < 0) continue;
            buffer = (buffer << 5) | v;
            bits += 5;
            if (bits >= 8) {
                bits -= 8;
                out.write((buffer >> bits) & 0xFF);
            }
        }
        return out.toByteArray();
    }
}
