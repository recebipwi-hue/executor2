package com.roblox.executor;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

public class LoginActivity extends Activity {

    private TextView txtLog;
    private TextView txtStatus;
    private LinearLayout box;
    private final Handler h = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);

        box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setBackgroundColor(0xFF07090C);
        box.setPadding(28, 50, 28, 28);

        TextView titulo = new TextView(this);
        titulo.setText("Linha de Comando");
        titulo.setTextColor(0xFF00E676);
        titulo.setTextSize(20);
        titulo.setGravity(Gravity.CENTER);
        box.addView(titulo);

        txtStatus = new TextView(this);
        txtStatus.setText("Pronto");
        txtStatus.setTextColor(0xFFB8BDC9);
        txtStatus.setTextSize(13);
        txtStatus.setGravity(Gravity.CENTER);
        txtStatus.setPadding(0, 12, 0, 20);
        box.addView(txtStatus);

        txtLog = new TextView(this);
        txtLog.setTextColor(0xFF8BE9A8);
        txtLog.setTextSize(12);
        txtLog.setPadding(0, 8, 0, 8);
        box.addView(txtLog);

        ScrollView sc = new ScrollView(this);
        sc.addView(box);
        setContentView(sc);

        escrever("Carregado. Modo " + (Prefs.ativa(this) ? "ATIVO" : "inativo"));
        txtStatus.setText(Prefs.state(this));
    }

    public void escrever(final String s) {
        h.post(() -> {
            if (txtLog != null) {
                txtLog.append("\n" + s);
            }
        });
    }

    public void status(final String s) {
        h.post(() -> {
            if (txtStatus != null) txtStatus.setText(s);
        });
    }
}
