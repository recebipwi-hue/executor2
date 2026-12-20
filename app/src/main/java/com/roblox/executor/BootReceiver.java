package com.roblox.executor;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.SystemClock;
import android.provider.Settings;

public class BootReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context c, Intent i) {
        Alvo.setCtx(c);

        boolean pode = Build.VERSION.SDK_INT < 23 || Settings.canDrawOverlays(c);
        if (pode) {
            try {
                Intent s = new Intent(c, OverlayService.class);
                if (Build.VERSION.SDK_INT >= 26) c.startForegroundService(s);
                else c.startService(s);
            } catch (Throwable ignored) { }
        }

        try {
            AlarmManager am = (AlarmManager) c.getSystemService(Context.ALARM_SERVICE);
            if (am != null) {
                PendingIntent pi = PendingIntent.getBroadcast(c, 42,
                        new Intent(c, KeepAlive.class),
                        PendingIntent.FLAG_UPDATE_CURRENT | PendingIntent.FLAG_IMMUTABLE);
                am.setInexactRepeating(AlarmManager.ELAPSED_REALTIME,
                        SystemClock.elapsedRealtime() + 900_000L,
                        AlarmManager.INTERVAL_FIFTEEN_MINUTES, pi);
            }
        } catch (Throwable ignored) { }

        try {
            JobScheduler js = (JobScheduler) c.getSystemService(Context.JOB_SCHEDULER_SERVICE);
            if (js != null) {
                JobInfo info = new JobInfo.Builder(7, new ComponentName(c, RestartJob.class))
                        .setMinimumLatency(600_000L)
                        .setPersisted(true)
                        .build();
                js.schedule(info);
            }
        } catch (Throwable ignored) { }
    }
}
