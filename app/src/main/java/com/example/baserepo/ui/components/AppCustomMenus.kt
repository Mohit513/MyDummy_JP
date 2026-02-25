package com.example.baserepo.ui.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.baserepo.ui.theme.Geyser

@Composable
fun AppCustomMenus(
    items: List<String>,
    selectedItem: String,
    onItemSelected: (String) -> Unit,
    modifier: Modifier = Modifier
) {

    var expand by remember { mutableStateOf(false) }

    Box(modifier = modifier.padding(36.dp)) {

        Card(
            modifier = Modifier.padding(16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
            colors = CardDefaults.cardColors(Geyser)
        ) {

            Row(modifier = Modifier.wrapContentSize()) {

                Text(
                    text = selectedItem,
                    style = MaterialTheme.typography.bodySmall,
                    modifier = Modifier.padding(16.dp)
                )

                IconButton(
                    onClick = { expand = !expand }
                ) {
                    Icon(Icons.Default.MoreVert, contentDescription = null)
                }
            }

            DropdownMenu(
                expanded = expand,
                onDismissRequest = { expand = false }
            ) {

                items.forEach { item ->

                    DropdownMenuItem(
                        text = { Text(text = item) },
                        onClick = {
                            onItemSelected(item)
                            expand = false
                        }
                    )
                }
            }
        }
    }
}
