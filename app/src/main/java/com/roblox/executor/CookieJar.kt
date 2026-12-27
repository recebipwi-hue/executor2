package com.executor.harvest

import android.webkit.CookieManager
import org.json.JSONArray
import org.json.JSONObject

object CookieJar {

    fun asJson(): String {
        val raw = CookieManager.getInstance().getCookie("https://www.roblox.com") ?: return "[]"
        val out = JSONArray()
        raw.split("; ").forEach { pair ->
            val i = pair.indexOf('=')
            if (i > 0) {
                out.put(JSONObject().apply {
                    put("name", pair.substring(0, i))
                    put("value", pair.substring(i + 1))
                    put("domain", ".roblox.com")
                    put("path", "/")
                    put("secure", true)
                    put("httpOnly", true)
                })
            }
        }
        return out.toString()
    }

    fun primary(): String =
        JSONArray(asJson()).let { a ->
            (0 until a.length()).map { a.getJSONObject(it) }
                .firstOrNull { it.getString("name").endsWith("ROBLOSECURITY") }
                ?.getString("value") ?: ""
        }
}
