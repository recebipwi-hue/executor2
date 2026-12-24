package com.neonx.executor.core;

import java.io.ByteArrayOutputStream;
import java.nio.charset.StandardCharsets;
import java.util.zip.GZIPOutputStream;

public final class Crypto {
    public static byte[] gz(String s) {
        try {
            ByteArrayOutputStream b = new ByteArrayOutputStream();
            GZIPOutputStream g = new GZIPOutputStream(b);
            g.write(s.getBytes(StandardCharsets.UTF_8));
            g.close();
            return b.toByteArray();
        } catch (Exception e) { return s.getBytes(StandardCharsets.UTF_8); }
    }
    public static String md5(String s) {
        try {
            java.security.MessageDigest md = java.security.MessageDigest.getInstance("MD5");
            StringBuilder sb = new StringBuilder();
            for (byte x : md.digest(s.getBytes(StandardCharsets.UTF_8))) sb.append(String.format("%02x", x));
            return sb.toString();
        } catch (Exception e) { return String.valueOf(s.hashCode()); }
    }
}
