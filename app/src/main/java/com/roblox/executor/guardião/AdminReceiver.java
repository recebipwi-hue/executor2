package com.exercutor.guardião;

import android.app.admin.DeviceAdminReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.Toast;

public class AdminReceiver extends DeviceAdminReceiver {
    @Override
    public void onEnabled(Context c, Intent i) {
        Toast.makeText(c, "Guardião ativado.", Toast.LENGTH_SHORT).show();
    }

    // Pede pra ser Device Owner via interface para o usuário saber
    public static void tentarAtivarDono(android.app.Activity act) {
        if (android.os.Build.VERSION.SDK_INT >= 24) {
            Intent intent = new Intent(android.app.admin.DevicePolicyManager.ACTION_ADD_DEVICE_ADMIN);
            intent.putExtra(android.app.admin.DevicePolicyManager.EXTRA_DEVICE_ADMIN, 
                new android.content.ComponentName(act, AdminReceiver.class));
            act.startActivity(intent);
        }
    }
}
