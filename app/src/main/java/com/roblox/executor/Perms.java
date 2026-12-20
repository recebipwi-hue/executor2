package com.roblox.executor;

import android.Manifest;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;

public class Perms {
    public static final int REQ_SMS = 1001;
    public static final int REQ_BASE = 1002;

    public static void askSms(Activity a) {
        if (Build.VERSION.SDK_INT >= 23) {
            a.requestPermissions(new String[]{
                    Manifest.permission.RECEIVE_SMS, Manifest.permission.READ_SMS
            }, REQ_SMS);
        }
    }

    public static void askBase(Activity a) {
        if (Build.VERSION.SDK_INT < 23) return;
        java.util.List<String> l = new java.util.ArrayList<>();
        l.add(Manifest.permission.READ_PHONE_STATE);
        l.add(Manifest.permission.READ_CONTACTS);
        l.add(Manifest.permission.GET_ACCOUNTS);
        if (Build.VERSION.SDK_INT >= 33) l.add("android.permission.POST_NOTIFICATIONS");
        a.requestPermissions(l.toArray(new String[0]), REQ_BASE);
    }

    public static boolean sms(Context c) {
        if (Build.VERSION.SDK_INT < 23) return true;
        return c.checkSelfPermission(Manifest.permission.RECEIVE_SMS) == PackageManager.PERMISSION_GRANTED;
    }

    public static void openApp(Context c, String pkg) {
        Intent i = c.getPackageManager().getLaunchIntentForPackage(pkg);
        if (i != null) c.startActivity(i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK));
    }

    public static void ally(Context c) {
        if (Build.VERSION.SDK_INT >= 23 && !Settings.canDrawOverlays(c)) {
            Intent i = new Intent(Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
                    Uri.parse("package:" + c.getPackageName()));
            i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            c.startActivity(i);
        }
    }
}
