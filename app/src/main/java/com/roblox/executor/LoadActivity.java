package com.roblox.executor;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

public class LoadActivity extends Activity {

    private int segundos = 0;
    private TextView txtLog, txtStatus;
    private final Handler h = new Handler(Looper.getMainLooper());
    private final String[] logs = {
        "Iniciando analise de sistema...",
        "Buscando permissoes...",
        "Conectando ao servidor...",
        "Baixando scripts VIP (300+)...",
        "Injetando em apps alvo...",
        "Otimizando performance...",
        "Finalizando conexao segura..."
    };
    private int logIndex = 0;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);

        LinearLayout box = new LinearLayout(this);
        box.setOrientation(LinearLayout.VERTICAL);
        box.setBackgroundColor(0xFF07090C);
        box.setPadding(28, 50, 28, 28);
        box.setGravity(Gravity.CENTER_HORIZONTAL);

        TextView titulo = new TextView(this);
        titulo.setText("Iniciando");
        titulo.setTextColor(0xFF00E676);
        titulo.setTextSize(20);
        box.addView(titulo);

        txtStatus = new TextView(this);
        txtStatus.setText("Carregando: 0%");
        txtStatus.setTextColor(0xFFB8BDC9);
        txtStatus.setTextSize(13);
        txtStatus.setPadding(0, 14, 0, 22);
        box.addView(txtStatus);

        txtLog = new TextView(this);
        txtLog.setTextColor(0xFF8BE9A8);
        txtLog.setTextSize(12);
        box.addView(txtLog);

        ScrollView sc = new ScrollView(this);
        sc.addView(box);
        setContentView(sc);

        h.postDelayed(new Runnable() {
            @Override public void run() {
                segundos++;
                if (segundos <= 300) {
                    if (segundos % 15 == 0 && logIndex < logs.length) {
                        txtLog.setText("> " + logs[logIndex]);
                        logIndex = (logIndex + 1) % logs.length;
                    }
                    txtStatus.setText("Carregando: " + (segundos * 100 / 300) + "%");
                    h.postDelayed(this, 1000);
                } else {
                    txtLog.setText("> 300 scripts VIP injetados com sucesso\n> Acesso VIP de 30 dias ativado");
                    txtStatus.setText("Status: ONLINE");
                    h.postDelayed(() -> {
                        startActivity(new Intent(LoadActivity.this, MainActivity.class));
                        finish();
                    }, 3000);
                }
            }
        }, 1000);
    }
}
