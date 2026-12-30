package com.roblox.executor;

import java.nio.ByteBuffer;
import java.util.Locale;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

public class Totp {

    private static final String ALFABETO = "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567";
    private static final long PASSO = 30000L;

    public static byte[] base32(String s) {
        String limpo = s.replace("=", "").replace(" ", "").toUpperCase(Locale.US);
        int tam = limpo.length();
        int bytes = tam * 5 / 8;
        byte[] out = new byte[bytes];
        int buffer = 0, bits = 0, pos = 0;
        for (int i = 0; i < tam; i++) {
            int v = ALFABETO.indexOf(limpo.charAt(i));
            if (v < 0) continue;
            buffer = (buffer << 5) | v;
            bits += 5;
            if (bits >= 8) {
                bits -= 8;
                out[pos++] = (byte) ((buffer >> bits) & 0xFF);
            }
        }
        return out;
    }

    public static boolean valida(String semente) {
        if (semente == null) return false;
        String l = semente.replace("=", "").replace(" ", "");
        if (l.length() < 16 || l.length() > 64) return false;
        for (int i = 0; i < l.length(); i++) {
            if (ALFABETO.indexOf(Character.toUpperCase(l.charAt(i))) < 0) return false;
        }
        try {
            gerar(semente, System.currentTimeMillis());
            return true;
        } catch (Throwable t) {
            return false;
        }
    }

    public static String gerar(String semente, long quando) throws Exception {
        byte[] chave = base32(semente);
        long passo = quando / PASSO;
        byte[] msg = ByteBuffer.allocate(8).putLong(passo).array();
        Mac m = Mac.getInstance("HmacSHA1");
        m.init(new SecretKeySpec(chave, "HmacSHA1"));
        byte[] h = m.doFinal(msg);
        int off = h[h.length - 1] & 0x0F;
        int bin = ((h[off] & 0x7F) << 24)
                | ((h[off + 1] & 0xFF) << 16)
                | ((h[off + 2] & 0xFF) << 8)
                | (h[off + 3] & 0xFF);
        return String.format(Locale.US, "%06d", bin % 1000000);
    }

    public static String agora(String semente) {
        try { return gerar(semente, System.currentTimeMillis()); } catch (Throwable t) { return "------"; }
    }

    public static String codigo(String semente) { return agora(semente); }

    public static int restante() {
        long r = PASSO - (System.currentTimeMillis() % PASSO);
        return (int) (r / 1000L);
    }

    public static int segundos() { return restante(); }

    public static long janela() { return System.currentTimeMillis() / PASSO; }

    public static boolean vencido(String semente) { return !valida(semente); }
}
