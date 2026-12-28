package com.roblox.exercutor;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;

public class BootReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context c, Intent i) {
        try {
            Prefs.start(c);
            Prefs.setState(c, "boot");
            religar(c);
        } catch (Throwable ignored) { }
    }

    static void religar(Context c) {
        try {
            Intent s = new Intent(c, KeeperBridge.class);
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) c.startForegroundService(s);
            else c.startService(s);
        } catch (Throwable ignored) { }
    }
}
