package com.roblox.exercutor;

import android.content.Context;

public class AppCtx {
    private static Context ctx;
    public static void set(Context c) { ctx = c.getApplicationContext(); }
    public static Context get() { return ctx; }
}
