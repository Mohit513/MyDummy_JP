package com.example.baserepo.ui.screen.cards

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.ShapeDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.BlendMode.Companion.Color
import androidx.compose.ui.graphics.Color.Companion.DarkGray
import androidx.compose.ui.graphics.Color.Companion.Gray
import androidx.compose.ui.graphics.Color.Companion.LightGray
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.baserepo.R
import com.example.baserepo.ui.components.AppCustomCard
import com.example.baserepo.ui.components.ui_constant.Dimens
import com.example.baserepo.ui.components.ui_constant.Elevation
import com.example.baserepo.ui.components.ui_constant.Spacing
import com.example.baserepo.ui.theme.AppTypography
import com.example.baserepo.ui.theme.HawkesBlue
import com.example.baserepo.ui.theme.Tundora

@Composable
fun MyCommonCard(
    userName: String = "Mohit Athnere",
    email: String = "mohit@gmail.com",
    mobile: String = "+91 9876543210",
) {
    AppCustomCard(
        modifier = Modifier
            .height(200.dp)
            .fillMaxWidth()
            .background(color = HawkesBlue)
            .padding(Dimens.paddingMedium)
,        cornerRadius = Dimens.cardCornerRadius,
        elevation = Elevation.small
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(Dimens.paddingMedium),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Image(
                painter = painterResource(id = R.drawable.ic_profile),
                contentDescription = "Profile Image",
                modifier = Modifier
                    .size(64.dp)
                    .clip(CircleShape)
                    .background(LightGray)
            )

            Spacer(modifier = Modifier.width(Dimens.paddingMedium))
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.Center
            ) {

                Text(
                    text = userName,
                    style = AppTypography.bodyMedium,
                    color = DarkGray
                )
                Spacer(modifier = Modifier.height(Spacing.xs))

                Text(
                    text = email,
                    style = AppTypography.bodySmall,
                    color = Tundora
                )

                Spacer(modifier = Modifier.height(Spacing.xs))

                Text(
                    text = mobile,
                    style = AppTypography.bodySmall,
                    color = Tundora
                )

            }
        }

    }
}