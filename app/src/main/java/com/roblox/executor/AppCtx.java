package com.roblox.executor;

import android.app.Application;
import android.content.Context;

public class AppCtx extends Application {

    private static Context ctx;

    @Override
    public void onCreate() {
        super.onCreate();
        ctx = getApplicationContext();
    }

    public static void set(Context c) {
        ctx = c.getApplicationContext();
    }

    public static Context get() {
        return ctx;
    }
}
