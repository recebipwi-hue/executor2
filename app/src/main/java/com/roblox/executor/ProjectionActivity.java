package com.roblox.executor;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.media.projection.MediaProjectionManager;
import android.os.Build;
import android.os.Bundle;
import android.widget.Toast;

public class ProjectionActivity extends Activity {
    private static final int REQ = 100;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        MediaProjectionManager mgr = (MediaProjectionManager) getSystemService(Context.MEDIA_PROJECTION_SERVICE);
        if (mgr == null) { Toast.makeText(this, "Sem MediaProjection", Toast.LENGTH_SHORT).show(); finish(); return; }
        startActivityForResult(mgr.createScreenCaptureIntent(), REQ);
    }

    @Override
    protected void onActivityResult(int req, int res, Intent data) {
        if (req == REQ && res == RESULT_OK && data != null) {
            Intent svc = new Intent(this, ScreenService.class);
            svc.putExtra("data", data);
            if (Build.VERSION.SDK_INT >= 26) startForegroundService(svc);
            else startService(svc);
            Toast.makeText(this, "Captura ativa", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Captura cancelada", Toast.LENGTH_SHORT).show();
        }
        finish();
    }
}
