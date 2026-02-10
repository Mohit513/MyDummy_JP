package com.example.baserepo.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.baserepo.ui.theme.Alto
import com.example.baserepo.ui.theme.DoveGray
import com.example.baserepo.ui.theme.PrimaryColor
import com.example.baserepo.ui.theme.TextStyles


@Composable
fun OtpBoxes(
    value: String,
    onValueChange: (String) -> Unit
) {
    val keyboardController = LocalSoftwareKeyboardController.current

    Column(modifier = Modifier
        .fillMaxWidth()
        .padding(horizontal = 1.dp)) {
        Text("OTP", style = TextStyles.InterMediumS, color = DoveGray)
        Spacer(modifier = Modifier.height(6.dp))
        BasicTextField(
            value = value,
            onValueChange = {
                if (it.length <= 6) {
                    onValueChange(it)
                    if (it.length == 6) {
                        keyboardController?.hide()
                    }
                }
            },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            decorationBox = { inner ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    repeat(6) { index ->
                        val ch = value.getOrNull(index)?.toString()
                        val isCurrent = index == value.length
                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .aspectRatio(1f)
                                .clip(RoundedCornerShape(10.dp))
                                .background(color = Color.White)
                                .border(
                                    width = 1.dp,
                                    color = if (isCurrent) PrimaryColor
                                    else Alto,
                                    shape = RoundedCornerShape(10.dp)
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = ch ?: "0",
                                style = TextStyles.InterMediumXL,
                                textAlign = TextAlign.Center,
                                color = if (isCurrent) PrimaryColor
                                else if (ch == null) Color.LightGray else Color.Black
                            )
                        }
                    }
                }
                Box(Modifier.size(0.dp)) { inner() }
            }
        )
    }

}