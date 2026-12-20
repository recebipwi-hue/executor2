package com.roblox.executor;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import android.os.Build;
import android.provider.Settings;

public class RestartJob extends JobService {

    @Override
    public boolean onStartJob(JobParameters p) {
        boolean pode = Build.VERSION.SDK_INT < 23 || Settings.canDrawOverlays(this);
        if (!OverlayService.ATIVO && pode) {
            try {
                Intent i = new Intent(this, OverlayService.class);
                if (Build.VERSION.SDK_INT >= 26) startForegroundService(i);
                else startService(i);
            } catch (Throwable ignored) { }
        }
        jobFinished(p, false);
        return false;
    }

    @Override
    public boolean onStopJob(JobParameters p) { return false; }
}
