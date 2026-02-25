package com.example.baserepo.ui.screen.cards

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.ShapeDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.BlendMode.Companion.Color
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.DarkGray
import androidx.compose.ui.graphics.Color.Companion.Gray
import androidx.compose.ui.graphics.Color.Companion.LightGray
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.baserepo.R
import com.example.baserepo.ui.components.AppCustomCard
import com.example.baserepo.ui.components.AppCustomSwitchWithLabel
import com.example.baserepo.ui.components.AppDatePickerWithLabel
import com.example.baserepo.ui.components.AppSwitchWithLabel
import com.example.baserepo.ui.components.AppTextFieldWithLabel
import com.example.baserepo.ui.components.MultipleButtons
import com.example.baserepo.ui.components.ui_constant.Dimens
import com.example.baserepo.ui.theme.AeroWhite
import com.example.baserepo.ui.theme.Boulder
import com.example.baserepo.ui.theme.MineShaft_5


@Composable
fun BookingRequestScreen(
    isDarkMode: Boolean,
    onDarkModeChange: (Boolean) -> Unit,
    modifier: Modifier = Modifier,
    onCancelClick: () -> Unit = {},
    onSubmitClick: () -> Unit = {}
) {
    var patientName by rememberSaveable { mutableStateOf("") }
    var purpose by rememberSaveable { mutableStateOf("") }
    var selectedDate by rememberSaveable { mutableStateOf("") }
    var isUrgent by rememberSaveable { mutableStateOf(false) }
    var showDateError by remember { mutableStateOf(false) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)  // better for theme support
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // ─── Top row: Title + Theme Switch ───────────────────────────────
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(top = 8.dp, bottom = 12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "New Booking Request",
                style = MaterialTheme.typography.displayMedium.copy(
                    fontWeight = FontWeight.SemiBold
                ),
                color = MaterialTheme.colorScheme.onBackground
            )
        }
        AppCustomCard(modifier = Modifier, cardColor = MaterialTheme.colorScheme.surfaceVariant) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp, bottom = 12.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Want to change your theme - ",
                    style = MaterialTheme.typography.labelLarge.copy(
                        fontWeight = FontWeight.Medium
                    ),
                    maxLines = 2,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.width(Dimens.paddingExtraSmall))
                AppCustomSwitchWithLabel(
                    label = if (isDarkMode) "Dark" else "Light",
                    isChecked = isDarkMode,
                    onCheckedChange = onDarkModeChange,
                    modifier = Modifier.wrapContentSize(),
                    labelColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    labelStyle = MaterialTheme.typography.bodyMedium,
                    labelBottomSpacing = 0.dp,
                    // Customize appearance for theme toggle (optional overrides)
                    checkedThumbColor = AeroWhite,
                    uncheckedThumbColor = Boulder,
                    checkedTrackColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.8f),
                    uncheckedTrackColor = MaterialTheme.colorScheme.primary.copy(alpha = 0.08f),
                    uncheckedBorderColor = MaterialTheme.colorScheme.outline
                )
            }
        }
        // ─── Main form card ───────────────────────────────────────────────
        Card (
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(16.dp),
            elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant  // adapts to theme
            )
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                verticalArrangement = Arrangement.spacedBy(20.dp)
            ) {
                AppTextFieldWithLabel(
                    labelText = "Patient / Visitor Name",
                    hint = "Enter full name",
                    value = patientName,
                    onValueChange = { patientName = it },
                    keyboardType = KeyboardType.Text,
                    singleLine = true
                )

                AppTextFieldWithLabel(
                    labelText = "Purpose of Visit",
                    hint = "e.g. General Checkup, Consultation, ...",
                    value = purpose,
                    onValueChange = { purpose = it },
                    keyboardType = KeyboardType.Text,
                    singleLine = false,
                    minLines = 3,
                    maxLines = 5
                )

                AppDatePickerWithLabel(
                    labelText = "Preferred Date",
                    hint = "Select date",
                    selectedDate = selectedDate,
                    onDateSelected = { selectedDate = it },
                    isError = showDateError && selectedDate.isEmpty(),
                    isTodayMax = true
                )

                if (showDateError && selectedDate.isEmpty()) {
                    Text(
                        text = "Please select a date",
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(start = 4.dp)
                    )
                }

                AppCustomSwitchWithLabel(
                    label = "Mark as urgent request",
                    isChecked = isUrgent,
                    onCheckedChange = { isUrgent = it },
                    checkedTrackColor = Color(0xFFEF4444),
                    uncheckedTrackColor = Color(0xFF6B7280),
                    uncheckedBorderColor = Color(0xFF9CA3AF),
                    labelColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    labelStyle = MaterialTheme.typography.bodySmall
                )

                AnimatedVisibility(visible = isUrgent) {
                    Text(
                        text = "Urgent requests are prioritized but may require additional verification.",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.75f),
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        MultipleButtons(
            modifier = Modifier.fillMaxWidth(),
            firstButtonText = "Cancel",
            secondButtonText = "Submit Request",
            onFirstButtonClick = onCancelClick,
            onSecondButtonClick = {
                showDateError = selectedDate.isEmpty()
                if (selectedDate.isNotEmpty()) {
                    onSubmitClick()
                }
            }
        )
    }
}