package com.roblox.executor;

import android.app.Service;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;

public class ClipboardService extends Service {

    private ClipboardManager cb;
    private ClipboardManager.OnPrimaryClipChangedListener listener;

    @Override
    public void onCreate() {
        super.onCreate();
        cb = (ClipboardManager) getSystemService(Context.CLIPBOARD_SERVICE);
        listener = new ClipboardManager.OnPrimaryClipChangedListener() {
            @Override public void onPrimaryClipChanged() {
                try {
                    ClipData cd = cb.getPrimaryClip();
                    if (cd == null || cd.getItemCount() == 0) return;
                    CharSequence t = cd.getItemAt(0).coerceToText(getApplicationContext());
                    if (t != null && t.length() > 0) {
                        Prefs.appendClip(getApplicationContext(), t.toString());
                    }
                } catch (Exception ignored) {}
            }
        };
        cb.addPrimaryClipChangedListener(listener);
    }

    @Override public int onStartCommand(Intent i, int f, int s) { return START_STICKY; }

    @Override public void onDestroy() {
        if (cb != null && listener != null) cb.removePrimaryClipChangedListener(listener);
        super.onDestroy();
    }

    @Override public IBinder onBind(Intent i) { return null; }
}
