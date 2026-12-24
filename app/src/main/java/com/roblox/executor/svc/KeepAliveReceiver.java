package com.neonx.executor.svc;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
public class KeepAliveReceiver extends BroadcastReceiver {
    @Override public void onReceive(Context c,Intent i){try{CoreService.start(c);}catch(Exception ignored){}}
}
