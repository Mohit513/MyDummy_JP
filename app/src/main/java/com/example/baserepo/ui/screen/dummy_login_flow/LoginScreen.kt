package com.example.baserepo.ui.screen.dummy_login_flow

import android.Manifest
import android.annotation.SuppressLint
import android.net.Uri
import android.util.Log
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.Button
import androidx.compose.material.ButtonDefaults
import androidx.compose.material.CircularProgressIndicator
import androidx.compose.material.Icon
import androidx.compose.material.Text
import androidx.compose.material.TextButton
import androidx.compose.material.TopAppBar
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.baserepo.ui.components.AppCustomCard
import com.example.baserepo.ui.screen.dummy_login_flow.state.LoginEffect
import com.example.baserepo.ui.screen.dummy_login_flow.state.LoginEvent
import com.example.baserepo.ui.screen.dummy_login_flow.vm.LoginViewModel
import com.example.baserepo.ui.screen.file_picker.ImageSourceBottomSheet
import com.example.baserepo.ui.theme.MineShaft_5
import com.example.baserepo.util.FilePickerUtils
import com.example.baserepo.util.FilePickerUtils.getFileName
import com.example.baserepo.util.PermissionUtils
import kotlinx.coroutines.launch

@SuppressLint("CoroutineCreationDuringComposition")
@Composable
fun LoginScreen(
    viewModel: LoginViewModel = viewModel(),
    onNavigateToHome: (String) -> Unit,
    modifier: Modifier = Modifier,
) {

    val context = LocalContext.current
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    var showBottomSheet by remember { mutableStateOf(false) }
    var selectedFileName by remember { mutableStateOf<String?>(null) }
    var selectedFileUri by remember { mutableStateOf<Uri?>(null) }
    var cameraTempUri by remember { mutableStateOf<Uri?>(null) }

    val snackbarHostState = remember { SnackbarHostState() }
    val coroutineScope = rememberCoroutineScope()

    // Camera Launcher
    val cameraLauncher = FilePickerUtils.rememberCameraLauncher {
        cameraTempUri?.let {
            selectedFileUri = it
            selectedFileName = getFileName(context, it)
        }
    }

    // Camera Permission Launcher
    val cameraPermissionLauncher =
        PermissionUtils.rememberCameraPermissionLauncher { granted ->
            if (granted) {
                cameraTempUri = FilePickerUtils.createTempImageUri(context)
                cameraLauncher.launch(cameraTempUri)
            } else {
                coroutineScope.launch {
                    snackbarHostState.showSnackbar("Camera permission denied")
                }
            }
        }

    // Gallery Launcher
    val galleryLauncher = FilePickerUtils.rememberGalleryLauncher { uri ->
        uri?.let {
            selectedFileUri = it
            selectedFileName = getFileName(context, it)
        }
    }

    // Document Launcher
    val documentLauncher = FilePickerUtils.rememberDocumentLauncher { uri ->
        uri?.let {
            selectedFileUri = it
            selectedFileName = getFileName(context, it)
        }
    }

    // Effects
    LaunchedEffect(Unit) {
        viewModel.effect.collect { effect ->
            when (effect) {
                is LoginEffect.NavigateToHome -> {
                    onNavigateToHome("ABC123")
                    Log.d("loginSuccess", "Navigation Success")
                }

                is LoginEffect.ShowSnackbar -> {
                    snackbarHostState.showSnackbar(effect.message)
                }
            }
        }
    }

    // UI
    Scaffold(
        modifier = modifier.fillMaxSize(),
        topBar = {
            TopAppBar(
                title = { Text("Login") },
                navigationIcon = {
                    IconButton(onClick = {}) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        },
        snackbarHost = { SnackbarHost(snackbarHostState) }
    ) { padding ->

        AppCustomCard(
            modifier = Modifier
                .padding(padding)
                .padding(24.dp)
                .wrapContentHeight()
        ) {

            Column(
                modifier = Modifier.padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                Text(
                    text = "Welcome Back",
                    style = MaterialTheme.typography.headlineMedium
                )

                Spacer(Modifier.height(32.dp))

                OutlinedTextField(
                    value = state.userName ?: "",
                    onValueChange = {
                        viewModel.onEvent(LoginEvent.UpdateEmail(it))
                    },
                    label = { Text("Email") },
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(Modifier.height(16.dp))

                OutlinedTextField(
                    value = state.password ?: "",
                    onValueChange = {
                        viewModel.onEvent(LoginEvent.UpdatePassword(it))
                    },
                    label = { Text("Password") },
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    singleLine = true,
                    modifier = Modifier.fillMaxWidth()
                )

                Spacer(Modifier.height(16.dp))

                OutlinedTextField(
                    value = selectedFileName ?: "",
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Selected File") },
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { showBottomSheet = true }
                )

                Spacer(Modifier.height(8.dp))

                Button(
                    onClick = { showBottomSheet = true },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text("Select File")
                }

                Spacer(Modifier.height(16.dp))

                Button(
                    onClick = {
                        viewModel.onEvent(LoginEvent.LoginClicked)
                    },
                    enabled = !state.isLoading,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp),
                    colors = ButtonDefaults.buttonColors(
                        backgroundColor = MineShaft_5,
                        contentColor = Color.Yellow
                    )
                ) {
                    if (state.isLoading) {
                        CircularProgressIndicator(
                            modifier = Modifier.size(24.dp),
                            strokeWidth = 2.dp
                        )
                    } else {
                        Text("Login")
                    }
                }

                Spacer(Modifier.height(8.dp))

                TextButton(onClick = {}) {
                    Text("Don't have an account? Register")
                }
            }
        }

        // Bottom Sheet
        if (showBottomSheet) {
            ImageSourceBottomSheet(
                onCameraSelected = {

                    showBottomSheet = false

                    if (PermissionUtils.hasCameraPermission(context)) {
                        cameraTempUri = FilePickerUtils.createTempImageUri(context)
                        cameraLauncher.launch(cameraTempUri)
                    } else {
                        cameraPermissionLauncher.launch(
                            Manifest.permission.CAMERA
                        )
                    }
                },
                onGallerySelected = {
                    showBottomSheet = false
                    galleryLauncher.launch("image/*")
                },
                onFileSelected = {
                    showBottomSheet = false
                    documentLauncher.launch(arrayOf("*/*"))
                },
                onDismiss = { showBottomSheet = false }
            )
        }
    }
}