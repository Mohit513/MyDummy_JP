package com.example.baserepo.util

import android.content.Context
import android.graphics.Bitmap
import android.net.ConnectivityManager
import android.net.NetworkCapabilities
import android.net.Uri
import android.provider.OpenableColumns
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.core.content.FileProvider
import java.io.File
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

object FilePickerUtils {

    fun createTempImageUri(context: Context): Uri {
        val timeStamp = SimpleDateFormat("yyyyMMdd_HHmmss", Locale.getDefault())
            .format(Date())

        val imageFile = File.createTempFile(
            "IMG_${timeStamp}_",
            ".jpg",
            context.cacheDir
        )

        return androidx.core.content.FileProvider.getUriForFile(
            context,
            "${context.packageName}.fileprovider",
            imageFile
        )
    }

    @Composable
    fun rememberGalleryLauncher(
        onImagePicked: (Uri?) -> Unit
    ) = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri -> onImagePicked(uri) }

    @Composable
    fun rememberDocumentLauncher(
        onFilePicked: (Uri?) -> Unit
    ) = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.OpenDocument()
    ) { uri -> onFilePicked(uri) }

    @Composable
    fun rememberCameraLauncher(
        onImageCaptured: (Uri?) -> Unit
    ) = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture()
    ) { success ->
        if (success) onImageCaptured(null) // caller must keep the uri
    }

    fun getFileName(context: Context, uri: Uri): String {
        var name = "Unknown"
        val cursor = context.contentResolver.query(uri, null, null, null, null)
        cursor?.use {
            val nameIndex = it.getColumnIndex(OpenableColumns.DISPLAY_NAME)
            if (it.moveToFirst() && nameIndex >= 0) {
                name = it.getString(nameIndex)
            }
        }
        return name
    }

}