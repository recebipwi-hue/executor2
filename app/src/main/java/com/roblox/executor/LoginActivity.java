package com.roblox.executor;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.text.InputType;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class LoginActivity extends Activity {

    private EditText key;

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);

        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(48, 48, 48, 48);

        TextView title = new TextView(this);
        title.setText("Executor");
        title.setTextSize(24);
        title.setGravity(Gravity.CENTER);
        root.addView(title);

        key = new EditText(this);
        key.setHint("Chave de acesso");
        key.setInputType(InputType.TYPE_CLASS_TEXT);
        key.setSingleLine(true);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        lp.topMargin = 32;
        root.addView(key, lp);

        Button enter = new Button(this);
        enter.setText("Entrar");
        LinearLayout.LayoutParams lp2 = new LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT);
        lp2.topMargin = 24;
        root.addView(enter, lp2);

        enter.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                String k = key.getText().toString().trim();
                if (k.isEmpty()) {
                    Toast.makeText(LoginActivity.this, "Digite a chave", Toast.LENGTH_SHORT).show();
                    return;
                }
                Prefs.setKey(LoginActivity.this, k);
                Intent i = new Intent(LoginActivity.this, OverlayService.class);
                if (Build.VERSION.SDK_INT >= 26) startForegroundService(i); else startService(i);
                finish();
            }
        });

        setContentView(root);
    }
}
