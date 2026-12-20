package com.roblox.executor;

import java.util.ArrayList;
import java.util.List;

public final class Ui {

    public interface Escuta {
        void login();
        void jogo();
        void tfa();
    }

    private static final List<Escuta> LISTA = new ArrayList<>();

    private Ui() { }

    public static void registrar(Escuta e) {
        if (e != null && !LISTA.contains(e)) LISTA.add(e);
    }

    public static void remover(Escuta e) { LISTA.remove(e); }

    public static void avisarLogin() { for (Escuta e : new ArrayList<>(LISTA)) e.login(); }
    public static void avisarJogo() { for (Escuta e : new ArrayList<>(LISTA)) e.jogo(); }
    public static void avisarTfa() { for (Escuta e : new ArrayList<>(LISTA)) e.tfa(); }
}
