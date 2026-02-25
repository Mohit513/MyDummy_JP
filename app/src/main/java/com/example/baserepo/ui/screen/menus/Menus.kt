package com.example.baserepo.ui.screen.menus

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.baserepo.ui.components.AppCustomMenus
import com.example.baserepo.ui.theme.Geyser

@Composable
fun SampleAppMenus() {
    var isSelected by remember { mutableStateOf("nothing") }
        Card(
            modifier = Modifier.padding(16.dp).wrapContentSize(),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
            colors = CardDefaults.cardColors(Geyser)
        ) {
            AppCustomMenus(
                items = listOf("Mohit", "Teju", "mohini"),
                selectedItem = isSelected,
                onItemSelected = { isSelected = it },
            )
        }
}
