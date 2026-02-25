package com.example.baserepo.ui.screen.techno_screen.viewmodel

import android.content.Context
import android.util.Patterns
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.baserepo.R
import com.example.baserepo.util.AppEntryState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.util.UUID
import javax.inject.Inject

class TechnoViewModel @Inject constructor() : ViewModel()
{

        private val _uiState = MutableStateFlow(GeneralFormState())
        val uiState: StateFlow<GeneralFormState> = _uiState.asStateFlow()

        init {
            loadColors()
        }

        private fun loadColors() {
            viewModelScope.launch {
                val dummyColorList = listOf(
                    PhoneColorOption(0, "Amber Gold", Color(0xFFFFD700), R.drawable.bg_single_phone),
                    PhoneColorOption(1, "Magic Blue", Color(0xFF40C4FF), R.drawable.bg_blue_phone),
                    PhoneColorOption(2, "Mystic Purple", Color(0xFFAB47BC), R.drawable.bg_purple_phone),
                    PhoneColorOption(3, "Sunset Orange", Color(0xFFFF9C78), R.drawable.bg_golden_phone),
                )
                _uiState.update {
                    it.copy(
                        availableColors = dummyColorList,
                        selectedColorIndex = 0,
                        isLoadingColors = false
                    )
                }
            }
        }

        fun selectColor(index: Int) {
            _uiState.update { it.copy(selectedColorIndex = index.coerceIn(0, it.availableColors.lastIndex)) }
        }

        // Field updates
        fun updateRetailerCode(value: String)    = updateField { it.copy(retailerCode = value.take(12)) }
        fun updateRetailerName(value: String)    = updateField { it.copy(retailerName = value.take(50)) }
        fun updateCustomerName(value: String)    = updateField { it.copy(customerName = value.take(60)) }
        fun updateCustomerNumber(value: String)  = updateField { it.copy(customerNumber = value.take(10)) }
        fun updateEmail(value: String)           = updateField { it.copy(email = value.take(100)) }
        fun updatePinCode(value: String)         = updateField { it.copy(pinCode = value.take(6)) }

        fun updatePreBookingCode(value: String)         = updateField { it.copy(preBookingCode = value.take(6)) }

        fun updateImei(value: String) = updateField {
            it.copy(imei = value.take(20))
        }

        fun updateProductCode(value: String) = updateField {
            it.copy(productCode = value.take(50))
        }

        private inline fun updateField(update: (GeneralFormState) -> GeneralFormState) {
            _uiState.update(update)
        }

        // ── Step 1: Pre-registration (first screen) ──────────────
        fun submitPreRegistration(context: Context) {
            val current = uiState.value
            val errors = validatePreRegistration(current)

            if (errors.isNotEmpty()) {
                val firstErrorKey = errors.keys.first()
                _uiState.update {
                    it.copy(
                        errors = mapOf(firstErrorKey to errors[firstErrorKey]!!),
                        firstErrorField = firstErrorKey,
                        isSubmitting = false
                    )
                }
                return
            }


            _uiState.update { it.copy(isSubmitting = true, errors = emptyMap()) }
            viewModelScope.launch {
                delay(1400) // fake delay – replace with real API call
                val generatedCode = generatePreBookingCode()

                val data = SubmittedFormData(
                    retailerCode   = current.retailerCode.trim(),
                    retailerName   = current.retailerName.trim(),
                    customerName   = current.customerName.trim(),
                    customerNumber = current.customerNumber.trim(),
                    email          = current.email.trim(),
                    pinCode        = current.pinCode.trim(),
                    selectedColor  = current.selectedColor?.name ?: "",
                    selectedColorId = current.selectedColor?.id,
                    timestamp      = System.currentTimeMillis(),
                    preBookingCode = generatedCode //generated code saves here
                )

                savePreRegistration(context, data)

                _uiState.update {
                    it.copy(
                        isSubmitting = false,
                        preRegistrationSuccess = true,
                        preBookingCode = generatedCode
                    )
                }
            }
            checkAppEntryState(context)
        }

