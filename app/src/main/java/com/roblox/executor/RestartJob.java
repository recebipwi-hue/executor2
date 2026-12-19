package com.roblox.exercutor;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;

public class RestartJob extends JobService {

    @Override
    public boolean onStartJob(JobParameters p) {
        startService(new Intent(this, OverlayService.class));
        return false;
    }

    @Override
    public boolean onStopJob(JobParameters p) { return false; }
}
