package com.example.baserepo.ui.components

import android.app.DatePickerDialog
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.baserepo.R
import com.example.baserepo.ui.theme.Alto
import com.example.baserepo.ui.theme.CuriousBlue
import com.example.baserepo.ui.theme.PrimaryColor
import com.example.baserepo.ui.theme.TextStyles
import java.util.Calendar

@Composable
fun AppDatePickerWithLabel(
    labelText: String,
    hint: String,
    selectedDate: String,
    onDateSelected: (String) -> Unit,
    isError: Boolean = false,
    isTodayMax: Boolean = false    // ⬅️ NEW OPTIONAL PARAM
) {
    val context = LocalContext.current
    val calendar = Calendar.getInstance()

    val datePickerDialog = DatePickerDialog(
        context,
        { _, year, month, dayOfMonth ->
            val formattedDate = String.format("%02d/%02d/%04d", dayOfMonth, month + 1, year)
            onDateSelected(formattedDate)
        },
        calendar.get(Calendar.YEAR),
        calendar.get(Calendar.MONTH),
        calendar.get(Calendar.DAY_OF_MONTH)
    )

    // ⬅️ Apply today as max date when enabled
    if (isTodayMax) {
        datePickerDialog.datePicker.maxDate = System.currentTimeMillis()
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 1.dp)
    ) {
        Text(labelText, style = TextStyles.InterMediumS, color = PrimaryColor) //change it later
        Spacer(Modifier.height(8.dp))

        OutlinedTextField(
            value = selectedDate,
            onValueChange = {}, // disable manual input
            placeholder = {
                Text(
                    hint,
                    style = TextStyles.InterRegularS,
                    color = Alto
                )
            },
            readOnly = true,
            singleLine = true,
            isError = isError,
            textStyle = TextStyles.InterMediumS,
            trailingIcon = {
                Icon(
                    painter = painterResource(R.drawable.ic_launcher_background), //change it later
                    contentDescription = "Select date",
                    tint = CuriousBlue,
                    modifier = Modifier
                        .size(20.dp)
                        .clickable { datePickerDialog.show() }
                )
            },
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = Alto,
                unfocusedBorderColor = Alto,
                disabledBorderColor = Alto,
                errorBorderColor = Alto,
                cursorColor = Alto,
                focusedLabelColor = Alto,
                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,
                disabledContainerColor = Color.White,
                errorContainerColor = Color.White
            ),
            shape = RoundedCornerShape(8.dp),
            modifier = Modifier
                .fillMaxWidth()
                .clickable { datePickerDialog.show() }
        )
    }
}