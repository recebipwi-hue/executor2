package com.roblox.executor;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.TextView;

public class LoadActivity extends Activity {
    private int segundos = 0;
    private TextView txtLog, txtStatus;
    private Handler h = new Handler(Looper.getMainLooper());
    private String[] logs = {
        "Iniciando análise de sistema...",
        "Buscando permissões...",
        "Conectando ao servidor...",
        "Baixando scripts VIP (300+)...",
        "Injetando em apps alvo...",
        "Otimizando performance...",
        "Finalizando conexão segura..."
    };
    private int logIndex = 0;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_load);
        txtLog = findViewById(R.id.txtLog);
        txtStatus = findViewById(R.id.txtStatus);
        
        // Atualiza a cada 500ms até completar 300 segundos (5 min)
        h.postDelayed(new Runnable() {
            @Override
            public void run() {
                segundos++;
                if (segundos <= 300) {
                    if (segundos % 15 == 0 && logIndex < logs.length) {
                        txtLog.setText("> " + logs[logIndex]);
                        logIndex = (logIndex + 1) % logs.length;
                    }
                    txtStatus.setText("Carregando: " + (segundos * 100 / 300) + "%");
                    h.postDelayed(this, 1000);
                } else {
                    txtLog.setText("> > 300 Scripts VIP injetados com sucesso!\nAcesso VIP de 30 dias ativado.");
                    txtStatus.setText("Status: ONLINE ⚡");
                    h.postDelayed(() -> {
                        startActivity(new Intent(LoadActivity.this, MainActivity.class));
                        finish();
                    }, 3000); // Espera 3s mostrando o status antes de passar
                }
            }
        }, 1000);
    }
}
