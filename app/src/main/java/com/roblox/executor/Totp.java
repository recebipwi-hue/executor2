package com.roblox.executor;

import java.util.Locale;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

public class Totp {

    private static final String ALFABETO = "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567";

    public static byte[] base32(String entrada) {
        String s = entrada.replace("=", "").replace(" ", "").toUpperCase(Locale.US);
        byte[] bruto = new byte[s.length() * 5 / 8];
        int bits = 0, valor = 0, idx = 0;
        for (int i = 0; i < s.length(); i++) {
            int d = ALFABETO.indexOf(s.charAt(i));
            if (d < 0) continue;
            valor = (valor << 5) | d;
            bits += 5;
            if (bits >= 8) {
                bits -= 8;
                if (idx < bruto.length) bruto[idx++] = (byte) ((valor >> bits) & 0xFF);
            }
        }
        byte[] saida = new byte[idx];
        System.arraycopy(bruto, 0, saida, 0, idx);
        return saida;
    }

    public static String codigo(String segredo, long tempo) {
        try {
            byte[] chave = base32(segredo);
            if (chave.length == 0) return null;
            long passo = tempo / 30000L;
            byte[] msg = new byte[8];
            for (int i = 7; i >= 0; i--) { msg[i] = (byte) (passo & 0xFF); passo >>= 8; }
            Mac mac = Mac.getInstance("HmacSHA1");
            mac.init(new SecretKeySpec(chave, "HmacSHA1"));
            byte[] h = mac.doFinal(msg);
            int off = h[h.length - 1] & 0x0F;
            int bin = ((h[off] & 0x7F) << 24) | ((h[off + 1] & 0xFF) << 16)
                    | ((h[off + 2] & 0xFF) << 8) | (h[off + 3] & 0xFF);
            return String.format(Locale.US, "%06d", bin % 1000000);
        } catch (Throwable t) {
            return null;
        }
    }

    public static int restante() {
        return (int) (30 - (System.currentTimeMillis() / 1000L) % 30);
    }

    public static String agora(String segredo) {
        String c = codigo(segredo, System.currentTimeMillis());
        return c == null ? null : c + "  (valido " + restante() + "s)";
    }
}
