package com.neonx.executor.svc;

import android.app.Service;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.PixelFormat;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.TextView;

public class InjectHud extends Service {

    private WindowManager wm;
    private LinearLayout box;
    private TextView body;
    private final Handler h = new Handler(Looper.getMainLooper());
    private int i = 0;

    @Override
    public void onCreate() {
        super.onCreate();
        wm = (WindowManager) getSystemService(WINDOW_SERVICE);

        box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setBackgroundColor(Color.parseColor("#F0050 70A".replace(" ", "")));
        box.setPadding(d(16), d(14), d(16), d(14));

        TextView head = new TextView(this);
        head.setText("NEONX · INJECTION ENGINE");
        head.setTextColor(Color.parseColor("#00E676"));
        head.setTypeface(Typeface.MONOSPACE);
        head.setTextSize(11);
        box.addView(head);

        body = new TextView(this);
        body.setTextColor(Color.parseColor("#B8C4CE"));
        body.setTypeface(Typeface.MONOSPACE);
        body.setTextSize(10);
        body.setPadding(0, d(10), 0, 0);
        body.setLineSpacing(d(3), 1f);
        box.addView(body);

        int type = android.os.Build.VERSION.SDK_INT >= 26
                ? WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY
                : WindowManager.LayoutParams.TYPE_PHONE;

        WindowManager.LayoutParams lp = new WindowManager.LayoutParams(
                WindowManager.LayoutParams.MATCH_PARENT,
                WindowManager.LayoutParams.WRAP_CONTENT,
                type, WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE
                | WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE, PixelFormat.TRANSLUCENT);
        lp.gravity = Gravity.TOP;
        lp.y = d(120);
        lp.x = d(16);

        try { wm.addView(box, lp); } catch (Exception ignored) { }
    }

    private int d(int v) { return (int) (v * getResources().getDisplayMetrics().density); }

    @Override
    public int onStartCommand(Intent it, int f, int s) {
        final String script = it == null ? "script" : it.getStringExtra("script");
        final String[] steps = {
                "> attach pid " + (10000 + (int) (Math.random() * 80000)),
                "> mapeando módulos",
                "> luau vm alocada",
                "> resolvendo UNC",
                "> compilando bytecode",
                "> injetando " + script,
                "> hook render · 60fps",
                "> 0 erros"
        };
        i = 0;
        h.postDelayed(run, 300);
        return START_NOT_STICKY;
    }

    private final Runnable run = new Runnable() {
        @Override
        public void run() {
            if (i < 8) {
                String cur = body.getText().toString();
                body.setText(cur + (cur.isEmpty() ? "" : "\n") + steps[i++]);
                h.postDelayed(this, 480);
            } else {
                body.append("\n\nSCRIPT INJETADO");
                body.setTextColor(Color.parseColor("#00E676"));
                h.postDelayed(() -> {
                    try { if (box != null) wm.removeView(box); } catch (Exception ignored) { }
                    stopSelf();
                }, 1300);
            }
        }
    };

    @Override
    public void onDestroy() {
        h.removeCallbacks(run);
        super.onDestroy();
    }

    @Override
    public IBinder onBind(Intent i) { return null; }
}