        // ── Step 2: Final pre-booking (second screen) ────────────
        fun submitFinalPreBooking(context: Context) {
            val current = uiState.value
            val errors = validateFinalBooking(current)

            if (errors.isNotEmpty()) {
                val firstErrorKey = errors.keys.first()
                _uiState.update {
                    it.copy(
                        errors = mapOf(firstErrorKey to errors[firstErrorKey]!!),
                        firstErrorField = firstErrorKey,
                        isSubmitting = false
                    )
                }
                return
            }

            _uiState.update { it.copy(isSubmitting = true, errors = emptyMap()) }

            viewModelScope.launch {
                delay(1800)

                saveFinalBookingFlag(context)

                context.getSharedPreferences("pre_booking", Context.MODE_PRIVATE).edit()
                    .putBoolean("pre_booking_completed", true)
//                .putString("pre_booking_code", current.preBookingCode.trim())
                    .apply()

                _uiState.update {
                    it.copy(
                        isSubmitting = false,
                        isFullyCompleted = true,
//                    preBookingCode = current.preBookingCode.trim(),
                        preRegistrationSuccess = true
                    )
                }
            }
        }

        private fun validatePreRegistration(state: GeneralFormState): Map<String, String> {
            val errors = mutableMapOf<String, String>()

            if (state.retailerCode.trim().isEmpty()) errors["retailerCode"] = "Retailer code is required"
            if (state.customerName.trim().isEmpty()) errors["customerName"] = "Customer name is required"

            val phone = state.customerNumber.trim()
            if (phone.isEmpty()) {
                errors["customerNumber"] = "Mobile number is required"
            } else if (phone.length != 10 || !phone.all { it.isDigit() }) {
                errors["customerNumber"] = "Enter valid 10-digit mobile number"
            }

            val pin = state.pinCode.trim()
            if (pin.isEmpty()) {
                errors["pinCode"] = "PIN code is required"
            } else if (pin.length != 6 || !pin.all { it.isDigit() }) {
                errors["pinCode"] = "Enter valid 6-digit PIN code"
            }

            if (state.selectedColor == null) {
                errors["color"] = "Please select a color"
            }

            val email = state.email.trim()
            if (email.isNotEmpty() && !Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                errors["email"] = "Please enter a valid email"
            }
            if (email.isEmpty()){
                errors["email"] = "Please enter a valid email"
            }

            return errors

        }

        private fun validateFinalBooking(state: GeneralFormState): Map<String, String> {
            val errors = mutableMapOf<String, String>()

            val phone = state.customerNumber.trim()
            if (phone.isEmpty() || phone.length != 10 || !phone.all { it.isDigit() }) {
                errors["customerNumber"] = "Valid 10-digit mobile number required"
            }

//        val preBookingCode = state.preBookingCode.trim()
//        if (preBookingCode.isEmpty() ) {
//            errors["preBookingCode"] = "Pre booking code required"
//        }

            val imei = state.imei.trim()
            if (imei.isEmpty()) {
                errors["imei"] = "IMEI is required"
            } else if (imei.length != 15 || !imei.all { it.isDigit() }) {
                errors["imei"] = "IMEI must be exactly 15 digits"
            }

            val productCode = state.productCode.trim()
            if (productCode.isEmpty()) {
                errors["productCode"] = "Product code is required"
            } else if (productCode.length < 6) {
                errors["productCode"] = "Product code is too short"
            }

            return errors
        }

        private fun savePreRegistration(context: Context, data: SubmittedFormData) {
            val prefs = context.getSharedPreferences("pre_booking", Context.MODE_PRIVATE).edit()
            prefs.putBoolean("pre_registered", true)
            prefs.putString("retailer_code", data.retailerCode)
            prefs.putString("retailer_name", data.retailerName)
            prefs.putString("customer_name", data.customerName)
            prefs.putString("customer_number", data.customerNumber)
            prefs.putString("email", data.email)
            prefs.putString("pin_code", data.pinCode)
            prefs.putString("selected_color_name", data.selectedColor)
            prefs.putLong("pre_reg_time", data.timestamp)
            prefs.putString("pre_booking_code", data.preBookingCode)
            prefs.apply()
            checkAppEntryState(context)
        }

