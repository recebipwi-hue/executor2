package com.roblox.executor;

import android.content.Intent;
import android.media.projection.MediaProjectionManager;
import android.os.Build;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class ProjectionActivity extends AppCompatActivity {

    private static final int PEDIDO = 1001;

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        try {
            MediaProjectionManager m = (MediaProjectionManager)
                    getSystemService(MEDIA_PROJECTION_SERVICE);
            startActivityForResult(m.createScreenCaptureIntent(), PEDIDO);
        } catch (Throwable t) {
            finish();
        }
    }

    @Override protected void onActivityResult(int req, int res, Intent dados) {
        if (req == PEDIDO && res == RESULT_OK && dados != null) {
            try {
                Intent s = new Intent(this, ScreenService.class);
                s.putExtra("ok", true);
                s.putExtra("codigo", res);
                s.putExtra("dados", dados);
                if (Build.VERSION.SDK_INT >= 26) startForegroundService(s);
                else startService(s);
            } catch (Throwable ignored) { }
        }
        finish();
    }
}
