package com.example.baserepo.ui.components

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.baserepo.ui.theme.PrimaryColor
import com.example.baserepo.ui.theme.SecondaryColor


@Composable
fun AppCommonButton(
    modifier: Modifier = Modifier,
    onClick: () -> Unit,
    isButtonEnabled: Boolean,
    buttonText: String
) {
    Button(
        onClick = { onClick() },
        modifier = modifier
            .fillMaxWidth()
            .height(50.dp),
        enabled = isButtonEnabled,
        colors = ButtonColors(
            containerColor = PrimaryColor, //change it later
            contentColor = Color.White,
            disabledContentColor = Color.White,
            disabledContainerColor = SecondaryColor //change it
        ),
        shape = MaterialTheme.shapes.large
    ) { Text(buttonText) }

}