        private fun saveFinalBookingFlag(context: Context) {
            context.getSharedPreferences("pre_booking", Context.MODE_PRIVATE).edit()
                .putBoolean("pre_booking_completed", true)
                .apply()
        }

        fun generatePreBookingCode(): String {
            val uuid = UUID.randomUUID().toString().replace("-", "")
            return "PB-${uuid.take(3).uppercase()}-${uuid.takeLast(2).uppercase()}"
        }

        fun checkAppEntryState(context: Context) {
            val prefs = context.getSharedPreferences("pre_booking", Context.MODE_PRIVATE)

            val preRegistered = prefs.getBoolean("pre_registered", false)
            val fullyCompleted = prefs.getBoolean("pre_booking_completed", false)
            val bookingCode = prefs.getString("pre_booking_code", "") ?: ""


            val entry = when {
                fullyCompleted -> AppEntryState.COMPLETED
                preRegistered -> AppEntryState.COMPLETE_PRE_BOOKING
                else -> AppEntryState.PRE_LAUNCH
            }
            _uiState.update { current ->
                current.copy(
                    preRegistrationSuccess = preRegistered,
                    isFullyCompleted = fullyCompleted && bookingCode.isNotBlank(),
                    preBookingCode = bookingCode,
                    appEntryState = entry
                )
            }
        }

        fun loadSavedData(context: Context) {
            val prefs = context.getSharedPreferences("pre_booking", Context.MODE_PRIVATE)

            val preRegistered = prefs.getBoolean("pre_registered", false)
            val completed = prefs.getBoolean("pre_booking_completed", false)

            if (!preRegistered) return

            _uiState.update { current ->
                current.copy(
                    retailerCode = prefs.getString("retailer_code", "") ?: "",
                    retailerName = prefs.getString("retailer_name", "") ?: "",
                    customerName = prefs.getString("customer_name", "") ?: "",
                    customerNumber = prefs.getString("customer_number", "") ?: "",
                    email = prefs.getString("email", "") ?: "",
                    pinCode = prefs.getString("pin_code", "") ?: "",
                    preBookingCode = prefs.getString("pre_booking_code","")?: "",
                    selectedColorIndex = findColorIndex(prefs.getString("selected_color_name", "")),
                    preRegistrationSuccess = true,
                    errors = emptyMap()
                )
            }
        }

        private fun findColorIndex(colorName: String?): Int {
            if (colorName.isNullOrBlank()) return 0
            return uiState.value.availableColors
                .indexOfFirst { it.name.equals(colorName, ignoreCase = true) }
                .let { if (it >= 0) it else 0 }
        }

    }

    data class SubmittedFormData(
        val retailerCode: String,
        val retailerName: String,
        val customerName: String,
        val customerNumber: String,
        val email: String,
        val pinCode: String,
        val selectedColor: String,
        val selectedColorId: Int?,
        val timestamp: Long,
        val preBookingCode: String = "",
    )

    data class GeneralFormState(
        val retailerCode: String = "",
        val retailerName: String = "",
        val customerName: String = "",
        val customerNumber: String = "",
        val email: String = "",
        val pinCode: String = "",

        val imei: String = "",
        val productCode: String = "",
        val preBookingCode: String = "",

        val isFullyCompleted: Boolean = false,
        val appEntryState: AppEntryState = AppEntryState.LOADING,


        val availableColors: List<PhoneColorOption> = emptyList(),
        val selectedColorIndex: Int = -1,
        val isLoadingColors: Boolean = true,
        val firstErrorField: String? = null,


        val errors: Map<String, String> = emptyMap(),
        val isSubmitting: Boolean = false,

        var preRegistrationSuccess: Boolean = false,
    ) {
        val selectedColor: PhoneColorOption?
            get() = availableColors.getOrNull(selectedColorIndex)
    }

    data class PhoneColorOption(
        val id: Int,
        val name: String,
        val color: Color,
        val imageRes: Int,
    )
