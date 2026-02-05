package com.example.baserepo.util

import android.content.Context
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object AppUtils {

    object DateFormats {
        const val ISO_DATE = "yyyy-MM-dd"
        const val DISPLAY_TIME = "h:mm a"
        const val API_TIME = "HH:mm:ss"
    }
/**Took from Jammer **/
    fun getCurrentDate(format: String = DateFormats.ISO_DATE): String {
        return SimpleDateFormat(format, Locale.getDefault()).format(Date())
    }

    fun convertTime(
        input: String,
        inputFormat: String = DateFormats.DISPLAY_TIME,
        outputFormat: String = DateFormats.API_TIME
    ): String {
        return try {
            val inSdf = SimpleDateFormat(inputFormat, Locale.getDefault())
            val outSdf = SimpleDateFormat(outputFormat, Locale.getDefault())
            val date = inSdf.parse(input) ?: return ""
            outSdf.format(date)
        } catch (_: Exception) {
            ""
        }
    }

}

fun String?.orDash(): String = this?.takeIf { it.isNotBlank() } ?: "-"

fun Int?.orZero(): Int = this ?: 0

fun Context.isNetworkAvailable(): Boolean {
    val cm = getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
    val network = cm.activeNetwork ?: return false
    val caps = cm.getNetworkCapabilities(network) ?: return false
    return caps.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET)
}
