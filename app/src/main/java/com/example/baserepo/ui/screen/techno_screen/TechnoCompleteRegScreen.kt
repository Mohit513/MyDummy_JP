package com.example.baserepo.ui.screen.techno_screen

import android.content.Context
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.pullrefresh.PullRefreshIndicator
import androidx.compose.material.pullrefresh.pullRefresh
import androidx.compose.material.pullrefresh.rememberPullRefreshState
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.example.baserepo.R
import com.example.baserepo.ui.components.FixedLabelField
import com.example.baserepo.ui.components.ScratchCardUI
import com.example.baserepo.ui.screen.techno_screen.viewmodel.TechnoViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun TechnoCompleteRegScreen(
    viewModel: TechnoViewModel = viewModel(),
    navController: NavHostController? = null,
) {
    val context = LocalContext.current
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    context.getSharedPreferences("pre_booking", Context.MODE_PRIVATE)
    val imeiFocus = remember { FocusRequester() }
    val productCodeFocus = remember { FocusRequester() }

    var showFullForm by remember { mutableStateOf(false) }

    // Local refreshing state for manual control (we'll manage it ourselves)
    var isPullRefreshing by remember { mutableStateOf(false) }
    LaunchedEffect(Unit) {
        viewModel.checkAppEntryState(context)
        viewModel.loadSavedData(context)

    }

    LaunchedEffect(state.firstErrorField) {
        when (state.firstErrorField) {
            "imei" -> imeiFocus.requestFocus()
            "productCode" -> productCodeFocus.requestFocus()
        }
    }

    val pullRefreshState = rememberPullRefreshState(
        refreshing = isPullRefreshing,
        onRefresh = {
            isPullRefreshing = true
            showFullForm = true

            viewModel.viewModelScope.launch {
                delay(1800)

                viewModel.checkAppEntryState(context)
                viewModel.loadSavedData(context)
                val codeLoaded = state.preBookingCode.isNotBlank()
                showFullForm = state.preBookingCode.isNotBlank()

                if (codeLoaded) {
                    showFullForm = true
                }

                isPullRefreshing = false
            }
        }
    )


    Scaffold(
        containerColor = Color.Transparent,
        contentColor = MaterialTheme.colorScheme.onBackground
    ) { innerPadding ->
        Box(modifier = Modifier.fillMaxSize()) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .pullRefresh(pullRefreshState)
                    .verticalScroll(rememberScrollState())
                    .padding(innerPadding),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(280.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.bg_phone_ui),
                        contentDescription = "Tecno background",
                        modifier = Modifier.fillMaxSize(),
                        contentScale = ContentScale.Crop
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                Text(
                    text = "Be The First To Experience\nWhat's Coming",
                    color = Color(0xFF242424),
                    fontSize = 26.sp,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    lineHeight = 34.sp
                )

                Spacer(modifier = Modifier.height(12.dp))

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(30.dp)
                        .padding(horizontal = 44.dp)
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.bg_curve_line),
                        contentDescription = "curve layer",
                        modifier = Modifier.fillMaxSize(),
                    )
                }

                Spacer(modifier = Modifier.height(32.dp))

                if (showFullForm) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 20.dp)
                            .padding(horizontal = 12.dp)
                    ) {
                        Card(
                            modifier = Modifier.fillMaxWidth(),
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(containerColor = Color(0xFFE67E22)),
                            elevation = CardDefaults.cardElevation(4.dp)
                        ) {
                            Spacer(modifier = Modifier.height(70.dp))
                        }

                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 4.dp),
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = Color.White),
                            elevation = CardDefaults.cardElevation(1.dp)
                        ) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                FixedLabelField(
                                    label = "Pre Booking Code",
                                    value = state.preBookingCode,
                                    onValueChange = { },
                                    placeholder = "Enter Pre Booking code",
                                    errorMessage = state.errors["preBookingCode"],
                                    maxLength = 12,
                                    keyboardType = KeyboardType.Number
                                )
                                Spacer(modifier = Modifier.height(16.dp))
                                FixedLabelField(
                                    label = "Retailer Name",
                                    value = state.retailerName,
                                    onValueChange = viewModel::updateRetailerName,
                                    placeholder = "Retailer name",
                                    errorMessage = state.errors["retailerName"],
                                    maxLength = 50
                                )
                                Spacer(modifier = Modifier.height(16.dp))
                                FixedLabelField(
                                    label = "Retailer Code",
                                    value = state.retailerCode,
                                    onValueChange = viewModel::updateRetailerCode,
                                    placeholder = "Retailer code",
                                    errorMessage = state.errors["retailerCode"],
                                    maxLength = 12,
                                    keyboardType = KeyboardType.Number
                                )
                                Spacer(modifier = Modifier.height(16.dp))

                                FixedLabelField(
                                    label = "Customer Name",
                                    value = state.customerName,
                                    onValueChange = viewModel::updateCustomerName,
                                    placeholder = "Customer name",
                                    errorMessage = state.errors["customerName"],
                                    maxLength = 60
                                )
                                Spacer(modifier = Modifier.height(16.dp))

                                FixedLabelField(
                                    label = "Customer Number",
                                    value = state.customerNumber,
                                    onValueChange = viewModel::updateCustomerNumber,
                                    placeholder = "Customer number",
                                    errorMessage = state.errors["customerNumber"],
                                    maxLength = 10,
                                    keyboardType = KeyboardType.Phone
                                )
                                Spacer(modifier = Modifier.height(16.dp))

                                FixedLabelField(
                                    label = "Email Address",
                                    value = state.email,
                                    onValueChange = viewModel::updateEmail,
                                    placeholder = "Email address",
                                    errorMessage = state.errors["email"],
                                    maxLength = 100,
                                    keyboardType = KeyboardType.Email
                                )
                                Spacer(modifier = Modifier.height(16.dp))

                                FixedLabelField(
                                    label = "Pin Code",
                                    value = state.pinCode,
                                    onValueChange = viewModel::updatePinCode,
                                    placeholder = "Pin code",
                                    errorMessage = state.errors["pinCode"],
                                    maxLength = 6,
                                    keyboardType = KeyboardType.Number,
                                    imeAction = ImeAction.Done
                                )
                                Spacer(modifier = Modifier.height(16.dp))

                                FixedLabelField(
                                    label = "IMEI",
                                    value = state.imei,
                                    onValueChange = viewModel::updateImei,
                                    placeholder = "Enter IMEI",
                                    errorMessage = state.errors["imei"],
                                    maxLength = 15,
                                    keyboardType = KeyboardType.Number,
                                    modifier = Modifier.focusRequester(imeiFocus)
                                )
                                Spacer(modifier = Modifier.height(16.dp))
                                FixedLabelField(
                                    label = "Product Code",
                                    value = state.productCode,
                                    onValueChange = viewModel::updateProductCode,
                                    placeholder = "Product Code Will Reflect Here",
                                    errorMessage = state.errors["productCode"],
                                    maxLength = 15,
                                    modifier = Modifier.focusRequester(productCodeFocus)
                                )
                                Spacer(modifier = Modifier.height(16.dp))
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(24.dp))
                    ScratchCardUI()

                    Spacer(modifier = Modifier.height(24.dp))

                    VideoPreviewCard(
                        title = "Watch What Makes It Special",
                        subtitle = "Detailed Video",
                        imageRes = listOf(
                            R.drawable.bg_single_phone,
                            R.drawable.bg_blue_phone,
                            R.drawable.bg_purple_phone,
                            R.drawable.bg_golden_phone
                        ),
                        url = "https://www.linkedin.com/in/pranaypatil77/"
                    )


                    Spacer(modifier = Modifier.height(32.dp))

                    Button(
                        onClick = { viewModel.submitFinalPreBooking(context) },
                        enabled = !state.isSubmitting,
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(56.dp)
                            .padding(horizontal = 16.dp),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE67E22))
                    ) {
                        if (state.isSubmitting) {
                            CircularProgressIndicator(modifier = Modifier.size(24.dp))
                            Spacer(Modifier.width(12.dp))
                            Text("Finalizing...", color = Color.White, fontSize = 16.sp)
                        } else {
                            Text("Submit", color = Color.White, fontSize = 16.sp)
                        }
                    }

                    Spacer(modifier = Modifier.height(32.dp))

                }
                if (!showFullForm) {
                    PreBookingCard(
                        state.preBookingCode
                    )
                    ColorSelectionCard(
                        colors = state.availableColors,
                        selectedIndex = state.selectedColorIndex,
                        onColorSelected = viewModel::selectColor,
                        isLoading = state.isLoadingColors,
                        enabled = false
                    )

                    Spacer(modifier = Modifier.height(32.dp))

                    VideoPreviewCard(
                        title = "Watch What Makes It Special",
                        subtitle = "Detailed Video",
                        imageRes = listOf(
                            R.drawable.bg_purple_phone,
                            R.drawable.bg_blue_phone,
                            R.drawable.bg_golden_phone
                        ),
                        url = "https://www.linkedin.com/in/pranaypatil77/"
                    )


                    Spacer(modifier = Modifier.height(32.dp))
                }
            }
            PullRefreshIndicator(
                refreshing = isPullRefreshing,
                state = pullRefreshState,
                modifier = Modifier.align(Alignment.TopCenter)
            )

            if (state.isSubmitting) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(Color.Black.copy(alpha = 0.4f)),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(color = Color.White)
                }
            }

        }
    }
}