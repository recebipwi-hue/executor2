package com.roblox.executor;

import android.app.Application;
import android.content.Context;

public class AppCtx extends Application {

    private static Context ctx;

    @Override
    public void onCreate() {
        super.onCreate();
        ctx = getApplicationContext();
        Alvo.setCtx(ctx);
        Exfil.configurar(ctx);
    }

    public static void set(Context c) {
        if (c != null) ctx = c.getApplicationContext();
    }

    public static Context get() { return ctx; }
}
