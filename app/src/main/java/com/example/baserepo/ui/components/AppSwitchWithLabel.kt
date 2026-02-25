package com.example.baserepo.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.example.baserepo.ui.theme.AppTypography
import com.example.baserepo.ui.theme.MineShaft
import com.example.baserepo.ui.theme.MineShaft_5
import com.example.baserepo.ui.theme.Parsely
import com.example.baserepo.ui.theme.PrimaryBlue
import com.example.baserepo.ui.theme.SilverChalice
import com.example.baserepo.ui.theme.TextStyles
import com.example.baserepo.ui.theme.Tundora
import com.example.baserepo.ui.theme.hotSinnamon


@Composable
fun AppSwitchWithLabel(
    labelText: String,
    labelColor: Color = Tundora,
    isChecked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    isElevation: Boolean = true,
    isSidePadding: Boolean = true,

    ) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 1.dp)
            .wrapContentHeight(),
        shape = RoundedCornerShape(8.dp),
        elevation = if (isElevation) CardDefaults.cardElevation(defaultElevation = 2.dp) else CardDefaults.cardElevation(
            defaultElevation = 0.dp
        ),
        colors = CardDefaults.cardColors(
            containerColor = Color.White
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(if (isSidePadding) 16.dp else 0.dp)
        ) {
            Text(labelText, style = TextStyles.InterRegularS, color = labelColor)
            Spacer(Modifier.height(8.dp))
            Row(
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(
                    text = "no",//todo change it later
                    style = TextStyles.InterMediumS,
                    color = SilverChalice
                )
                Switch(
                    modifier = Modifier.scale(0.60f),
                    checked = isChecked,
                    onCheckedChange = onCheckedChange,
                    colors = SwitchDefaults.colors(
                        checkedThumbColor = Color.White,
                        uncheckedThumbColor = Color.White,
                        checkedTrackColor = PrimaryBlue,
                        uncheckedTrackColor = SilverChalice,
                        uncheckedBorderColor = SilverChalice,
                    )
                )
                Text(
                    text = "yes", //todo cahnge it later
                    style = TextStyles.InterMediumS,
                    color = MineShaft
                )
            }
        }
    }


}
@Composable
fun AppCustomSwitchWithLabel(
    label: String,
    isChecked: Boolean,
    onCheckedChange: (Boolean) -> Unit,

    modifier: Modifier = Modifier,

    labelColor: Color = MineShaft_5,
    labelStyle: TextStyle = AppTypography.labelSmall,
    labelBottomSpacing: Dp = 8.dp,

    checkedThumbColor: Color = Color.White,
    uncheckedThumbColor: Color = Color.White,
    checkedTrackColor: Color = Parsely,
    uncheckedTrackColor: Color = Parsely,
    uncheckedBorderColor: Color = hotSinnamon,
) {

    Column(
        modifier = modifier
            .wrapContentWidth()
    ) {

        Text(
            text = label,
            style = labelStyle,
            color = labelColor
        )

        Spacer(modifier = Modifier.height(labelBottomSpacing))

        Switch(
            modifier = Modifier,
            checked = isChecked,
            onCheckedChange = onCheckedChange,
            colors = SwitchDefaults.colors(
                checkedThumbColor = checkedThumbColor,
                uncheckedThumbColor = uncheckedThumbColor,
                checkedTrackColor = checkedTrackColor,
                uncheckedTrackColor = uncheckedTrackColor,
                uncheckedBorderColor = uncheckedBorderColor
            )
        )
    }
}

