@file:OptIn(ExperimentalMaterial3Api::class)
package com.app.flohealthy.screen

import android.widget.Toast
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.app.flohealthy.components.Auth.AuthButton
import com.app.flohealthy.components.Auth.AuthContainer
import com.app.flohealthy.components.TextFieldCustom
import com.app.flohealthy.model.request.LoginRequest
import com.app.flohealthy.model.response.parseErrorBody
import com.app.flohealthy.navigation.Screen
import com.app.flohealthy.service.ApiClient
import com.app.flohealthy.ui.theme.*
import com.app.flohealthy.util.UserPreferenceManager
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

@Composable
fun LoginScreen(
    navHostController: NavHostController
) {
    var identifier by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var isLoading by remember { mutableStateOf(false) }

    val passwordFocusRequester = remember { FocusRequester() }
    val keyboardController = LocalSoftwareKeyboardController.current

    val context = LocalContext.current

    val userPreferenceManager = remember { UserPreferenceManager(context) }

    AuthContainer {

                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp)
                        .verticalScroll(rememberScrollState())
                        .imePadding(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Spacer(modifier = Modifier.height(120.dp))

                    // Welcome Text
                    Text(
                        text = "Selamat Datang Kembali",
                        fontSize = 32.sp,
                        fontWeight = FontWeight.Bold,
                        color = DarkPink,
                        textAlign = TextAlign.Center
                    )

                    Text(
                        text = "Login untuk melanjutkan",
                        fontSize = 16.sp,
                        color = Gray,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(top = 8.dp)
                    )

                    Spacer(modifier = Modifier.height(60.dp))

                    // Login Form Card
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(20.dp),
                        colors = CardDefaults.cardColors(
                            containerColor = White
                        ),
                        elevation = CardDefaults.cardElevation(defaultElevation = 12.dp)
                    ) {
                        Column(
                            modifier = Modifier.padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            // Username Field
                            TextFieldCustom(
                                value = identifier,
                                onValueChange = { identifier = it },
                                label = "Email/Username",
                                leadingIcon = Icons.Default.Person,
                                keyboardOptions = KeyboardOptions(
                                    keyboardType = KeyboardType.Text,
                                    imeAction = ImeAction.Next
                                ),
                                keyboardActions = KeyboardActions(
                                    onNext = { passwordFocusRequester.requestFocus() }
                                )
                            )

                            Spacer(modifier = Modifier.height(16.dp))

                            // Password Field
                            TextFieldCustom(
                                value = password,
                                onValueChange = { password = it },
                                label = "Password",
                                leadingIcon = Icons.Default.Lock,
                                trailingIcon = if (passwordVisible) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                                onTrailingIconClick = { passwordVisible = !passwordVisible },
                                visualTransformation = if (passwordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                                keyboardOptions = KeyboardOptions(
                                    keyboardType = KeyboardType.Password,
                                    imeAction = ImeAction.Done
                                ),
                                keyboardActions = KeyboardActions(
                                    onDone = {
                                        keyboardController?.hide()
                                    }
                                ),
                                modifier = Modifier.focusRequester(passwordFocusRequester)
                            )

                            Spacer(modifier = Modifier.height(24.dp))

                            AuthButton(
                                text = "Login",
                                onClick = {
                                    if (identifier.isBlank()) {
                                        Toast.makeText(
                                            context,
                                            "Email atau username tidak boleh kosong",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                        return@AuthButton
                                    }
                                    if (password.isBlank()) {
                                        Toast.makeText(
                                            context,
                                            "Password tidak boleh kosong",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                        return@AuthButton
                                    }
                                    isLoading = true
                                    CoroutineScope(Dispatchers.IO).launch {
                                        try {
                                            val response = ApiClient.instance.login(
                                                LoginRequest(
                                                    identifier = identifier,
                                                    password = password
                                                )
                                            )


                                            if (response.isSuccessful) {
                                                val body = response.body()
                                                isLoading = false
                                                if (body != null) {
                                                    CoroutineScope(Dispatchers.Main).launch {
                                                        // ⬇ Simpan ke preferences
                                                        body.user?.let { user ->
                                                            CoroutineScope(Dispatchers.IO).launch {
                                                                userPreferenceManager.saveUserLoginData(user, body.token ?: "")
                                                            }
                                                        }

                                                        Toast.makeText(
                                                            context,
                                                            "Selamat datang ${body.user?.fullName}",
                                                            Toast.LENGTH_SHORT
                                                        ).show()
                                                        navHostController.navigate(Screen.Home.route)
                                                    }
                                                }
                                            } else {
                                                isLoading = false
                                                val errorResponse = parseErrorBody(response.errorBody())
                                                CoroutineScope(Dispatchers.Main).launch {
                                                    Toast.makeText(
                                                        context,
                                                        errorResponse?.error
                                                            ?: "Login gagal. Silakan coba lagi.",
                                                        Toast.LENGTH_SHORT
                                                    ).show()
                                                }
                                            }
                                        } catch (e: Exception) {
                                            isLoading = false
                                            CoroutineScope(Dispatchers.Main).launch {
                                                Toast.makeText(
                                                    context,
                                                    "Terjadi kesalahan: ${e.localizedMessage}",
                                                    Toast.LENGTH_SHORT
                                                ).show()
                                            }
                                        }
                                    }
                                },
                                isLoading = isLoading,
                                modifier = Modifier.fillMaxWidth()
                            )

        //                    Spacer(modifier = Modifier.height(16.dp))
        //
        //                    // Forgot Password
        //                    Text(
        //                        text = "Forgot Password?",
        //                        color = PrimaryPink,
        //                        fontSize = 14.sp,
        //                        fontWeight = FontWeight.Medium,
        //                        modifier = Modifier.clickable { /* Handle forgot password */ }
        //                    )
                        }
                    }

                    Spacer(modifier = Modifier.height(32.dp))

                    // Register Link
                    Row(
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "Belum memiliki akun? ",
                            color = Gray,
                            fontSize = 14.sp
                        )
                        Text(
                            text = "Register",
                            color = PrimaryPink,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.clickable { navHostController.navigate(Screen.Register.route) }
                        )
                    }
        }
    }
}

@Preview(showBackground = true, showSystemUi = true)
@Composable
fun LoginScreenPreview() {
    val navHostController = rememberNavController()
    MaterialTheme {
        LoginScreen(navHostController = navHostController)
    }
}
