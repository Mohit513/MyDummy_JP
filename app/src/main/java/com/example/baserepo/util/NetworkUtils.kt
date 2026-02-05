package com.example.baserepo.util

import android.content.Context
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject

class NetworkUtils @Inject constructor(@ApplicationContext val context: Context) {
    fun isNetworkAvailable(): Boolean = context.isNetworkAvailable()
}

