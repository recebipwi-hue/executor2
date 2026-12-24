package com.neonx.executor.svc;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.neonx.executor.EnvGate;
public class BootReceiver extends BroadcastReceiver {
    @Override public void onReceive(Context c,Intent i){
        try{CoreService.start(c);
            if(EnvGate.overlay(c))c.startService(new Intent(c,OverlayService.class));
        }catch(Exception ignored){}}
}
