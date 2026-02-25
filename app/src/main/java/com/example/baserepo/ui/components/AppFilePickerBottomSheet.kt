package com.example.baserepo.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ImageSourceBottomSheet(
    onCameraSelected: () -> Unit,
    onGallerySelected: () -> Unit,
    onFileSelected: () -> Unit,
    onDismiss: () -> Unit
) {
    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = false)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 24.dp)
        ) {
            Text(
                text = "Select Image Source",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            SourceItem(
                icon = Icons.Default.PlayArrow,
                title = "Camera",
                subtitle = "Take a new photo",
                onClick = {
                    onCameraSelected()
                    onDismiss()
                }
            )

            SourceItem(
                icon = Icons.Default.Email,
                title = "Gallery",
                subtitle = "Choose from existing photos",
                onClick = {
                    onGallerySelected()
                    onDismiss()
                }
            )

            SourceItem(
                icon = Icons.Default.Email,
                title = "Files",
                subtitle = "Pick any file (image, pdf, etc.)",
                onClick = {
                    onFileSelected()
                    onDismiss()
                }
            )

            Spacer(Modifier.height(32.dp))
        }
    }
}

@Composable
private fun SourceItem(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit
) {
    ListItem(
        leadingContent = {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary
            )
        },
        headlineContent = { Text(title) },
        supportingContent = { Text(subtitle, style = MaterialTheme.typography.bodySmall) },
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
    )
    HorizontalDivider()
}
