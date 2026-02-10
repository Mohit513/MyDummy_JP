package com.example.baserepo.ui.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.example.baserepo.ui.theme.MineShaft
import com.example.baserepo.ui.theme.PrimaryColor
import com.example.baserepo.ui.theme.SilverChalice
import com.example.baserepo.ui.theme.TextStyles
import com.example.baserepo.ui.theme.Tundora


@Composable
fun SwitchWithLabel(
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
                    text = stringResource("no".toInt()),//todo change it later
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
                        checkedTrackColor = PrimaryColor,
                        uncheckedTrackColor = SilverChalice,
                        uncheckedBorderColor = SilverChalice,
                    )
                )
                Text(
                    text = stringResource("yes".toInt()), //todo cahnge it later
                    style = TextStyles.InterMediumS,
                    color = MineShaft
                )
            }
        }
    }


}