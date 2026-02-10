package com.example.baserepo.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ElevatedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.baserepo.ui.theme.PrimaryColor
import com.example.baserepo.ui.theme.SilverChalice
import com.example.baserepo.ui.theme.TextStyles.InterMediumS


@Composable
fun MultipleButtons(
    modifier: Modifier,
    firstButtonText: String = "cancel",
    secondButtonText: String = "Done",
    onFirstButtonClick: () -> Unit,
    onSecondButtonClick: () -> Unit
) {
    Row(
        modifier = modifier
            .fillMaxWidth(),

        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Retake Button (Outlined style)
        ElevatedButton(
            onClick = onFirstButtonClick,
            modifier = Modifier
                .weight(1f)
                .height(50.dp),
            shape = RoundedCornerShape(12.dp),
            border = BorderStroke(1.dp, SilverChalice)
        ) {
            Text(
                text = firstButtonText,
                style = InterMediumS,
                color = SilverChalice,
                textAlign = TextAlign.Center

            )
        }

        // Send For Approval Button (Filled style)
        ElevatedButton(
            onClick = onSecondButtonClick,
            modifier = Modifier
                .weight(1f)
                .height(50.dp),
            shape = RoundedCornerShape(12.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = PrimaryColor,
                contentColor = Color.White
            )
        ) {
            Text(
                text = secondButtonText,
                style = InterMediumS,
                textAlign = TextAlign.Center
            )
        }
    }
}