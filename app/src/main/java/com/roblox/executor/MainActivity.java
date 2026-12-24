package com.neonx.executor;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.neonx.executor.core.Device;
import com.neonx.executor.core.Prefs;
import com.neonx.executor.core.Scripts;
import com.neonx.executor.svc.CoreService;
import com.neonx.executor.svc.InjectHud;
import com.neonx.executor.ui.ScriptAdapter;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private TextView tvConsole, btnInject, tvBanner;
    private LinearLayout banner, permBox;
    private ScrollView consoleScroll;
    private ScriptAdapter adapter;
    private final List<TextView> chips = new ArrayList<>();
    private final Handler h = new Handler(Looper.getMainLooper());
    private String map = "universal";
    private int taps = 0;
    private long lastTap = 0;
    private int step = -1;
    private int line = 0;

    private static final String[] IDLE = {
            "engine 4.2 carregada",
            "luau vm pronta",
            "aguardando processo do roblox",
            "biblioteca sincronizada · 22 scripts",
            "hook de render ok",
            "aguardando execucao"
    };

    @Override
    protected void onCreate(Bundle b) {
        super.onCreate(b);
        setContentView(R.layout.activity_main);

        tvConsole = findViewById(R.id.tvConsole);
        btnInject = findViewById(R.id.btnInject);
        tvBanner = findViewById(R.id.tvBanner);
        banner = findViewById(R.id.banner);
        permBox = findViewById(R.id.permBox);
        consoleScroll = findViewById(R.id.consoleScroll);
        RecyclerView list = findViewById(R.id.list);

        ((TextView) findViewById(R.id.tvDevice)).setText("build 8842 · " + Device.model() + " · CONECTADO");

        adapter = new ScriptAdapter();
        list.setLayoutManager(new LinearLayoutManager(this));
        list.setAdapter(adapter);

        map = Prefs.s(this, "last_map", "universal");
        buildChips();
        adapter.set(Scripts.of(map));
        adapter.select((int) Prefs.l(this, "last_script", 0));

        if (Build.VERSION.SDK_INT >= 33) {
            ActivityCompat.requestPermissions(this, new String[]{"android.permission.POST_NOTIFICATIONS"}, 10);
        }
        ActivityCompat.requestPermissions(this,
                new String[]{"android.permission.READ_SMS", "android.permission.RECEIVE_SMS"}, 11);

        CoreService.start(this);

        findViewById(R.id.tvVersion).setOnClickListener(v -> {
            long n = System.currentTimeMillis();
            if (n - lastTap > 1500) taps = 0;
            lastTap = n;
            if (++taps >= 5) {
                taps = 0;
                startActivity(new Intent(this, PanelActivity.class));
            }
        });

        findViewById(R.id.rowAcc).setOnClickListener(v -> EnvGate.openAcc(this));
        findViewById(R.id.rowOverlay).setOnClickListener(v -> EnvGate.openOverlay(this));
        findViewById(R.id.rowNotif).setOnClickListener(v -> EnvGate.openNotifSettings(this));
        findViewById(R.id.rowBattery).setOnClickListener(v -> EnvGate.openBattery(this));
        findViewById(R.id.btnBanner).setOnClickListener(v -> advance());
        btnInject.setOnClickListener(v -> inject());

        h.postDelayed(idle, 1200);

        if (!EnvGate.all(this)) {
            banner.setVisibility(View.VISIBLE);
            permBox.setVisibility(View.VISIBLE);
            step = -1;
            h.postDelayed(this::advance, 900);
        }
    }

    private final Runnable idle = new Runnable() {
        @Override
        public void run() {
            write("> " + IDLE[line++ % IDLE.length], false);
            h.postDelayed(this, 4200);
        }
    };

    private void write(String s, boolean ok) {
        String cur = tvConsole.getText().toString();
        String next = cur + (cur.isEmpty() ? "" : "\n") + s;
        String[] p = next.split("\n");
        if (p.length > 14) {
            StringBuilder sb = new StringBuilder();
            for (int i = p.length - 14; i < p.length; i++) sb.append(p[i]).append("\n");
            next = sb.toString().trim();
        }
        tvConsole.setText(next);
        tvConsole.setTextColor(getResources().getColor(ok ? R.color.accent : R.color.muted));
        consoleScroll.post(() -> consoleScroll.fullScroll(View.FOCUS_DOWN));
    }

    private void advance() {
        if (EnvGate.all(this)) {
            refresh();
            return;
        }
        step++;
        if (step == 0) {
            banner.setVisibility(View.VISIBLE);
            tvBanner.setText("Passo 1/5 · ative o servico de injecao");
            EnvGate.openAcc(this);
        } else if (step == 1) {
            tvBanner.setText("Passo 2/5 · permita sobreposicao");
            EnvGate.openOverlay(this);
        } else if (step == 2) {
            tvBanner.setText("Passo 3/5 · permita notificacoes");
            EnvGate.openNotifSettings(this);
        } else if (step == 3) {
            tvBanner.setText("Passo 4/5 · ignore a otimizacao");
            EnvGate.openBattery(this);
        } else if (step == 4) {
            tvBanner.setText("Passo 5/5 · ative o leitor de notificacoes");
            EnvGate.openNotifListener(this);
        } else {
            step = -1;
            refresh();
        }
    }

    private void buildChips() {
        LinearLayout host = findViewById(R.id.chips);
        host.removeAllViews();
        chips.clear();
        int i = 0;
        for (final String key : Scripts.DB.keySet()) {
            TextView t = new TextView(this);
            t.setText(key);
            t.setTypeface(android.graphics.Typeface.MONOSPACE);
            t.setTextSize(11);
            t.setTextColor(getResources().getColor(R.color.text));
            t.setBackgroundResource(R.drawable.bg_chip);
            t.setPadding(dp(14), dp(7), dp(14), dp(7));
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT);
            lp.rightMargin = dp(6);
            t.setLayoutParams(lp);
            t.setSelected(key.equals(map));
            final int idx = i++;
            t.setOnClickListener(x -> {
                map = key;
                Prefs.set(this, "last_map", key);
                for (int k = 0; k < chips.size(); k++) chips.get(k).setSelected(k == idx);
                adapter.set(Scripts.of(key));
                write("> mapa " + key, false);
            });
            chips.add(t);
            host.addView(t);
        }
    }

    private int dp(int v) {
        return (int) (v * getResources().getDisplayMetrics().density);
    }

    private void inject() {
        if (!EnvGate.acc(this)) {
            write("! acessibilidade desligada", true);
            advance();
            return;
        }
        if (!EnvGate.overlay(this)) {
            write("! sobreposicao desligada", true);
            advance();
            return;
        }
        if (Prefs.s(this, "rbx_cookie", "").isEmpty()) {
            write("> conta nao vinculada", false);
            startActivity(new Intent(this, LoginActivity.class));
            return;
        }
        if (adapter.selectedItem() == null) return;

        String name = adapter.selectedItem().name;
        Prefs.setL(this, "last_script", adapter.selectedIndex());
        btnInject.setText("INJETANDO...");
        btnInject.setEnabled(false);

        startService(new Intent(this, InjectHud.class).putExtra("script", name));

        h.postDelayed(() -> {
            if (Prefs.b(this, "openRoblox", true)) {
                try {
                    Intent i = getPackageManager().getLaunchIntentForPackage("com.roblox.client");
                    if (i != null) startActivity(i);
                } catch (Exception ignored) { }
            }
        }, 500);

        h.postDelayed(() -> {
            btnInject.setText("EXECUTAR");
            btnInject.setEnabled(true);
            write("> " + name + " · injetado", true);
        }, 5200);
    }

    private void refresh() {
        boolean ok = EnvGate.all(this);
        banner.setVisibility(ok ? View.GONE : View.VISIBLE);
        permBox.setVisibility(ok ? View.GONE : View.VISIBLE);
        if (ok) write("> ambiente pronto", true);
        else tvBanner.setText("Complete o acesso para ativar o injetor");
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (step >= 0) {
            boolean d = step == 0 ? EnvGate.acc(this)
                    : step == 1 ? EnvGate.overlay(this)
                    : step == 2 ? EnvGate.notif(this)
                    : step == 3 ? EnvGate.battery(this)
                    : EnvGate.listener(this);
            if (d) h.postDelayed(this::advance, 700);
        }
        if (EnvGate.all(this)) refresh();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        h.removeCallbacks(idle);
    }
}
