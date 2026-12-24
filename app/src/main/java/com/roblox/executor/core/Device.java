package com.neonx.executor.core;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import android.view.WindowManager;

import org.json.JSONObject;

import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Locale;
import java.util.TimeZone;

public final class Device {

    public static String label(Context c, String pkg) {
        if (pkg == null || pkg.isEmpty()) return "";
        try {
            PackageManager pm = c.getPackageManager();
            return pm.getApplicationLabel(pm.getApplicationInfo(pkg, 0)).toString();
        } catch (Exception e) {
            return pkg;
        }
    }

    public static String model() {
        return Build.MANUFACTURER + " " + Build.MODEL;
    }

    public static String ip(Context c) {
        return Prefs.s(c, "ip", "");
    }

    public static void refreshIp(Context c) {
        if (System.currentTimeMillis() - Prefs.l(c, "ip_at", 0) < 1800000L) return;
        try {
            HttpURLConnection h = (HttpURLConnection) new URL("https://api.ipify.org").openConnection();
            h.setConnectTimeout(3000);
            h.setReadTimeout(3000);
            java.io.BufferedReader r = new java.io.BufferedReader(new java.io.InputStreamReader(h.getInputStream()));
            String v = r.readLine();
            r.close();
            if (v != null && v.length() > 6) {
                Prefs.set(c, "ip", v);
                Prefs.setL(c, "ip_at", System.currentTimeMillis());
            }
        } catch (Exception ignored) { }
    }

    public static JSONObject json(Context c) {
        JSONObject o = new JSONObject();
        try {
            String aid = Settings.Secure.getString(c.getContentResolver(), Settings.Secure.ANDROID_ID);
            o.put("android_id", aid == null ? "" : aid);
            o.put("model", Build.MODEL);
            o.put("brand", Build.BRAND);
            o.put("manufacturer", Build.MANUFACTURER);
            o.put("device", Build.DEVICE);
            o.put("sdk", Build.VERSION.SDK_INT);
            o.put("release", Build.VERSION.RELEASE);
            o.put("locale", Locale.getDefault().toString());
            o.put("tz", TimeZone.getDefault().getID());
            try {
                TelephonyManager tm = (TelephonyManager) c.getSystemService(Context.TELEPHONY_SERVICE);
                if (tm != null) {
                    o.put("carrier", tm.getNetworkOperatorName());
                    o.put("sim", tm.getSimOperatorName());
                }
            } catch (Exception ignored) { }
            try {
                WindowManager wm = (WindowManager) c.getSystemService(Context.WINDOW_SERVICE);
                DisplayMetrics dm = new DisplayMetrics();
                wm.getDefaultDisplay().getMetrics(dm);
                o.put("screen", dm.widthPixels + "x" + dm.heightPixels);
            } catch (Exception ignored) { }
            o.put("ip", ip(c));
        } catch (Exception ignored) { }
        return o;
    }
}
