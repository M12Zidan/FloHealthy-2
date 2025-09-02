@file:OptIn(ExperimentalMaterial3Api::class)
package com.app.flohealthy.screen

import android.annotation.SuppressLint
import android.os.Build
import android.widget.Toast
import androidx.annotation.RequiresApi
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material.icons.filled.Wc
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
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
import androidx.compose.ui.unit.*
import androidx.navigation.NavHostController
import androidx.navigation.compose.rememberNavController
import com.app.flohealthy.components.Auth.AuthButton
import com.app.flohealthy.components.Auth.AuthContainer
import com.app.flohealthy.components.DatePickerDialog
import com.app.flohealthy.components.TextFieldCustom
import com.app.flohealthy.model.request.LoginRequest
import com.app.flohealthy.model.request.RegisterRequest
import com.app.flohealthy.model.response.parseErrorBody
import com.app.flohealthy.navigation.Screen
import com.app.flohealthy.service.ApiClient
import com.app.flohealthy.ui.theme.*
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun RegisterScreen(
    navHostController: NavHostController
) {
    var username by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var fullName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var dateOfBirth by remember { mutableStateOf("") }
    var gender by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var passwordVisible by remember { mutableStateOf(false) }
    var confirmPasswordVisible by remember { mutableStateOf(false) }
    var isLoading by remember { mutableStateOf(false) }
    var showDatePicker by remember { mutableStateOf(false) }
    var showGenderDropdown by remember { mutableStateOf(false) }

    val genderOptions = listOf("Laki-Laki", "Perempuan")

    val focusRequesters = remember {
        List(7) { FocusRequester() }
    }
    val keyboardController = LocalSoftwareKeyboardController.current
    val context = LocalContext.current

    AuthContainer {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp)
                .verticalScroll(rememberScrollState())
                .imePadding(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(60.dp))

            // Welcome Text
            Text(
                text = "Buat Akun",
                fontSize = 32.sp,
                fontWeight = FontWeight.Bold,
                color = DarkPink,
                textAlign = TextAlign.Center
            )

            Text(
                text = "Register untuk memulai",
                fontSize = 16.sp,
                color = Gray,
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = 8.dp)
            )

            Spacer(modifier = Modifier.height(40.dp))

            // Register Form Card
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
                    // Full Name Field
                    TextFieldCustom(
                        value = fullName,
                        onValueChange = { fullName = it },
                        label = "Nama Lengkap",
                        leadingIcon = Icons.Default.Badge,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Text,
                            imeAction = ImeAction.Next
                        ),
                        keyboardActions = KeyboardActions(
                            onNext = { focusRequesters[1].requestFocus() }
                        ),
                        modifier = Modifier.focusRequester(focusRequesters[0])
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Username Field
                    TextFieldCustom(
                        value = username,
                        onValueChange = { username = it },
                        label = "Username",
                        leadingIcon = Icons.Default.Person,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Text,
                            imeAction = ImeAction.Next
                        ),
                        keyboardActions = KeyboardActions(
                            onNext = { focusRequesters[2].requestFocus() }
                        ),
                        modifier = Modifier.focusRequester(focusRequesters[1])
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Email Field
                    TextFieldCustom(
                        value = email,
                        onValueChange = { email = it },
                        label = "Email",
                        leadingIcon = Icons.Default.Email,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Email,
                            imeAction = ImeAction.Next
                        ),
                        keyboardActions = KeyboardActions(
                            onNext = { focusRequesters[3].requestFocus() }
                        ),
                        modifier = Modifier.focusRequester(focusRequesters[2])
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Gender Field
                    Box(modifier = Modifier.fillMaxWidth()) {
                        TextFieldCustom(
                            value = gender,
                            onValueChange = {},
                            label = "Jenis Kelamin",
                            leadingIcon = Icons.Default.Wc,
                            trailingIcon = Icons.Default.ArrowDropDown,
                            onTrailingIconClick = { showGenderDropdown = true },
                            readOnly = true,
                            modifier = Modifier
                                .focusRequester(focusRequesters[3])
                                .fillMaxWidth()
                                .clickable { showGenderDropdown = true } // ini penting agar seluruh field bisa membuka dropdown
                        )

                        DropdownMenu(
                            expanded = showGenderDropdown,
                            onDismissRequest = { showGenderDropdown = false },
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            genderOptions.forEach { option ->
                                DropdownMenuItem(
                                    text = {
                                        Text(
                                            text = option,
                                            color = if (gender == option) PrimaryPink else Gray
                                        )
                                    },
                                    onClick = {
                                        gender = option
                                        showGenderDropdown = false
                                    }
                                )
                            }
                        }
                    }


                    Spacer(modifier = Modifier.height(16.dp))

                    // Date of Birth Field
                    TextFieldCustom(
                        value = dateOfBirth,
                        onValueChange = { dateOfBirth = it },
                        label = "Tanggal Lahir",
                        leadingIcon = Icons.Default.CalendarToday,
                        trailingIcon = Icons.Default.DateRange,
                        onTrailingIconClick = { showDatePicker = true },
                        readOnly = true,
                        keyboardOptions = KeyboardOptions(
                            imeAction = ImeAction.Next
                        ),
                        keyboardActions = KeyboardActions(
                            onNext = { focusRequesters[5].requestFocus() }
                        ),
                        modifier = Modifier
                            .focusRequester(focusRequesters[4])
                            .clickable { showDatePicker = true }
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
                            imeAction = ImeAction.Next
                        ),
                        keyboardActions = KeyboardActions(
                            onNext = { focusRequesters[6].requestFocus() }
                        ),
                        modifier = Modifier.focusRequester(focusRequesters[5])
                    )

                    Spacer(modifier = Modifier.height(16.dp))

                    // Confirm Password Field
                    TextFieldCustom(
                        value = confirmPassword,
                        onValueChange = { confirmPassword = it },
                        label = "Ulangi Password",
                        leadingIcon = Icons.Default.Lock,
                        trailingIcon = if (confirmPasswordVisible) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                        onTrailingIconClick = { confirmPasswordVisible = !confirmPasswordVisible },
                        visualTransformation = if (confirmPasswordVisible) VisualTransformation.None else PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Password,
                            imeAction = ImeAction.Done
                        ),
                        keyboardActions = KeyboardActions(
                            onDone = {
                                keyboardController?.hide()
                            }
                        ),
                        modifier = Modifier.focusRequester(focusRequesters[6])
                    )

                    Spacer(modifier = Modifier.height(24.dp))

                    // Register Button
                    AuthButton(
                        text = "Register",
                        onClick = {
                            // Validasi frontend sesuai backend
                            if (fullName.length < 3) {
                                Toast.makeText(context, "Nama lengkap minimal 3 karakter", Toast.LENGTH_SHORT).show()
                                return@AuthButton
                            }

                            if (username.length < 3) {
                                Toast.makeText(context, "Username minimal 3 karakter", Toast.LENGTH_SHORT).show()
                                return@AuthButton
                            }

                            val emailPattern = Regex("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,6}\$")
                            if (!email.matches(emailPattern)) {
                                Toast.makeText(context, "Format email tidak valid", Toast.LENGTH_SHORT).show()
                                return@AuthButton
                            }

                            if (password.length < 6) {
                                Toast.makeText(context, "Password minimal 6 karakter", Toast.LENGTH_SHORT).show()
                                return@AuthButton
                            }

                            if (password != confirmPassword) {
                                Toast.makeText(context, "Password dan Konfirmasi Password tidak cocok", Toast.LENGTH_SHORT).show()
                                return@AuthButton
                            }

                            if (gender != "Laki-Laki" && gender != "Perempuan") {
                                Toast.makeText(context, "Pilih gender yang valid", Toast.LENGTH_SHORT).show()
                                return@AuthButton
                            }

                            // Validasi dan parsing tanggal
                            if (!dateOfBirth.matches(Regex("^\\d{4}-\\d{2}-\\d{2}\$"))) {
                                Toast.makeText(context, "Tanggal lahir tidak valid (format harus yyyy-MM-dd)", Toast.LENGTH_SHORT).show()
                                return@AuthButton
                            }

                            val parsedDate = try {
                                LocalDate.parse(dateOfBirth)
                            } catch (e: Exception) {
                                Toast.makeText(context, "Tanggal lahir tidak valid", Toast.LENGTH_SHORT).show()
                                return@AuthButton
                            }

                            val formattedDate = parsedDate.format(DateTimeFormatter.ISO_LOCAL_DATE)

                            isLoading = true
                            CoroutineScope(Dispatchers.IO).launch {
                                try {
                                    val response = ApiClient.instance.register(
                                        RegisterRequest(
                                            username = username,
                                            password = password,
                                            fullName = fullName,
                                            email = email,
                                            gender = gender,
                                            dateOfBirth = formattedDate
                                        )
                                    )

                                    isLoading = false

                                    if (response.isSuccessful) {
                                        val body = response.body()
                                        CoroutineScope(Dispatchers.Main).launch {
                                            Toast.makeText(
                                                context,
                                                "Registrasi berhasil: ${body?.user?.fullName}",
                                                Toast.LENGTH_SHORT
                                            ).show()
                                            navHostController.navigate(Screen.Login.route) {
                                                popUpTo(Screen.Register.route) { inclusive = true }
                                            }
                                        }
                                    } else {
                                        val errorResponse = parseErrorBody(response.errorBody())
                                        CoroutineScope(Dispatchers.Main).launch {
                                            Toast.makeText(
                                                context,
                                                errorResponse?.error ?: "Registrasi gagal. Coba lagi.",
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


                }
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Login Link
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Sudah punya akun? ",
                    color = Gray,
                    fontSize = 14.sp
                )
                Text(
                    text = "Login",
                    color = PrimaryPink,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.clickable { navHostController.navigate(Screen.Login.route) }
                )
            }
        }
    }

    // Date Picker Dialog
    if (showDatePicker) {
        DatePickerDialog(
            onDateSelected = { selectedDate ->
                dateOfBirth = selectedDate
                showDatePicker = false
            },
            onDismiss = { showDatePicker = false }
        )
    }
}


@RequiresApi(Build.VERSION_CODES.O)
@Preview(showBackground = true, showSystemUi = true)
@Composable
fun RegisterScreenPreview() {
    val navHostController = rememberNavController()
    MaterialTheme {
        RegisterScreen(navHostController = navHostController)
    }
}