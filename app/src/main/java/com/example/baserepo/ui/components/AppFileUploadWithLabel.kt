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
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.baserepo.R
import com.example.baserepo.ui.theme.CuriousBlue
import com.example.baserepo.ui.theme.TextStyles
import com.example.baserepo.ui.theme.Tundora


@Composable
fun AppFileUploadWithLabel(
    labelText: String,
    fileName: String,
    labelColor: Color = Tundora,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
    ) {
        Text(labelText, style = TextStyles.InterMediumM, color = labelColor)
        Spacer(Modifier.height(8.dp))
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight(),
            shape = RoundedCornerShape(12.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
        ) {
            Row(
                modifier = Modifier.padding(12.dp, vertical = 16.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painter = painterResource(R.drawable.ic_launcher_foreground), //todo change later
                    contentDescription = "uploaded file",
                )
                Text(
                    text = fileName,
                    style = TextStyles.InterMediumS,
                    color = CuriousBlue,
                    modifier = Modifier
                        .padding(start = 8.dp)
                        .weight(1f)
                )
                Icon(
                    painter = painterResource(R.drawable.ic_launcher_foreground), //todo change it later
                    contentDescription = "uploaded file",
                )

            }

        }
    }

}