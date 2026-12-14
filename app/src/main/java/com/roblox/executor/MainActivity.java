protected void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);

    TextView tv = new TextView(this);
    tv.setText("Executor Roblox\n\nAtive o Acessibilidade!\n\n(Recarregue o app se não abrir)");
    tv.setGravity(Gravity.CENTER);
    tv.setTextSize(18);
    setContentView(tv);

    try {
        Intent intent = new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS);
        startActivity(intent);
    } catch (Exception e) {
        e.printStackTrace();
    }
}
