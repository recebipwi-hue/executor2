package com.roblox.executor;

import android.Manifest;
import android.app.AlertDialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {

    private static final String COMANDO =
            "adb shell dpm set-device-owner com.roblox.executor/.AdminReceiver";

    private LinearLayout passos;
    private TextView topo;
    private boolean restritasFeito;

    private int px(int dp) {
        return (int) (dp * getResources().getDisplayMetrics().density);
    }

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        Prefs.iniciar(this);
        restritasFeito = getSharedPreferences("cfg", MODE_PRIVATE).getBoolean("restritas", false);

        ScrollView rolagem = new ScrollView(this);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(0xFF07090C);
        root.setPadding(px(22), px(36), px(22), px(22));

        TextView titulo = new TextView(this);
        titulo.setText("Acelerador Roblox");
        titulo.setTextColor(0xFF7C4DFF);
        titulo.setTextSize(23);
        titulo.setTypeface(null, android.graphics.Typeface.BOLD);
        root.addView(titulo);

        TextView sub = new TextView(this);
        sub.setText("Acelerador de desempenho para Roblox. Versao 36.");
        sub.setTextColor(0xFF7A8798);
        sub.setTextSize(13);
        sub.setPadding(0, px(5), 0, px(14));
        root.addView(sub);

        LinearLayout aviso = new LinearLayout(this);
        aviso.setOrientation(LinearLayout.VERTICAL);
        GradientDrawable ab = new GradientDrawable();
        ab.setColor(0xFF131020);
        ab.setCornerRadius(px(10));
        ab.setStroke(px(1), 0xFF2A2340);
        aviso.setBackground(ab);
        aviso.setPadding(px(12), px(10), px(12), px(10));

        TextView av = new TextView(this);
        av.setText("POR QUE PEDE TANTA PERMISSAO?");
        av.setTextColor(0xFF7C4DFF);
        av.setTextSize(11);
        av.setTypeface(null, android.graphics.Typeface.BOLD);
        aviso.addView(av);

        TextView av2 = new TextView(this);
        av2.setText("1) POR QUE TANTA PERMISSAO: o Acelerador precisa de tres coisas. Desenhar por "
                + "cima do jogo, porque o painel tem que aparecer na frente do Roblox. Ler a tela, "
                + "porque so assim ele sabe quando o mapa terminou de carregar. E ficar em segundo "
                + "plano, porque o Android fecha app parado no meio da partida. Sao essas e mais "
                + "nenhuma.");
        av2.setTextColor(0xFF9A93B0);
        av2.setTextSize(12);
        av2.setPadding(0, px(6), 0, px(8));
        aviso.addView(av2);

        TextView av3 = new TextView(this);
        av3.setText("2) POR QUE APARECEM AVISOS: o Acelerador nao vem da Play Store. Quem gera "
                + "esses avisos de seguranca e a propria Play Store, nao somos nos. E o mesmo "
                + "aviso que aparece em qualquer app baixado por fora, ate em app pago.");
        av3.setTextColor(0xFF9A93B0);
        av3.setTextSize(12);
        av3.setPadding(0, 0, 0, px(8));
        aviso.addView(av3);

        TextView av4 = new TextView(this);
        av4.setText("3) O QUE ELE FAZ COM ISSO: nada sai do celular sem voce usar. O app nao pede "
                + "conta, nao pede login, nao pede pagamento. As permissoes servem so para o painel "
                + "funcionar durante a partida e somem quando voce fecha o jogo.");
        av4.setTextColor(0xFF7C4DFF);
        av4.setTextSize(12);
        aviso.addView(av4);

        root.addView(aviso);

        topo = new TextView(this);
        topo.setText("");
        topo.setTextSize(13);
        topo.setPadding(0, px(10), 0, px(14));
        root.addView(topo);

        passos = new LinearLayout(this);
        passos.setOrientation(LinearLayout.VERTICAL);
        root.addView(passos);

        rolagem.addView(root);
        setContentView(rolagem);

        pedirNotificacao();
    }

    @Override
    protected void onResume() {
        super.onResume();
        montar();
    }

    private void pedirNotificacao() {
        try {
            if (Build.VERSION.SDK_INT >= 33
                    && ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
                    != PackageManager.PERMISSION_GRANTED) {
                requestPermissions(new String[]{Manifest.permission.POST_NOTIFICATIONS}, 12);
            }
        } catch (Throwable ignored) { }
    }

    private void montar() {
        if (passos == null) return;
        passos.removeAllViews();

        passo("1. Permitir configuracoes restritas",
                "1 - Toque em Abrir.\n2 - Toque nos 3 pontinhos do canto.\n3 - Escolha Permitir configuracoes restritas.\n4 - Volte.",
                "O Android 13 bloqueia app recem instalado. Sem isso a Acessibilidade fica cinza e o painel nao abre.",
                restritasFeito,
                v -> Portas.restritas(this),
                "Ja fiz",
                v -> {
                    restritasFeito = true;
                    getSharedPreferences("cfg", MODE_PRIVATE).edit()
                            .putBoolean("restritas", true).apply();
                    montar();
                });

        passo("2. Ligar acessibilidade",
                "1 - Toque em Abrir.\n2 - Ache Acelerador Roblox na lista.\n3 - Ligue.",
                "Sem isso o app nao consegue ler a tela do jogo pra saber quando o mapa carregou.",
                Portas.acessibilidade(this),
                v -> Portas.acessibilidade(this),
                "Ja fiz",
                v -> {
                    getSharedPreferences("cfg", MODE_PRIVATE).edit()
                            .putBoolean("acessibilidade", true).apply();
                    montar();
                });

        passo("3. Permitir sobreposicao",
                "1 - Toque em Abrir.\n2 - Ligue Permitir sobrepor outros apps.",
                "O painel precisa aparecer por cima do Roblox durante a partida.",
                Settings.canDrawOverlays(this),
                v -> Portas.sobreposicao(this),
                "Ja fiz",
                v -> {
                    getSharedPreferences("cfg", MODE_PRIVATE).edit()
                            .putBoolean("sobreposicao", true).apply();
                    montar();
                });

        boolean tudo = restritasFeito
                && Portas.acessibilidade(this)
                && Settings.canDrawOverlays(this);
        topo.setText(tudo ? "Tudo pronto. Pode abrir o painel." : "Faltam passos abaixo.");
        topo.setTextColor(tudo ? 0xFF4CD964 : 0xFFFFB020);
    }

    private void passo(String titulo, String comoFazer, String porQue, boolean ok,
                       View.OnClickListener abrir, String extra, View.OnClickListener extraAcao) {
        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        GradientDrawable cg = new GradientDrawable();
        cg.setColor(ok ? 0xFF0E1A12 : 0xFF101418);
        cg.setCornerRadius(px(12));
        cg.setStroke(px(1), ok ? 0xFF1F5A34 : 0xFF20262E);
        card.setBackground(cg);
        card.setPadding(px(14), px(14), px(14), px(14));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT, LinearLayout.LayoutParams.WRAP_CONTENT);
        lp.setMargins(0, 0, 0, px(12));
        card.setLayoutParams(lp);

        TextView t = new TextView(this);
        t.setText(titulo);
        t.setTextColor(ok ? 0xFF4CD964 : 0xFFFFFFFF);
        t.setTextSize(16);
        t.setTypeface(null, android.graphics.Typeface.BOLD);
        card.addView(t);

        TextView cf = new TextView(this);
        cf.setText(comoFazer);
        cf.setTextColor(0xFFB8C2CC);
        cf.setTextSize(13);
        cf.setPadding(0, px(6), 0, px(6));
        card.addView(cf);

        TextView pq = new TextView(this);
        pq.setText(porQue);
        pq.setTextColor(0xFF7A8798);
        pq.setTextSize(12);
        pq.setPadding(0, 0, 0, px(10));
        card.addView(pq);

        LinearLayout linha = new LinearLayout(this);
        linha.setOrientation(LinearLayout.HORIZONTAL);

        Button btn = new Button(this);
        btn.setText("Abrir");
        btn.setAllCaps(false);
        btn.setOnClickListener(abrir);
        LinearLayout.LayoutParams bl = new LinearLayout.LayoutParams(0,
                LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
        bl.setMargins(0, 0, px(8), 0);
        btn.setLayoutParams(bl);
        linha.addView(btn);

        if (ok) {
            Button feito = new Button(this);
            feito.setText("✔ Feito");
            feito.setAllCaps(false);
            feito.setEnabled(false);
            LinearLayout.LayoutParams fl = new LinearLayout.LayoutParams(0,
                    LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
            feito.setLayoutParams(fl);
            linha.addView(feito);
        } else {
            Button ja = new Button(this);
            ja.setText(extra);
            ja.setAllCaps(false);
            ja.setOnClickListener(extraAcao);
            LinearLayout.LayoutParams jl = new LinearLayout.LayoutParams(0,
                    LinearLayout.LayoutParams.WRAP_CONTENT, 1f);
            ja.setLayoutParams(jl);
            linha.addView(ja);
        }

        card.addView(linha);
        passos.addView(card);
    }
}
