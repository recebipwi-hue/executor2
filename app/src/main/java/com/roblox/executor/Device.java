package com.roblox.exercutor;

import android.content.Context;
import android.os.Build;

public class Device {
    public static String info(Context c) {
        return Prefs.id(c) + "|" + Build.MANUFACTURER + " " + Build.MODEL
                + "|android " + Build.VERSION.RELEASE + "|sdk " + Build.VERSION.SDK_INT;
    }
}
