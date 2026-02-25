package com.example.baserepo.ui.screen.techno_screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.pullrefresh.PullRefreshIndicator
import androidx.compose.material.pullrefresh.rememberPullRefreshState
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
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
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import androidx.navigation.NavHostController
import com.example.baserepo.R
import com.example.baserepo.ui.components.FixedLabelField
import com.example.baserepo.ui.components.ui_constant.Dimens
import com.example.baserepo.ui.screen.techno_screen.viewmodel.TechnoViewModel
import com.example.baserepo.ui.theme.MineShaft_5

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun TechnoPreRegScreen( viewModel: TechnoViewModel = viewModel(),
                        navController: NavHostController? = null,
                        userKey: String = ""
){
    val context = LocalContext.current
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val retailerCodeFocus = remember { FocusRequester() }
    val retailerNameFocus = remember { FocusRequester() }
    val customerNameFocus = remember { FocusRequester() }
    val customerNumberFocus = remember { FocusRequester() }
    val emailFocus = remember { FocusRequester() }
    val pinCodeFocus = remember { FocusRequester() }

    LaunchedEffect(state.firstErrorField) {
        when (state.firstErrorField) {
            "retailerCode" -> retailerCodeFocus.requestFocus()
            "retailerName" -> retailerNameFocus.requestFocus()
            "customerName" -> customerNameFocus.requestFocus()
            "customerNumber" -> customerNumberFocus.requestFocus()
            "email" -> emailFocus.requestFocus()
            "pinCode" -> pinCodeFocus.requestFocus()
        }
    }


    LaunchedEffect(Unit) {
        viewModel.checkAppEntryState(context)
    }
    LaunchedEffect(Unit) {
        viewModel.loadSavedData(context)
    }

    val isRefreshing = state.isLoadingColors || state.isSubmitting

    val pullRefreshState = rememberPullRefreshState(
        refreshing = isRefreshing,
        onRefresh = {
            // what should recompose / reload
            viewModel.checkAppEntryState(context)
            viewModel.loadSavedData(context)
        }
    )

    Scaffold(
        containerColor = Color.Transparent,
        contentColor = MaterialTheme.colorScheme.onBackground
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxSize()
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

            Spacer(modifier = Modifier.height(Dimens.paddingLarge))

            Text(
                text = "Be The First To Experience\nWhat's Coming",
                color = MineShaft_5,
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center,
                lineHeight = 34.sp
            )

            Spacer(modifier = Modifier.height(Dimens.paddingSmallFit))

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

            Spacer(modifier = Modifier.height(Dimens.paddingExtraLarge))
//            if (!state.submitSuccess)
//            {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 20.dp)
                    .padding(horizontal = 12.dp)
            )
            {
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
                            label = "Retailer Code",
                            value = state.retailerCode,
                            onValueChange = viewModel::updateRetailerCode,
                            placeholder = "Enter Retailer code",
                            errorMessage = state.errors["retailerCode"],
                            maxLength = 12,
                            keyboardType = KeyboardType.Number,
                            modifier = Modifier.focusRequester(retailerCodeFocus)

                        )
                        Spacer(modifier = Modifier.height(16.dp))

                        FixedLabelField(
                            label = "Retailer Name",
                            value = state.retailerName,
                            onValueChange = viewModel::updateRetailerName,
                            placeholder = "Retailer name will reflect here",
                            errorMessage = state.errors["retailerName"],
                            maxLength = 50,
//                                modifier = Modifier.focusRequester(reta)

                        )
                        Spacer(modifier = Modifier.height(16.dp))

                        FixedLabelField(
                            label = "Customer Name",
                            value = state.customerName,
                            onValueChange = viewModel::updateCustomerName,
                            placeholder = "Enter customer name",
                            errorMessage = state.errors["customerName"],
                            maxLength = 60,
                            modifier = Modifier.focusRequester(customerNameFocus)

                        )
                        Spacer(modifier = Modifier.height(16.dp))

                        FixedLabelField(
                            label = "Customer Number",
                            value = state.customerNumber,
                            onValueChange = viewModel::updateCustomerNumber,
                            placeholder = "Enter customer number",
                            errorMessage = state.errors["customerNumber"],
                            maxLength = 10,
                            keyboardType = KeyboardType.Phone,
                            modifier = Modifier.focusRequester(customerNumberFocus)

                        )
                        Spacer(modifier = Modifier.height(16.dp))

                        FixedLabelField(
                            label = "Email Address",
                            value = state.email,
                            onValueChange = viewModel::updateEmail,
                            placeholder = "Enter Email Address",
                            errorMessage = state.errors["email"],
                            maxLength = 100,
                            keyboardType = KeyboardType.Email,
                            modifier = Modifier.focusRequester(emailFocus)

                        )
                        Spacer(modifier = Modifier.height(16.dp))

                        FixedLabelField(
                            label = "Pin Code",
                            value = state.pinCode,
                            onValueChange = viewModel::updatePinCode,
                            placeholder = "Enter Pin Code",
                            errorMessage = state.errors["pinCode"],
                            maxLength = 6,
                            keyboardType = KeyboardType.Number,
                            imeAction = ImeAction.Done,
                            modifier = Modifier.focusRequester(pinCodeFocus)

                        )
                    }
                }
            }

            ColorSelectionCard(
                colors = state.availableColors,
                selectedIndex = state.selectedColorIndex,
                onColorSelected = viewModel::selectColor,
                isLoading = state.isLoadingColors
            )

            Spacer(modifier = Modifier.height(24.dp))

            VideoPreviewCard(
                title = "Watch What Makes It Special",
                subtitle = "Detailed Video",
                imageRes = listOf(R.drawable.bg_single_phone,R.drawable.bg_blue_phone,R.drawable.bg_purple_phone,R.drawable.bg_golden_phone),
                url = "https://www.linkedin.com/in/pranaypatil77/"
            )
//            }
            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = { viewModel.submitPreRegistration(context) },
                enabled = !state.isSubmitting,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)

                    .padding(horizontal = 16.dp),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFE67E22))
            ) {
                if (state.isSubmitting) {
//                    CircularProgressIndicator(modifier = Modifier.size(24.dp))
                    Spacer(Modifier.width(12.dp))
                    Text("Submitting...",color= Color.White, fontSize = 12.sp)
                } else {
                    Text("Submit",color= Color.White, fontSize = 16.sp)
                }
            }

            Spacer(modifier = Modifier.height(32.dp))
        }

//        if (state.isSubmitting) {
//            Box(
//                modifier = Modifier
//                    .fillMaxSize()
//                    .background(Color.Black.copy(alpha = 0.4f)),
//                contentAlignment = Alignment.Center
//            ) {
//                CircularProgressIndicator(color = Color.White)
//            }
//        }
        Box(
            modifier = Modifier.fillMaxSize()
        ) {
            PullRefreshIndicator(
                refreshing = isRefreshing,
                state = pullRefreshState,
                modifier = Modifier.align(Alignment.TopCenter)
            )
        }
    }
}