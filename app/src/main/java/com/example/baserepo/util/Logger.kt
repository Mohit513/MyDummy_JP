package com.example.baserepo.util

import android.util.Log
import com.example.baserepo.BuildConfig

object Logger {

    object Tags {
        const val NETWORK = "NETWORK"
        const val DB = "DB"
        const val UI = "UI"
        const val GENERAL = "APP"
    }

    fun d(tag: String = Tags.GENERAL, message: String) {
        if (!BuildConfig.DEBUG) return
        Log.d(tag, message)
    }

    fun e(tag: String = Tags.GENERAL, message: String, tr: Throwable? = null) {
        if (!BuildConfig.DEBUG) return
        if (tr != null) Log.e(tag, message, tr) else Log.e(tag, message)
    }

    fun w(tag: String = Tags.GENERAL, message: String) {
        if (!BuildConfig.DEBUG) return
        Log.w(tag, message)
    }
}
