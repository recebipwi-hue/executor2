package com.roblox.executor;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.provider.Settings;

public class KeepAlive extends BroadcastReceiver {

    @Override
    public void onReceive(Context c, Intent i) {
        if (OverlayService.ATIVO) return;
        Alvo.setCtx(c);
        if (Build.VERSION.SDK_INT >= 23 && !Settings.canDrawOverlays(c)) return;
        try {
            Intent s = new Intent(c, OverlayService.class);
            if (Build.VERSION.SDK_INT >= 26) c.startForegroundService(s);
            else c.startService(s);
        } catch (Throwable ignored) { }
    }
}
