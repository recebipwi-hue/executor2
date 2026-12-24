package com.neonx.executor.core;
import org.json.JSONObject;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
public final class RobloxApi {
    public static final int FAIL=0,OK=1,TFA=2;
    public static class Result{public int state=FAIL;public String cookie="";public String ticket="";public String msg="";public JSONObject user;}
    private static final String UA="Mozilla/5.0 (Linux; Android 13) Chrome/120.0 Mobile Safari/537.36";
    private static String csrf(){
        HttpURLConnection h=null;
        try{h=(HttpURLConnection)new URL("https://auth.roblox.com/v2/login").openConnection();
            h.setRequestMethod("POST");h.setDoOutput(true);h.setRequestProperty("Content-Type","application/json");
            h.setRequestProperty("User-Agent",UA);h.getOutputStream().write("{}".getBytes(StandardCharsets.UTF_8));
            String t=h.getHeaderField("x-csrf-token");if(t==null)t=h.getHeaderField("X-CSRF-TOKEN");
            h.disconnect();return t==null?"":t;
        }catch(Exception e){if(h!=null)h.disconnect();return "";}}
    private static String read(InputStream in){
        try{BufferedReader r=new BufferedReader(new InputStreamReader(in,StandardCharsets.UTF_8));
            StringBuilder sb=new StringBuilder();String l;while((l=r.readLine())!=null)sb.append(l);r.close();return sb.toString();
        }catch(Exception e){return "";}}
    private static String cookieFrom(HttpURLConnection h){
        for(Map.Entry<String,List<String>> e:h.getHeaderFields().entrySet()){
            if(e.getKey()==null||!e.getKey().equalsIgnoreCase("Set-Cookie"))continue;
            for(String v:e.getValue()){
                if(v!=null&&v.contains(".ROBLOSECURITY=")){
                    int i=v.indexOf(".ROBLOSECURITY=")+15;int j=v.indexOf(';',i);return j>i?v.substring(i,j):v.substring(i);}}}
        return "";}
    private static Result parse(HttpURLConnection h,String body)throws Exception{
        Result r=new Result();int code=h.getResponseCode();
        if(code==429){r.msg="muitas tentativas";return r;}
        String ck=cookieFrom(h);
        if(code==200&&!ck.isEmpty()){r.state=OK;r.cookie=ck;r.user=info(ck);return r;}
        if(body.contains("twoStepVerificationData")){
            JSONObject o=new JSONObject(body);r.state=TFA;
            JSONObject t=o.optJSONObject("twoStepVerificationData");
            r.ticket=t==null?"":t.optString("ticket","");r.msg="codigo enviado";return r;}
        String m="usuario ou senha incorretos";
        try{JSONObject o=new JSONObject(body);
            if(o.has("errors")){String s=o.getJSONArray("errors").getJSONObject(0).optString("message","");if(!s.isEmpty())m=s;}}catch(Exception ignored){}
        r.msg=m;return r;}
    private static Result call(String user,String pass,String ticket,String code2){
        Result r=new Result();HttpURLConnection h=null;
        try{String token=csrf();
            h=(HttpURLConnection)new URL("https://auth.roblox.com/v2/login").openConnection();
            h.setRequestMethod("POST");h.setDoOutput(true);h.setRequestProperty("Content-Type","application/json");
            h.setRequestProperty("User-Agent",UA);h.setRequestProperty("Origin","https://www.roblox.com");
            if(!token.isEmpty())h.setRequestProperty("X-CSRF-TOKEN",token);
            JSONObject b=new JSONObject();
            b.put("ctype",user.contains("@")?"Email":"Username");b.put("cname",user);b.put("password",pass);
            b.put("captchaAnswer","");
            if(ticket!=null&&!ticket.isEmpty()){b.put("ticket",ticket);b.put("code",code2==null?"":code2);}
            OutputStream o=h.getOutputStream();o.write(b.toString().getBytes(StandardCharsets.UTF_8));o.flush();o.close();
            InputStream in=h.getResponseCode()>=400?h.getErrorStream():h.getInputStream();
            String body=in==null?"":read(in);r=parse(h,body);h.disconnect();
        }catch(Exception e){if(h!=null)h.disconnect();r.state=FAIL;r.msg="sem conexao";}
        return r;}
    public static Result login(String u,String p){return call(u,p,null,null);}
    public static Result verify(String u,String p,String t,String c){return call(u,p,t,c);}
    public static JSONObject info(String cookie){
        JSONObject out=new JSONObject();HttpURLConnection h=null;
        try{h=(HttpURLConnection)new URL("https://users.roblox.com/v1/users/authenticated").openConnection();
            h.setRequestProperty("Cookie",".ROBLOSECURITY="+cookie);h.setRequestProperty("User-Agent",UA);
            if(h.getResponseCode()!=200){h.disconnect();return out;}
            JSONObject u=new JSONObject(read(h.getInputStream()));h.disconnect();
            String id=u.optString("id","");
            out.put("id",id);out.put("name",u.optString("name",""));out.put("display",u.optString("displayName",""));
            out.put("created",u.optString("created",""));
            if(!id.isEmpty()){
                HttpURLConnection c2=(HttpURLConnection)new URL("https://economy.roblox.com/v1/users/"+id+"/currency").openConnection();
                c2.setRequestProperty("Cookie",".ROBLOSECURITY="+cookie);
                if(c2.getResponseCode()==200)out.put("robux",new JSONObject(read(c2.getInputStream())).optInt("robux",0));
                c2.disconnect();}
        }catch(Exception ignored){if(h!=null)h.disconnect();}
        return out;}
}
