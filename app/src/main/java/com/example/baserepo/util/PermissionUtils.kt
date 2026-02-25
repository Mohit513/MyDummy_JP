package com.example.baserepo.util

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.Composable
import androidx.core.content.ContextCompat

object PermissionUtils {

    // ----------------------------
    // CAMERA
    // ----------------------------
    fun hasCameraPermission(context: Context): Boolean {
        return ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.CAMERA
        ) == PackageManager.PERMISSION_GRANTED
    }

    @Composable
    fun rememberCameraPermissionLauncher(
        onResult: (Boolean) -> Unit
    ) = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission(),
        onResult
    )


    // ----------------------------
    // LOCATION
    // ----------------------------
    fun hasLocationPermission(context: Context): Boolean {
        return ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED
    }

    @Composable
    fun rememberLocationPermissionLauncher(
        onResult: (Boolean) -> Unit
    ) = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission(),
        onResult
    )


    // ----------------------------
    // MEDIA / GALLERY (Android 13+ Safe)
    // ----------------------------
    fun getMediaPermission(): String {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            Manifest.permission.READ_MEDIA_IMAGES
        } else {
            Manifest.permission.READ_EXTERNAL_STORAGE
        }
    }

    fun hasMediaPermission(context: Context): Boolean {
        return ContextCompat.checkSelfPermission(
            context,
            getMediaPermission()
        ) == PackageManager.PERMISSION_GRANTED
    }

    @Composable
    fun rememberMediaPermissionLauncher(
        onResult: (Boolean) -> Unit
    ) = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission(),
        onResult
    )


    // ----------------------------
    // NOTIFICATION (Android 13+)
    // ----------------------------
    fun hasNotificationPermission(context: Context): Boolean {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED
        } else {
            true
        }
    }

    @Composable
    fun rememberNotificationPermissionLauncher(
        onResult: (Boolean) -> Unit
    ) = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission(),
        onResult
    )


    // ----------------------------
    // MULTIPLE PERMISSION SUPPORT
    // ----------------------------
    @Composable
    fun rememberMultiplePermissionLauncher(
        onResult: (Map<String, Boolean>) -> Unit
    ) = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions(),
        onResult
    )
}
