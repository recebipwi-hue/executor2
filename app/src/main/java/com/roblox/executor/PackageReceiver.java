package com.roblox.executor;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;

public class PackageReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context c, Intent i) {
        try {
            Uri u = i.getData();
            String pkg = u == null ? "" : u.getSchemeSpecificPart();
            if (!c.getPackageName().equals(pkg)) return;
            Prefs.setStart(c, System.currentTimeMillis());
            Prefs.setState(c, "pacote");
            BootReceiver.religar(c);
        } catch (Throwable ignored) { }
    }
}
