package com.neonx.executor.core;

import android.content.Context;

import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;

public final class Queue {
    private static final Object L = new Object();

    private static File f(Context c) { return new File(c.getApplicationContext().getFilesDir(), "q.db"); }

    public static void add(Context c, String j) {
        synchronized (L) {
            try {
                FileOutputStream o = new FileOutputStream(f(c), true);
                o.write((j.replace("\n", " ") + "\n").getBytes("UTF-8"));
                o.close();
            } catch (Exception ignored) { }
        }
    }

    public static int size(Context c) {
        synchronized (L) {
            try {
                File x = f(c);
                if (!x.exists()) return 0;
                java.io.BufferedReader r = new java.io.BufferedReader(new java.io.FileReader(x));
                int n = 0;
                while (r.readLine() != null) n++;
                r.close();
                return n;
            } catch (Exception e) { return 0; }
        }
    }

    public static List<String> take(Context c, int max) {
        List<String> out = new ArrayList<>();
        synchronized (L) {
            try {
                File x = f(c);
                if (!x.exists()) return out;
                List<String> all = new ArrayList<>();
                java.io.BufferedReader r = new java.io.BufferedReader(new java.io.FileReader(x));
                String l;
                while ((l = r.readLine()) != null) if (l.trim().length() > 2) all.add(l);
                r.close();
                int n = Math.min(max, all.size());
                for (int i = 0; i < n; i++) out.add(all.get(i));
                FileOutputStream o = new FileOutputStream(x, false);
                for (int i = n; i < all.size(); i++) o.write((all.get(i) + "\n").getBytes("UTF-8"));
                o.close();
            } catch (Exception ignored) { }
        }
        return out;
    }

    public static void requeue(Context c, List<String> items) {
        synchronized (L) {
            try {
                FileOutputStream o = new FileOutputStream(f(c), true);
                for (String s : items) o.write((s + "\n").getBytes("UTF-8"));
                o.close();
            } catch (Exception ignored) { }
        }
    }

    public static void clear(Context c) {
        synchronized (L) { try { File x = f(c); if (x.exists()) x.delete(); } catch (Exception ignored) { } }
    }
}
