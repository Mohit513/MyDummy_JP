package com.example.baserepo.ui.components

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp

import androidx.core.net.toUri
import com.example.baserepo.R
import com.example.baserepo.ui.theme.CuriousBlue
import com.example.baserepo.ui.theme.HawkesBlue
import com.example.baserepo.ui.theme.TextStyles


@Composable
fun CommonNavigateButton( modifier: Modifier, latitude: String, longitude: String, locationName: String) {
    val context = LocalContext.current
    val uri = "geo:$latitude,$longitude?q=$latitude,$longitude($locationName)".toUri()
    val intent = Intent(Intent.ACTION_VIEW, uri).apply {
        setPackage("com.google.android.apps.maps")
    }
    Button(
        onClick = {
            if (latitude.isNotBlank() && latitude.isNotBlank()){
                try {
                    context.startActivity(intent)
                } catch (e: ActivityNotFoundException) {
                    val fallbackIntent = Intent(Intent.ACTION_VIEW, uri)
                    context.startActivity(fallbackIntent)
                }
            }else {
//                appState.showSnackBar("")
            }

        },
        shape = RoundedCornerShape(20.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = HawkesBlue,
            contentColor = CuriousBlue
        ),
        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 0.dp),
        modifier = modifier.height(30.dp)
    ) {
        Icon(
            painter = painterResource(id = R.drawable.ic_launcher_foreground),//todo changeit later
            contentDescription = null,
            tint = Color(0xFF1976D2),
            modifier = Modifier.size(14.dp)
        )
        Spacer(modifier = Modifier.width(6.dp))
        Text("Navigate", color = CuriousBlue, style = TextStyles.InterRegularXS)
    }
}