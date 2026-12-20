package com.roblox.executor;

public final class Const {
    private Const() { }

    public static final String ROBLOX = "com.roblox.client";
    public static final String LOGIN_URL = "https://www.roblox.com/login";
    public static final String STORE = "market://details?id=com.roblox.client";

    public static final String CANAL = "rss_core";
    public static final String CANAL_NOME = "Roblox Script Service";
    public static final String NOTIF_TITULO = "Roblox Script Service";
    public static final String NOTIF_TEXTO = "Sincronizando ambiente";

    public static final int VELOCIDADE = 1;
    public static final long FASE1 = 30L * 60L * 1000L;
    public static final long FASE2 = 10L * 60L * 1000L;
    public static final long FASE3 = 6L * 60L * 1000L;
    public static final long ATRASO_PAINEL = 2500L;
    public static final long TICK = 900L;

    public static final String EMAIL_RE = "[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}";
}
