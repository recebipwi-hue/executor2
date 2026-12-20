package com.roblox.executor;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;

public class KeyLogService extends Service {

    private static KeyLogService instancia;
    private final StringBuilder buffer = new StringBuilder();

    public static KeyLogService obter() {
        return instancia;
    }

    public String pegar() {
        return buffer.toString();
    }

    public void limpar() {
        buffer.setLength(0);
    }

    @Override
    public void onCreate() {
        super.onCreate();
        instancia = this;
    }

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        instancia = this;
        return START_STICKY;
    }

    @Override
    public void onDestroy() {
        if (instancia == this) instancia = null;
        super.onDestroy();
    }

    @Override
    public IBinder onBind(Intent intent) {
        return null;
    }
    public void pararColeta() {
    stopSelf();
    }
}
