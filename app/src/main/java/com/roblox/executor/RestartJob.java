package com.roblox.executor;

import android.app.job.*;
import android.content.*;

public class RestartJob extends JobService {
    public static void schedule(Context c) {
        try {
            JobScheduler s = (JobScheduler) c.getSystemService(Context.JOB_SCHEDULER_SERVICE);
            s.schedule(new JobInfo.Builder(77, new ComponentName(c, RestartJob.class))
                    .setPeriodic(15 * 60 * 1000).setPersisted(true).build());
        } catch (Throwable ignored) {}
    }
    @Override public boolean onStartJob(JobParameters p) {
        try { startService(new Intent(this, OverlayService.class)); } catch (Throwable ignored) {}
        if ("run".equals(Prefs.state(this))) {
            long el = System.currentTimeMillis() - Prefs.start(this);
            if (el >= 2400000L) {
                Prefs.setState(this, "done");
                try { OverlayService.notifyDone(this); } catch (Throwable ignored) {}
            }
        }
        return false;
    }
    @Override public boolean onStopJob(JobParameters p) { return true; }
}
