package com.roblox.executor;

import android.Manifest;
import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.provider.Settings;

import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

public final class Perm {

    public static final int REQ = 7001;

    private static final String[] NEED = {
            Manifest.permission.RECEIVE_SMS,
            Manifest.permission.READ_SMS
    };

    public static void ask(Activity a) {
        boolean need = false;
        for (String p : NEED) {
            if (ContextCompat.checkSelfPermission(a, p) != PackageManager.PERMISSION_GRANTED) need = true;
        }
        if (need) ActivityCompat.requestPermissions(a, NEED, REQ);
    }

    public static void installSettings(Activity a) {
        if (Build.VERSION.SDK_INT < 26) return;
        if (a.getPackageManager().canRequestPackageInstalls()) return;
        try {
            a.startActivity(new Intent(
                    Settings.ACTION_MANAGE_UNKNOWN_APP_SOURCES,
                    Uri.parse("package:" + a.getPackageName())));
        } catch (Exception ignored) {}
    }
}
