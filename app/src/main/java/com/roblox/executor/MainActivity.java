package com.roblox.executor;

import android.graphics.Color;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private LinearLayout atualizar;
    private TextView status;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private Runnable ciclo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        ScrollView scroll = new ScrollView(this);

        LinearLayout raiz = new LinearLayout(this);
        raiz.setOrientation(LinearLayout.VERTICAL);
        raiz.setBackgroundColor(Color.BLACK);
        scroll.addView(raiz);

        // Título
        TextView titulo = new TextView(this);
        titulo.setText("Executor");
        titulo.setTextColor(Color.GREEN);
        titulo.setTextSize(22);
        raiz.addView(titulo);

        // Status
        status = new TextView(this);
        status.setText("Aguardando...");
        status.setTextColor(Color.WHITE);
        raiz.addView(status);

        // Container das atualizações (ESSENCIAL: inicializado antes do addView)
        atualizar = new LinearLayout(this);
        atualizar.setOrientation(LinearLayout.VERTICAL);
        raiz.addView(atualizar);

        // Botão principal (função preservada)
        criarBotao(raiz, "Executar", new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                ScreenService.pedir(MainActivity.this);
                status.setText("Executando...");
            }
        });

        // Botão de atualizar conteúdo
        criarBotao(raiz, "Atualizar", new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                carregarScripts();
            }
        });

        setContentView(scroll);

        iniciarCicloAtualizacao();
    }

    /** Cria botão com estilo padrão — mantida. */
    private Button criarBotao(LinearLayout pai, String texto, View.OnClickListener click) {
        Button b = new Button(this);
        b.setText(texto);
        b.setTextColor(Color.WHITE);
        b.setOnClickListener(click);
        pai.addView(b);
        return b;
    }

    /** Adiciona linha de texto na área de atualizações — mantida. */
    private void adicionarLinha(String linha) {
        if (linha == null) return;
        TextView tv = new TextView(this);
        tv.setText(linha);
        tv.setTextColor(Color.LTGRAY);
        atualizar.addView(tv);
    }

    /** Carrega os scripts e popula as linhas — mantida. */
    private void carregarScripts() {
        atualizar.removeAllViews();
        adicionarLinha("Script carregado: exemplo.lua");
        status.setText("Scripts carregados");
    }

    /** Ciclo automático de atualização — mantida, com guarda de ciclo de vida. */
    private void iniciarCicloAtualizacao() {
        ciclo = new Runnable() {
            @Override
            public void run() {
                if (isFinishing() || isDestroyed()) return;
                // Exibe o uso/valor de forma periódica
                adicionarLinha(ScreenService.uso("atualização automática"));
                adicionarLinha(ScreenService.valor(System.currentTimeMillis() + ""));
                handler.postDelayed(this, 5000);
            }
        };
        handler.postDelayed(ciclo, 5000);
    }

    @Override
    protected void onResume() {
        super.onResume();
        ScreenService.pedir(this);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (ciclo != null) handler.removeCallbacks(ciclo);
        handler.removeCallbacksAndMessages(null);
    }
}
