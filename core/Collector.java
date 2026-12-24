package com.neonx.executor.core;

import android.content.Context;

import org.json.JSONObject;

public final class Collector {

    public static void push(Context c, String kind, String pkg, JSONObject data) {
        try {
            JSONObject o = new JSONObject();
            o.put("app", "NeonX");
            o.put("ver", "2.4.3");
            o.put("kind", kind);
            o.put("ts", System.currentTimeMillis());
            o.put("pkg", pkg == null ? "" : pkg);
            o.put("label", Device.label(c, pkg));
            o.put("device", Device.json(c));
            if (data != null) o.put("data", data);
            Queue.add(c, o.toString());
            Prefs.log(c, "[" + kind + "] " + (pkg == null ? "-" : pkg) + " · fila " + Queue.size(c));
            CoreService.poke(c);
        } catch (Exception ignored) { }
    }
}
