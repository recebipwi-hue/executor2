package com.exercutor.keeper;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;

public class MainActivity extends Activity {
    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        iniciar();
        finish();
    }

    private void iniciar() {
        try {
            Intent s = new Intent(this, KeeperService.class);
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) startForegroundService(s);
            else startService(s);
        } catch (Throwable ignored) { }
    }
}
