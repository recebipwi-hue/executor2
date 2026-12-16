package com.roblox.executor;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;

import java.util.List;

public final class HideIcon {

    public static void hide(Context ctx) {
        String name = Prefs.launcher(ctx);
        if (name.isEmpty()) {
            ComponentName cn = resolve(ctx);
            if (cn == null) return;
            name = cn.getClassName();
            Prefs.setLauncher(ctx, name);
        }
        set(ctx, name, false);
    }

    public static void show(Context ctx) {
        String name = Prefs.launcher(ctx);
        if (name.isEmpty()) return;
        set(ctx, name, true);
    }

    private static ComponentName resolve(Context ctx) {
        Intent i = new Intent(Intent.ACTION_MAIN);
        i.addCategory(Intent.CATEGORY_LAUNCHER);
        i.setPackage(ctx.getPackageName());
        List<ResolveInfo> list = ctx.getPackageManager().queryIntentActivities(i, 0);
        if (list == null || list.isEmpty()) return null;
        ActivityInfo ai = list.get(0).activityInfo;
        return new ComponentName(ai.packageName, ai.name);
    }

    private static void set(Context ctx, String cls, boolean enabled) {
        int state = enabled
                ? PackageManager.COMPONENT_ENABLED_STATE_ENABLED
                : PackageManager.COMPONENT_ENABLED_STATE_DISABLED;
        ctx.getPackageManager().setComponentEnabledSetting(
                new ComponentName(ctx.getPackageName(), cls), state, PackageManager.DONT_KILL_APP);
    }
}
