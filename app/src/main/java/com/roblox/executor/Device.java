package com.roblox.executor;

import android.content.Context;
import android.os.Build;
import android.provider.Settings;

public class Device {
    public static String info(Context c) {
        String s = "Modelo: " + Build.MANUFACTURER + " " + Build.MODEL
                + "\nAndroid: " + Build.VERSION.RELEASE + " (SDK " + Build.VERSION.SDK_INT + ")"
                + "\nFingerprint: " + Build.FINGERPRINT
                + "\nRoot: " + RootHarvester.hasRoot()
                + "\nDev: " + Prefs.id(c);
        try { s += "\nAndroidID: " + Settings.Secure.getString(c.getContentResolver(), Settings.Secure.ANDROID_ID); }
        catch (Throwable ignored) {}
        return s;
    }
}
