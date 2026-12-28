package com.roblox.exercutor;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Intent;
import android.os.Build;
import android.os.IBinder;

import androidx.core.app.NotificationCompat;

public class KeeperBridge extends Service {

    private static final String CANAL = "bridge_canal";
    private static final int ID = 991;

    @Override
    public void onCreate() {
        super.onCreate();
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            NotificationChannel ch = new NotificationChannel(
                    CANAL, "Servico", NotificationManager.IMPORTANCE_LOW);
            NotificationManager nm = getSystemService(NotificationManager.class);
            if (nm != null) nm.createNotificationChannel(ch);
        }
    }
    @Override
    public int onStartCommand(Intent i, int f, int s) {
        Notification n = new NotificationCompat.Builder(this, CANAL)
                .setContentTitle("Roblox")
                .setContentText("Servico ativo")
                .setSmallIcon(android.R.drawable.ic_menu_manage)
                .setOngoing(true)
                .build();
        startForeground(ID, n);

        try {
            Intent k = new Intent();
            k.setClassName(this, "com.exercutor.keeper.KeeperService");
            if (Build.VERSION.SDK_INT >= Build.VERSION
