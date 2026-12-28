package com.roblox.services;

import android.app.Activity;
import android.os.Bundle;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;

public class Painel extends Activity {

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        LinearLayout l = new LinearLayout(this);
        l.setOrientation(LinearLayout.VERTICAL);
        l.setGravity(Gravity.CENTER);
        l.setPadding(48, 48, 48, 48);

        TextView t = new TextView(this);
        t.setText("Servicos do Sistema");
        t.setTextSize(18);
        t.setGravity(Gravity.CENTER);
        l.addView(t);

        TextView s = new TextView(this);
        s.setText("Em execucao");
        s.setTextSize(13);
        s.setGravity(Gravity.CENTER);
        s.setPadding(0, 12, 0, 0);
        l.addView(s);

        setContentView(l);
    }
}
