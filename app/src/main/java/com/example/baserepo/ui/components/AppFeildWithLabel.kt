package com.example.baserepo.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.baserepo.R
import com.example.baserepo.ui.components.ui_constant.AppShape
import com.example.baserepo.ui.components.ui_constant.Dimens
import com.example.baserepo.ui.components.ui_constant.TextSize
import com.example.baserepo.ui.theme.Alto
import com.example.baserepo.ui.theme.Boulder
import com.example.baserepo.ui.theme.DoveGray
import com.example.baserepo.ui.theme.DustyGray
import com.example.baserepo.ui.theme.GalleryColor
import com.example.baserepo.ui.theme.MineShaft
import com.example.baserepo.ui.theme.PrimaryBlue
import com.example.baserepo.ui.theme.SilverChalice
import com.example.baserepo.ui.theme.TextStyles
import com.example.baserepo.ui.theme.Tundora
import com.example.baserepo.ui.theme.persianRed

@Composable
fun AppTextFieldWithLabel(
    modifier: Modifier = Modifier,
    labelText: String,
    labelColor: Color = MaterialTheme.colorScheme.onSurfaceVariant,
    placeHolderColor: Color = Boulder,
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
    keyboardType: KeyboardType = KeyboardType.Text,
    singleLine: Boolean = true,
    minLines: Int = 1,
    maxLines: Int = Int.MAX_VALUE,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 1.dp)
    ) {
        Text(
            text = labelText,
            style = TextStyles.InterRegularS,
            color = if (readOnly) SilverChalice else labelColor
        )

        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            textStyle = TextStyles.InterRegularS.copy(
                color = if (readOnly) SilverChalice else MineShaft
            ),
            placeholder = {
                Text(
                    text = hint,
                    style = TextStyles.InterRegularS,
                    color = placeHolderColor
                )
            },
            singleLine = singleLine,
            minLines = minLines,
            maxLines = if (singleLine) 1 else maxLines,
            isError = isError,
            enabled = isEnabled,
            readOnly = readOnly,
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
            trailingIcon = trailingIconClickable?.let { onClick ->
                {
                    Icon(
                        painter = painterResource(R.drawable.ic_launcher_background),
                        contentDescription = "Select",
                        tint = PrimaryBlue,
                        modifier = Modifier
                            .size(20.dp)
                            .clickable { onClick() }
                    )
                }
            },
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = borderColor,
                unfocusedBorderColor = borderColor,
                disabledBorderColor = borderColor,
                errorBorderColor = if (isError) MaterialTheme.colorScheme.error else borderColor,
                errorCursorColor = Tundora,
                cursorColor = Tundora,
                focusedContainerColor = if (readOnly) GalleryColor else Color.White,
                unfocusedContainerColor = if (readOnly) GalleryColor else Color.White,
                disabledContainerColor = if (readOnly) GalleryColor else Color.White,
                errorContainerColor = if (readOnly) GalleryColor else Color.White
            ),
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 50.dp)
            // .height(50.dp)
        )

        supportingText?.invoke()
    }
}

//app

@Composable
fun FixedLabelField(
    label: String,
    value: String,
    onValueChange: (String) -> Unit,
    placeholder: String,
    errorMessage: String? = null,
    enabled: Boolean = true,
    keyboardType: KeyboardType = KeyboardType.Text,
    imeAction: ImeAction = ImeAction.Next,
    maxLength: Int = Int.MAX_VALUE,
    modifier: Modifier = Modifier,
) {
    val focusManager = LocalFocusManager.current

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(bottom = if (errorMessage != null) Dimens.paddingExtraSmall else 0.dp)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = if (enabled) MineShaft else DustyGray,
            modifier = Modifier.padding(
                start = Dimens.paddingExtraSmall,
                bottom = Dimens.paddingExtraSmall
            )
        )

        OutlinedTextField(
            value = value,
            onValueChange = { newValue ->
                if (newValue.length <= maxLength) onValueChange(newValue)
            },
            placeholder = {
                Text(
                    text = placeholder,
                    color = MineShaft
                )
            },
            isError = errorMessage != null,
            enabled = enabled,
            singleLine = true,
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType, imeAction = imeAction),
            keyboardActions = KeyboardActions(
                onNext = { focusManager.moveFocus(FocusDirection.Down) }
            ),
            textStyle = MaterialTheme.typography.bodySmall,
            modifier = Modifier
                .fillMaxWidth()
                .height(56.dp),
            shape = AppShape.medium,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Color(0xFFE67E22),
                unfocusedBorderColor = Color(0xFFDDDDDD),
                errorBorderColor = Color(0xFFD32F2F),
                cursorColor = Color(0xFFE67E22),
                disabledTextColor = Color.Black.copy(alpha = 0.7f),
                focusedLabelColor = Color(0xFFE67E22),
                unfocusedLabelColor = Color.Gray,
            )
        )

        if (errorMessage != null) {
            Text(
                text = errorMessage,
                color = persianRed,
                style = MaterialTheme.typography.bodySmall,
                fontSize = TextSize.caption,
                modifier = Modifier
                    .padding(start = Dimens.paddingSmallFit, top = Dimens.paddingExtraSmall)
                    .fillMaxWidth()
            )
        }
    }
}