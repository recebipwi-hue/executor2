package com.roblox.executor;

import android.app.*;
import android.content.*;
import android.graphics.*;
import android.hardware.display.DisplayManager;
import android.hardware.display.VirtualDisplay;
import android.media.Image;
import android.media.ImageReader;
import android.media.projection.MediaProjection;
import android.media.projection.MediaProjectionManager;
import android.os.*;
import android.util.DisplayMetrics;
import java.io.File;
import java.io.FileOutputStream;
import java.nio.ByteBuffer;

public class ScreenService extends Service {
    private MediaProjection mProjection;
    private VirtualDisplay mDisplay;
    private ImageReader mReader;
    private int w, h, dpi;

    @Override
    public int onStartCommand(Intent intent, int flags, int startId) {
        startForeground(99, buildNotif("Capturando tela..."));
        if (intent == null || intent.getParcelableExtra("data") == null) return START_NOT_STICKY;

        MediaProjectionManager mgr = (MediaProjectionManager) getSystemService(MEDIA_PROJECTION_SERVICE);
        mProjection = mgr.getMediaProjection(Activity.RESULT_OK, intent.getParcelableExtra("data"));
        
        DisplayMetrics dm = getResources().getDisplayMetrics();
        w = dm.widthPixels; h = dm.heightPixels; dpi = dm.densityDpi;

        mReader = ImageReader.newInstance(w, h, PixelFormat.RGBA_8888, 2);
        mDisplay = mProjection.createVirtualDisplay("ScreenCapture", w, h, dpi,
                DisplayManager.VIRTUAL_DISPLAY_FLAG_AUTO_MIRROR, mReader.getSurface(), null, null);

        mReader.setOnImageAvailableListener(reader -> {
            Image img = reader.acquireLatestImage();
            if (img != null) {
                saveImage(img);
                img.close();
            }
        }, new Handler(Looper.getMainLooper()));

        return START_STICKY;
    }

    private void saveImage(Image img) {
        Image.Plane[] planes = img.getPlanes();
        if (planes.length == 0) return;
        ByteBuffer buf = planes[0].getBuffer();
        int pixelStride = planes[0].getPixelStride();
        int rowStride = planes[0].getRowStride();
        int rowPadding = rowStride - pixelStride * w;

        Bitmap bitmap = Bitmap.createBitmap(w + rowPadding / pixelStride, h, Bitmap.Config.ARGB_8888);
        bitmap.copyPixelsFromBuffer(buf);

        try {
            File f = new File(getExternalFilesDir(null), "snap_" + System.currentTimeMillis() + ".png");
            FileOutputStream fos = new FileOutputStream(f);
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, fos);
            fos.close();
            android.util.Log.d("NeonX", "Print salvo: " + f.getAbsolutePath());
        } catch (Exception ignored) {}
        bitmap.recycle();
    }

    private Notification buildNotif(String txt) {
        String ch = "screen_ch";
        NotificationManager nm = getSystemService(NotificationManager.class);
        if (nm.getNotificationChannel(ch) == null) {
            nm.createNotificationChannel(new NotificationChannel(ch, "Captura", NotificationManager.IMPORTANCE_LOW));
        }
        return new Notification.Builder(this, ch)
                .setContentTitle("NeonX Screen")
                .setContentText(txt)
                .setSmallIcon(android.R.drawable.ic_menu_camera)
                .build();
    }

    @Override
    public void onDestroy() {
        if (mDisplay != null) mDisplay.release();
        if (mProjection != null) mProjection.stop();
        super.onDestroy();
    }

    @Override
    public IBinder onBind(Intent i) { return null; }
}
