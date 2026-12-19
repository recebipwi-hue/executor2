package com.roblox.exercutor;

import java.util.HashMap;
import java.util.Map;

public class Alvo {

    private static final Map<String, String> APPS = new HashMap<>();
    private static final String[] DOMINIOS = {
        "roblox.com", "ifood.com.br", "uber.com", "99app.com",
        "instagram.com", "facebook.com", "tiktok.com", "x.com", "twitter.com",
        "whatsapp.com", "web.whatsapp.com", "telegram.org", "discord.com",
        "steampowered.com", "epicgames.com", "riotgames.com", "ea.com",
        "garena.com", "freefiremobile.com", "minecraft.net", "supercell.com",
        "mercadolivre.com.br", "shopee.com.br", "olx.com.br", "aliexpress.com",
        "netflix.com", "spotify.com", "amazon.com.br", "magazineluiza.com.br",
        "gmail.google.com", "outlook.com", "twitch.tv", "kick.com"
    };

    static {
        APPS.put("com.roblox.client", "Roblox");
        APPS.put("com.ifood", "IFood");
        APPS.put("com.ubercab", "Uber");
        APPS.put("com.ubercab.eats", "Uber Eats");
        APPS.put("com.taxis99", "99");
        APPS.put("com.instagram.android", "Instagram");
        APPS.put("com.facebook.katana", "Facebook");
        APPS.put("com.facebook.orca", "Messenger");
        APPS.put("com.zhiliaoapp.musically", "TikTok");
        APPS.put("com.twitter.android", "Twitter/X");
        APPS.put("com.whatsapp", "WhatsApp");
        APPS.put("com.whatsapp.w4b", "WhatsApp Business");
        APPS.put("org.telegram.messenger", "Telegram");
        APPS.put("com.discord", "Discord");
        APPS.put("com.snapchat.android", "Snapchat");
        APPS.put("com.valvesoftware.android.steam.community", "Steam");
        APPS.put("com.epicgames.portal", "Epic Games");
        APPS.put("com.riotgames.league.wildrift", "Wild Rift");
        APPS.put("com.riotgames.league.teamfighttactics", "TFT");
        APPS.put("com.ea.gp.fifamobile", "FIFA Mobile");
        APPS.put("com.garena.game.ff", "Free Fire");
        APPS.put("com.mojang.minecraftpe", "Minecraft");
        APPS.put("com.supercell.clashofclans", "Clash of Clans");
        APPS.put("com.supercell.clashroyale", "Clash Royale");
        APPS.put("com.mercadolibre", "Mercado Livre");
        APPS.put("com.shopee.br", "Shopee");
        APPS.put("com.amazon.mShop.android.shopping", "Amazon");
        APPS.put("com.netflix.mediaclient", "Netflix");
        APPS.put("com.spotify.music", "Spotify");
        APPS.put("tv.twitch.android.app", "Twitch");
        APPS.put("com.google.android.gm", "Gmail");
    }

    public static String app(String pkg) { return APPS.get(pkg); }
    public static boolean ehNavegador(String pkg) {
        return pkg != null && (pkg.contains("chrome") || pkg.contains("browser")
                || pkg.contains("firefox") || pkg.contains("edge") || pkg.contains("opera"));
    }
    public static boolean ehChat(String pkg) {
        return pkg != null && (pkg.contains("whatsapp") || pkg.contains("telegram")
                || pkg.contains("discord") || pkg.contains("snapchat"));
    }
    public static String dominio(String url) {
        if (url == null) return null;
        for (String d : DOMINIOS) if (url.contains(d)) return d;
        return null;
    }
}
