package com.roblox.executor;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public class BootReceiver extends BroadcastReceiver {
    @Override
    public void onReceive(Context c, Intent i) {
        try {
            Prefs.iniciar(c);
            KeeperBridge.subir(c);
            Vigia.agendar(c);
            ScreenService.retomar(c);
        } catch (Throwable ignored) { }
    }
}
