package com.teest.ambilight

import android.content.Context
import androidx.preference.PreferenceManager
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/** Tiny log of the last events (app opened, Ambilight started or ended, system start) to find out why something happens. */
object AppLog {
    private const val KEY = "app_log"
    private const val MAX = 14

    @Synchronized
    fun add(context: Context, text: String) {
        val p = PreferenceManager.getDefaultSharedPreferences(context)
        val time = SimpleDateFormat("dd.MM. HH:mm:ss", Locale.GERMANY).format(Date())
        val lines = (p.getString(KEY, "") ?: "").split("\n").filter { it.isNotBlank() }
        val out = (lines + "$time  $text").takeLast(MAX)
        p.edit().putString(KEY, out.joinToString("\n")).apply()
    }

    @Synchronized
    fun get(context: Context): String =
        (PreferenceManager.getDefaultSharedPreferences(context).getString(KEY, "") ?: "").ifBlank { "Noch nichts aufgezeichnet" }
}
