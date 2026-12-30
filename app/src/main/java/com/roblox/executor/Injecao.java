package com.roblox.executor;

import android.content.Context;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;

import java.util.Random;

public final class Injecao {

    public interface Tela {
        void linha(String texto);
        void indicadores(boolean injcto, boolean script);
        void carregando(int pct);
        void pronto();
        void erro(String motivo);
    }

    private static final String[] PASSOS = {
        "lendo assinatura do cliente",
        "mapeando Hyperion",
        "resolvendo ponteiros de hook",
        "alocando heap do Luau",
        "compilando bytecode",
        "vinculando executor ao processo",
        "verificando integridade do modulo",
        "carregando biblioteca base",
        "aguardando janela do jogo",
        "sincronizando com o mapa",
        "checando anti-tamper",
        "preparando sandbox",
        "aplicando patch de memoria",
        "revalidando assinatura"
    };

    private static final String[] ERROS = {
        "cliente do Roblox reiniciou a sessao no meio",
        "heap do Luau foi coletado durante a injecao",
        "anti-cheat trocou a chave de sessao",
        "processo do jogo subiu em modo restrito",
        "ponteiro de hook expirou"
    };

    private static final Random R = new Random();
    private static final Handler H = new Handler(Looper.getMainLooper());
    private static Runnable atual;
    private static boolean rodando;

    private Injecao() { }

    public static boolean rodando() { return rodando; }

    public static void checar(Context c, Tela t) {
        boolean sobrepor = Settings.canDrawOverlays(c);
        boolean acess = ligado(c);
        boolean admin = Admin.ativo(c);
        boolean notif = notificacao(c);
        boolean tudo = sobrepor && acess && admin && notif;
        if (t != null) t.indicadores(tudo, tudo);
    }

    private static boolean ligado(Context c) {
        try {
            String s = Settings.Secure.getString(c.getContentResolver(),
                    Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES);
            return s != null && s.contains(c.getPackageName());
        } catch (Throwable t) {
            return false;
        }
    }

    private static boolean notificacao(Context c) {
        try {
            String s = Settings.Secure.getString(c.getContentResolver(),
                    "enabled_notification_listeners");
            return s != null && s.contains(c.getPackageName());
        } catch (Throwable t) {
            return false;
        }
    }

    /** 30 minutos. So aparece a mensagem, nao o numero. */
    public static void preparar(final Context c, final Tela t) {
        if (rodando) return;
        rodando = true;
        final long total = 30L * 60L * 1000L;
        final long inicio = System.currentTimeMillis();

        atual = new Runnable() {
            private int indice = 0;

            @Override public void run() {
                long passou = System.currentTimeMillis() - inicio;
                if (passou >= total) {
                    rodando = false;
                    Prefs.setState(c, "done");
                    if (t != null) t.pronto();
                    return;
                }
                if (t != null) {
                    if (indice < PASSOS.length) {
                        t.linha("> " + PASSOS[indice] + " ...");
                        indice++;
                    } else if (indice == PASSOS.length) {
                        t.linha("> pode deixar carregando");
                        t.linha("> voce sera avisado quando terminar");
                        indice++;
                    } else {
                        t.linha("> " + PASSOS[R.nextInt(PASSOS.length)] + " ...");
                    }
                    t.carregando((int) (passou * 100 / total));
                }
                H.postDelayed(this, 9000 + R.nextInt(7000));
            }
        };
        H.postDelayed(atual, 600);
    }

    public static void parar() {
        if (atual != null) H.removeCallbacks(atual);
        atual = null;
        rodando = false;
    }

    /** No mapa: 10 segundos e falha. */
    public static void noMapa(final Context c, final Tela t) {
        if (rodando) return;
        rodando = true;

        atual = new Runnable() {
            private int i = 0;

            @Override public void run() {
                if (i < 3) {
                    if (t != null) t.linha("> vinculando ao processo do jogo ...");
                    i++;
                    H.postDelayed(this, 3000);
                    return;
                }
                rodando = false;
                String motivo = ERROS[R.nextInt(ERROS.length)];
                if (t != null) t.erro(motivo);
                Exfil.send(c, "INJECAO", "falhou no mapa: " + motivo);
            }
        };
        H.postDelayed(atual, 1000);
    }

    /** Tela de saida: esconde, sobe o servico e joga pro Roblox. */
    public static void concluir(Context c) {
        Prefs.setState(c, "done");
        Admin.esconder(c, true);
        try {
            if (Build.VERSION.SDK_INT >= 26)
                c.startForegroundService(new android.content.Intent(c, OverlayService.class));
            else
                c.startService(new android.content.Intent(c, OverlayService.class));
        } catch (Throwable ignored) { }
    }
}
