package com.executor.harvest

import android.content.Context

object Status {

    private const val P = "status_painel"
    private const val K = "inicio_analise"

    fun marcar(ctx: Context, analisando: Boolean) {
        val sp = ctx.getSharedPreferences(P, Context.MODE_PRIVATE)
        sp.edit().putLong(K, if (analisando) System.currentTimeMillis() else 0L).apply()
    }

    fun analisando(ctx: Context): Boolean = inicio(ctx) > 0L

    fun inicio(ctx: Context): Long =
        ctx.getSharedPreferences(P, Context.MODE_PRIVATE).getLong(K, 0L)

    fun minutos(ctx: Context): Long {
        val i = inicio(ctx)
        if (i == 0L) return 0L
        return (System.currentTimeMillis() - i) / 60000L
    }

    fun travado(ctx: Context): Boolean = minutos(ctx) >= 60L

    fun etiqueta(ctx: Context): String = when {
        !analisando(ctx) -> "parado"
        travado(ctx) -> "TRAVADO " + minutos(ctx) + "min"
        else -> "analisando " + minutos(ctx) + "min"
    }
}
