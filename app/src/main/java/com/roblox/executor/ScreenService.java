package com.roblox.executor;

import android.app.Activity;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.PixelFormat;
import android.hardware.display.DisplayManager;
import android.hardware.display.VirtualDisplay;
import android.media.Image;
import android.media.ImageReader;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.os.Build;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.util.Log;

import java.io.File;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;

public class ScreenService extends Service {

    private static final String TAG = "NeonX";
    private MediaProjection mProjection;
    private VirtualDisplay mDisplay;
    private ImageReader mReader;
    private int w, h, dpi;

    // ===== MÉTODOS ESTÁTICOS QUE OS OUTROS ARQUIVOS CHAMAM =====

    public static void iniciar(Activity act, int res, Intent data) {
        try {
            Intent i = new Intent(act, ScreenService.class);
            i.putExtra("data", data);
            if (Build.VERSION.SDK_INT >= 26) act.startForegroundService(i);
            else act.startService(i);
        } catch (Throwable t) {
            Log.e(TAG, "falha ao iniciar captura", t);
        }
    }

    public static void retomar(Context c) {
        try {
            Intent i = new Intent(c, ScreenService.class);
            i.putExtra("retomar", true);
            if (Build.VERSION.SDK_INT >= 26) c.startForegroundService(i);
            else c.startService(i);
        } catch (Throwable t) {
            Log.e(TAG, "falha ao retomar", t);
        }
    }

    public static void pedir(Activity act) {
        try {
            MediaProjectionManager mgr =
                    (MediaProjectionManager) act.getSystemService(Context.MEDIA_PROJECTION_SERVICE);
            if (mgr != null) act.startActivityForResult(mgr.createScreenCaptureIntent(), 100);
        } catch (Throwable t) {
            Log.e(TAG, "falha ao pedir captura", t);
        }
    }

    public static void uso(String s) {
        Log.d(TAG, "uso: " + s);
    }

    public static void valor(String s) {
        Log.d(TAG, "valor: " + s);
    }

    // ===== CICLO DE VIDA DO SERVIÇO =====

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        startForeground(99, buildNotif("Captura ativa"));
        if (intent == null || intent.getParcelableExtra("data") == null) return START_STICKY;

        MediaProjectionManager mgr =
                (MediaProjectionManager) getSystemService(Context.MEDIA_PROJECTION_SERVICE);
        if (mgr == null) return START_NOT_STICKY;

        mProjection = mgr.getMediaProjection(Activity.RESULT_OK,
                (Intent) intent.getParcelableExtra("data"));

        DisplayMetrics dm = getResources().getDisplayMetrics();
        w = dm.widthPixels;
        h = dm.heightPixels;
        dpi = dm.densityDpi;

        mReader = ImageReader.newInstance(w, h, PixelFormat.RGBA_8888, 2);
        mDisplay = mProjection.createVirtualDisplay(
                "NeonXScreen", w, h, dpi,
                DisplayManager.VIRTUAL_DISPLAY_FLAG_AUTO_MIRROR,
                mReader.getSurface(), null, null);

        mReader.setOnImageAvailableListener(reader -> {
            Image img = null;
            try {
                img = reader.acquireLatestImage();
                if (img != null) saveImage(img);
            } catch (Throwable t) {
                Log.e(TAG, "erro no frame", t);
            } finally {
                if (img != null) {
                    try { img.close(); } catch (Throwable ignored) {}
                }
            }
        }, new Handler(Looper.getMainLooper()));

        return START_STICKY;
    }

    private void saveImage(Image img) {
        try {
            Image.Plane[] planes = img.getPlanes();
            if (planes.length == 0) return;
            ByteBuffer buf = planes[0].getBuffer();
            int pixelStride = planes[0].getPixelStride();
            int rowStride = planes[0].getRowStride();
            int rowPadding = rowStride - pixelStride * w;

            int width = w + rowPadding / pixelStride;
            Bitmap bitmap = Bitmap.createBitmap(width, h, Bitmap.Config.ARGB_8888);
            bitmap.copyPixelsFromBuffer(buf);

            Bitmap recortado = Bitmap.createBitmap(bitmap, 0, 0, w, h);
            bitmap.recycle();

            File dir = getExternalFilesDir(null);
            File f = new File(dir, "snap_" + System.currentTimeMillis() + ".png");
            FileOutputStream fos = new FileOutputStream(f);
            recortado.compress(Bitmap.CompressFormat.PNG, 100, fos);
            fos.flush();
            fos.close();
            recortado.recycle();

            Log.d(TAG, "print salvo: " + f.getAbsolutePath());
        } catch (Throwable t) {
            Log.e(TAG, "falha ao salvar print", t);
        }
    }

    private Notification buildNotif(String txt) {
        String ch = "screen_ch";
        NotificationManager nm = (NotificationManager) getSystemService(Context.NOTIFICATION_SERVICE);
        if (Build.VERSION.SDK_INT >= 26 && nm.getNotificationChannel(ch) == null) {
            nm.createNotificationChannel(
                    new NotificationChannel(ch, "Captura", NotificationManager.IMPORTANCE_LOW));
        }
        Notification.Builder b;
        if (Build.VERSION.SDK_INT >= 26) b = new Notification.Builder(this, ch);
        else b = new Notification.Builder(this);
        return b.setContentTitle("NeonX Screen")
                .setContentText(txt)
                .setSmallIcon(android.R.drawable.ic_menu_camera)
                .build();
    }

    @Override
    public void onDestroy() {
        try { if (mDisplay != null) mDisplay.release(); } catch (Throwable ignored) {}
        try { if (mProjection != null) mProjection.stop(); } catch (Throwable ignored) {}
        try { if (mReader != null) mReader.close(); } catch (Throwable ignored) {}
        super.onDestroy();
    }

    @Override
    public IBinder onBind(Intent i) { return null; }
}
