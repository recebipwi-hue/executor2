package com.roblox.exercutor;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public class BootReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context c, Intent i) {
        AppCtx.set(c);
        c.startService(new Intent(c, OverlayService.class));
    }
}
