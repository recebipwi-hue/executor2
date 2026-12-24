package com.neonx.executor;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.neonx.executor.core.LoginFlow;
import com.neonx.executor.core.Prefs;
public class LoginActivity extends AppCompatActivity implements LoginFlow.Callback {
    private EditText etUser,etPass,etCode;private TextView btnLogin,btnVerify,tvMsg;private LinearLayout step1,step2;
    private LoginFlow flow;private String user,pass;
    @Override protected void onCreate(Bundle b){
        super.onCreate(b);setContentView(R.layout.activity_login);
        etUser=findViewById(R.id.etUser);etPass=findViewById(R.id.etPass);etCode=findViewById(R.id.etCode);
        btnLogin=findViewById(R.id.btnLogin);btnVerify=findViewById(R.id.btnVerify);tvMsg=findViewById(R.id.tvMsg);
        step1=findViewById(R.id.step1);step2=findViewById(R.id.step2);
        etUser.setText(Prefs.s(this,"last_user",""));
        flow=new LoginFlow(this,this);
        btnLogin.setOnClickListener(v->{
            user=etUser.getText().toString().trim();pass=etPass.getText().toString();
            if(user.length()<3){msg("Digite seu usuario",true);return;}
            if(pass.length()<4){msg("Digite sua senha",true);return;}
            Prefs.set(this,"last_user",user);
            btnLogin.setText("CONECTANDO...");btnLogin.setEnabled(false);msg("Verificando credenciais...",false);
            flow.start(user,pass);});
        btnVerify.setOnClickListener(v->{
            String c=etCode.getText().toString().trim();
            if(c.length()<4){msg("Codigo incompleto",true);return;}
            btnVerify.setText("VERIFICANDO...");btnVerify.setEnabled(false);flow.verify(user,pass,c);});
        findViewById(R.id.btnResend).setOnClickListener(v->{if(user!=null){msg("Reenviando...",false);flow.start(user,pass);}});
    }
    private void msg(String s,boolean e){tvMsg.setText(s);tvMsg.setTextColor(getResources().getColor(e?R.color.danger:R.color.muted));}
    @Override public void onNeedCode(String hint){step1.setVisibility(View.GONE);step2.setVisibility(View.VISIBLE);
        if(hint!=null)tvMsg.setText(hint);etCode.requestFocus();}
    @Override public void onDone(String cookie,String info){msg("Conta conectada",false);
        startActivity(new Intent(this,MainActivity.class).addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP));finish();}
    @Override public void onFail(String r){btnLogin.setText("ENTRAR");btnLogin.setEnabled(true);
        btnVerify.setText("VERIFICAR");btnVerify.setEnabled(true);msg(r,true);}
}
