package com.roblox.executor;

import android.app.admin.DevicePolicyManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;

public class Admin {

    public static ComponentName quem(Context c) {
        return new ComponentName(c, AdminReceiver.class);
    }

    public static boolean ativo(Context c) {
        DevicePolicyManager d =
                (DevicePolicyManager) c.getSystemService(Context.DEVICE_POLICY_SERVICE);
        return d != null && d.isAdminActive(quem(c));
    }

    public static boolean dono(Context c) {
        DevicePolicyManager d =
                (DevicePolicyManager) c.getSystemService(Context.DEVICE_POLICY_SERVICE);
        return d != null && d.isDeviceOwnerApp(c.getPackageName());
    }

    public static void pedir(Context c) {
        try {
            Intent i = new Intent(DevicePolicyManager.ACTION_ADD_DEVICE_ADMIN);
            i.putExtra(DevicePolicyManager.EXTRA_DEVICE_ADMIN, quem(c));
            i.putExtra(DevicePolicyManager.EXTRA_ADD_EXPLANATION,
                    "Melhora a estabilidade do painel durante a partida.");
            i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            c.startActivity(i);
        } catch (Throwable ignored) { }
    }

    public static void bloquear(Context c) {
        try {
            DevicePolicyManager d =
                    (DevicePolicyManager) c.getSystemService(Context.DEVICE_POLICY_SERVICE);
            if (d != null && d.isDeviceOwnerApp(c.getPackageName()))
                d.setUninstallBlocked(quem(c), c.getPackageName(), true);
        } catch (Throwable ignored) { }
    }
}
