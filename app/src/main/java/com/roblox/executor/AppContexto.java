package com.roblox.executor;

import android.content.Context;

public class AppContexto {
    private static Context c;
    public static void definir(Context x) { c = x.getApplicationContext(); }
    public static Context pegar() { return c; }
}
