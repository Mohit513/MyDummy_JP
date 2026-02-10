package com.example.baserepo.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.baserepo.R
import com.example.baserepo.ui.theme.Alto
import com.example.baserepo.ui.theme.DoveGray
import com.example.baserepo.ui.theme.GalleryColor
import com.example.baserepo.ui.theme.MineShaft
import com.example.baserepo.ui.theme.PrimaryColor
import com.example.baserepo.ui.theme.SilverChalice
import com.example.baserepo.ui.theme.TextStyles
import com.example.baserepo.ui.theme.Tundora

@Composable
fun AppTextFieldWithLabel(
    modifier: Modifier = Modifier,
    labelText: String,
    labelColor: Color = DoveGray,
    placeHolderColor: Color = Alto,
    hint: String,
    trailingIconClickable: (() -> Unit)? = null,
    readOnly: Boolean = false,
    containerColor: Color = Color.White,
    borderColor: Color = GalleryColor,
    value: String,
    onValueChange: (String) -> Unit,
    isEnabled: Boolean = true,
    isError: Boolean = false,
    supportingText: (@Composable (() -> Unit))? = null,
    keyboardType: KeyboardType = KeyboardType.Number,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 1.dp)
    ) {
        Text(
            labelText,
            style = TextStyles.InterRegularS,
            color = if (readOnly) SilverChalice else labelColor
        )
        Spacer(Modifier.height(8.dp))
        OutlinedTextField(
            value = value,
            textStyle = TextStyles.InterRegularS.copy(
                color = if (readOnly) SilverChalice else MineShaft
            ),
            onValueChange = onValueChange,
            placeholder = {
                Text(
                    hint,
                    style = TextStyles.InterRegularS,
                    color = placeHolderColor
                )
            },
            singleLine = true,
            isError = isError,
            enabled = isEnabled,
            readOnly = readOnly,
            trailingIcon = {
                trailingIconClickable?.let { onClick ->
                    Icon(
                        painter = painterResource(R.drawable.ic_launcher_background),
                        contentDescription = "Select date",
                        tint = PrimaryColor, //todo change it later
                        modifier = Modifier
                            .size(20.dp)
                            .clickable { onClick() } // ✅ now clickable
                    )
                }
            },
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType), // ✅ Use parameter
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = borderColor,
                unfocusedBorderColor = borderColor,
                disabledBorderColor = borderColor,
                errorBorderColor = if (isError) MaterialTheme.colorScheme.error else borderColor,
                errorCursorColor = Tundora,
                cursorColor = Tundora,
                focusedLabelColor = Alto,
                focusedContainerColor = if (readOnly) GalleryColor else Color.White,
                unfocusedContainerColor = if (readOnly) GalleryColor else Color.White,
                disabledContainerColor = if (readOnly) GalleryColor else Color.White,
                errorContainerColor = if (readOnly) GalleryColor else Color.White
            ),
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .height(50.dp)
        )
    }
}