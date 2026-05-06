package com.example.quicksettings

import android.content.Context
import android.content.SharedPreferences
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.concurrent.ConcurrentLinkedQueue

object DebugLog {
    private const val PREFS_NAME = "debug_log_prefs"
    private const val KEY_LOG_ENABLED = "log_enabled"
    private const val KEY_SAVED_LOG = "saved_log"
    private const val MAX_LOG_LINES = 500

    private val logQueue = ConcurrentLinkedQueue<LogEntry>()
    private val dateFormat = SimpleDateFormat("HH:mm:ss.SSS", Locale.getDefault())
    private var prefs: SharedPreferences? = null

    data class LogEntry(val timestamp: Long, val tag: String, val message: String, val level: String) {
        fun toStringFormatted(): String {
            return "${dateFormat.format(Date(timestamp))} [$level] $tag: $message"
        }
    }

    fun init(context: Context) {
        if (prefs == null) {
            prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)
            // 載入之前保存的日誌
            val savedLog = prefs?.getString(KEY_SAVED_LOG, "") ?: ""
            if (savedLog.isNotEmpty()) {
                savedLog.split("\n").forEach { line ->
                    if (line.isNotEmpty()) {
                        // 嘗試解析舊格式
                        val parts = line.split(" [", "] ")
                        if (parts.size >= 2) {
                            try {
                                val time = SimpleDateFormat("HH:mm:ss.SSS", Locale.getDefault()).parse(parts[0])?.time ?: System.currentTimeMillis()
                                val level = parts[1].take(1)
                                val rest = parts.drop(2).joinToString(" [")
                                val colonIndex = rest.indexOf("] ")
                                if (colonIndex > 0) {
                                    val tag = rest.substring(0, colonIndex)
                                    val msg = rest.substring(colonIndex + 2)
                                    logQueue.add(LogEntry(time, tag, msg, level))
                                }
                            } catch (e: Exception) {
                                // 忽略解析錯誤
                            }
                        }
                    }
                }
                // 限制行數
                while (logQueue.size > MAX_LOG_LINES) {
                    logQueue.poll()
                }
            }
        }
    }

    fun isEnabled(): Boolean {
        return prefs?.getBoolean(KEY_LOG_ENABLED, false) ?: false
    }

    fun setEnabled(context: Context, enabled: Boolean) {
        init(context)
        prefs?.edit()?.putBoolean(KEY_LOG_ENABLED, enabled)?.apply()
    }

    fun d(tag: String, message: String) {
        addLog("D", tag, message)
    }

    fun i(tag: String, message: String) {
        addLog("I", tag, message)
    }

    fun w(tag: String, message: String) {
        addLog("W", tag, message)
    }

    fun e(tag: String, message: String) {
        addLog("E", tag, message)
    }

    fun e(tag: String, message: String, throwable: Throwable?) {
        val fullMessage = if (throwable != null) "$message\n${throwable.stackTraceToString()}" else message
        addLog("E", tag, fullMessage)
    }

    private fun addLog(level: String, tag: String, message: String) {
        val entry = LogEntry(System.currentTimeMillis(), tag, message, level)
        logQueue.add(entry)
        while (logQueue.size > MAX_LOG_LINES) {
            logQueue.poll()
        }
    }

    fun getLogText(): String {
        return logQueue.joinToString("\n") { it.toStringFormatted() }
    }

    fun clear() {
        logQueue.clear()
    }

    fun saveLog(context: Context) {
        init(context)
        prefs?.edit()?.putString(KEY_SAVED_LOG, getLogText())?.apply()
    }
}
