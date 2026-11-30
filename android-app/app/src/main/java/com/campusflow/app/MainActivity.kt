
package com.campusflow.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF080D19)
private val Blue = Color(0xFF1769FF)
private val Cyan = Color(0xFF43B9FF)
private val White = Color(0xFFF5F8FF)
private val Muted = Color(0xFF9AAAC5)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                CampusFlowApp()
            }
        }
    }
}

@Composable
fun CampusFlowApp() {
    var screen by remember { mutableStateOf("welcome") }
    var pendingUsn by remember { mutableStateOf("") }
    var pendingEmail by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(Color(0xFF132747), Navy, Navy)
                )
            )
    ) {
        when (screen) {
            "welcome" -> WelcomeScreen(
                onLogin = { screen = "login" },
                onRegister = { screen = "register" }
            )

            "login" -> LoginScreen(
                onBack = { screen = "welcome" },
                onRegister = { screen = "register" },
                onForgot = { screen = "forgot" }
            )

            "register" -> RegisterScreen(
                onBack = { screen = "welcome" },
                onLogin = { screen = "login" },
                onContinue = { usn, email ->
                    pendingUsn = usn
                    pendingEmail = email
                    screen = "otp"
                }
            )

            "otp" -> OtpScreen(
                usn = pendingUsn,
                email = pendingEmail,
                onBack = { screen = "register" }
            )

            "forgot" -> ForgotScreen(
                onBack = { screen = "login" }
            )
        }
    }
}

@Composable
fun BrandHeader() {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(64.dp)
                .background(
                    Brush.linearGradient(listOf(Blue, Cyan)),
                    RoundedCornerShape(20.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                "C",
                color = White,
                fontSize = 42.sp,
                fontWeight = FontWeight.ExtraBold
            )
        }

        Spacer(Modifier.height(14.dp))

        Text(
            "CampusFlow",
            color = White,
            fontSize = 29.sp,
            fontWeight = FontWeight.Bold
        )

        Text(
            "YOUR CAMPUS. ONE ECOSYSTEM.",
            color = Cyan,
            fontSize = 10.sp,
            letterSpacing = 2.sp,
            fontWeight = FontWeight.SemiBold
        )
    }
}

@Composable
fun WelcomeScreen(
    onLogin: () -> Unit,
    onRegister: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 26.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        BrandHeader()

        Spacer(Modifier.height(42.dp))

        Text(
            "Everything on campus.\nOne simple experience.",
            color = White,
            fontSize = 27.sp,
            lineHeight = 35.sp,
            fontWeight = FontWeight.Bold,
            textAlign = androidx.compose.ui.text.style.TextAlign.Center
        )

        Spacer(Modifier.height(14.dp))

        Text(
            "Stay connected with announcements, academics\nand everything happening around your campus.",
            color = Muted,
            fontSize = 13.sp,
            lineHeight = 21.sp,
            textAlign = androidx.compose.ui.text.style.TextAlign.Center
        )

        Spacer(Modifier.height(38.dp))

        PrimaryButton("Login as Student", onLogin)

        Spacer(Modifier.height(13.dp))

        OutlinedButton(
            onClick = onRegister,
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = RoundedCornerShape(15.dp),
            border = androidx.compose.foundation.BorderStroke(
                1.dp, Color(0xFF344966)
            ),
            colors = ButtonDefaults.outlinedButtonColors(
                contentColor = White
            )
        ) {
            Text(
                "Create Student Account",
                fontWeight = FontWeight.SemiBold
            )
        }

        Spacer(Modifier.height(32.dp))

        Text(
            "SECURE • CONNECTED • CAMPUS-READY",
            color = Muted,
            fontSize = 9.sp,
            letterSpacing = 1.5.sp
        )
    }
}

@Composable
fun PrimaryButton(
    label: String,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        modifier = Modifier
            .fillMaxWidth()
            .height(54.dp),
        shape = RoundedCornerShape(15.dp),
        colors = ButtonDefaults.buttonColors(
            containerColor = Blue,
            contentColor = White
        )
    ) {
        Text(
            label,
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold
        )
    }
}

@Composable
fun AppTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    password: Boolean = false
) {
    var visible by remember { mutableStateOf(false) }

    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(label) },
        modifier = Modifier.fillMaxWidth(),
        singleLine = true,
        shape = RoundedCornerShape(14.dp),
        visualTransformation = if (password && !visible)
            PasswordVisualTransformation()
        else VisualTransformation.None,
        keyboardOptions = KeyboardOptions(
            keyboardType = if (password)
                KeyboardType.Password
            else KeyboardType.Text
        ),
        trailingIcon = {
            if (password) {
                TextButton(onClick = { visible = !visible }) {
                    Text(
                        if (visible) "Hide" else "Show",
                        color = Cyan
                    )
                }
            }
        },
        colors = OutlinedTextFieldDefaults.colors(
            focusedTextColor = White,
            unfocusedTextColor = White,
            focusedBorderColor = Cyan,
            unfocusedBorderColor = Color(0xFF344966),
            focusedLabelColor = Cyan,
            unfocusedLabelColor = Muted,
            cursorColor = Cyan
        )
    )
}

@Composable
fun ScreenTitle(title: String, subtitle: String) {
    Text(
        title,
        color = White,
        fontSize = 28.sp,
        fontWeight = FontWeight.Bold
    )

    Spacer(Modifier.height(8.dp))

    Text(subtitle, color = Muted, fontSize = 13.sp)
}

@Composable
fun LoginScreen(
    onBack: () -> Unit,
    onRegister: () -> Unit,
    onForgot: () -> Unit
) {
    var usn by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(26.dp),
        verticalArrangement = Arrangement.Center
    ) {
        TextButton(onClick = onBack) {
            Text("← Back", color = Cyan)
        }

        Spacer(Modifier.height(22.dp))
        BrandHeader()
        Spacer(Modifier.height(36.dp))

        ScreenTitle(
            "Welcome back",
            "Sign in with your registered student credentials."
        )

        Spacer(Modifier.height(25.dp))

        AppTextField(
            usn,
            { usn = it.uppercase(); error = "" },
            "University Seat Number (USN)"
        )

        Spacer(Modifier.height(16.dp))

        AppTextField(
            password,
            { password = it; error = "" },
            "Password",
            password = true
        )

        TextButton(
            onClick = onForgot,
            modifier = Modifier.align(Alignment.End)
        ) {
            Text("Forgot password?", color = Cyan)
        }

        if (error.isNotEmpty()) {
            Text(error, color = Color(0xFFFF8585), fontSize = 12.sp)
            Spacer(Modifier.height(10.dp))
        }

        PrimaryButton("Sign In") {
            error = when {
                usn.isBlank() -> "Please enter your USN."
                password.isBlank() -> "Please enter your password."
                else -> "Login API is not connected yet."
            }
        }

        Spacer(Modifier.height(20.dp))

        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("New student? ", color = Muted)

            TextButton(onClick = onRegister) {
                Text("Register", color = Cyan)
            }
        }
    }
}

@Composable
fun RegisterScreen(
    onBack: () -> Unit,
    onLogin: () -> Unit,
    onContinue: (String, String) -> Unit
) {
    var usn by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var error by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(26.dp),
        verticalArrangement = Arrangement.Center
    ) {
        TextButton(onClick = onBack) {
            Text("← Back", color = Cyan)
        }

        Spacer(Modifier.height(20.dp))

        ScreenTitle(
            "Join CampusFlow",
            "Register using your official college details."
        )

        Spacer(Modifier.height(28.dp))

        AppTextField(
            usn,
            { usn = it.uppercase().trim(); error = "" },
            "University Seat Number"
        )

        Spacer(Modifier.height(16.dp))

        AppTextField(
            email,
            { email = it.trim(); error = "" },
            "College Email"
        )

        Spacer(Modifier.height(24.dp))

        if (error.isNotEmpty()) {
            Text(error, color = Color(0xFFFF8585), fontSize = 12.sp)
            Spacer(Modifier.height(10.dp))
        }

        PrimaryButton("Continue Registration") {
            error = when {
                usn.isBlank() -> "Please enter your USN."
                !email.contains("@") || !email.contains(".") ->
                    "Please enter a valid email address."
                else -> ""
            }

            if (error.isEmpty()) {
                onContinue(usn, email)
            }
        }

        Spacer(Modifier.height(15.dp))

        TextButton(onClick = onLogin) {
            Text("Already registered? Sign in", color = Cyan)
        }
    }
}

@Composable
fun OtpScreen(
    usn: String,
    email: String,
    onBack: () -> Unit
) {
    var otp by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(26.dp),
        verticalArrangement = Arrangement.Center
    ) {
        TextButton(onClick = onBack) {
            Text("← Back", color = Cyan)
        }

        Spacer(Modifier.height(35.dp))

        ScreenTitle(
            "Verify your email",
            "Enter the 6-digit verification code sent to your college email."
        )

        Spacer(Modifier.height(30.dp))

        Text("STUDENT USN", color = Muted, fontSize = 11.sp)
        Text(usn, color = White, fontWeight = FontWeight.Bold)

        Spacer(Modifier.height(18.dp))

        Text("EMAIL ADDRESS", color = Muted, fontSize = 11.sp)
        Text(email, color = Cyan)

        Spacer(Modifier.height(30.dp))

        OutlinedTextField(
            value = otp,
            onValueChange = {
                if (it.length <= 6 && it.all { char -> char.isDigit() }) {
                    otp = it
                    message = ""
                }
            },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("6-digit OTP") },
            singleLine = true,
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Number
            ),
            shape = RoundedCornerShape(14.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedTextColor = White,
                unfocusedTextColor = White,
                focusedBorderColor = Cyan,
                unfocusedBorderColor = Color(0xFF344966),
                focusedLabelColor = Cyan,
                unfocusedLabelColor = Muted
            )
        )

        Spacer(Modifier.height(22.dp))

        PrimaryButton("Verify OTP") {
            message = if (otp.length != 6) {
                "Please enter all 6 digits."
            } else {
                "OTP verification API is not connected yet."
            }
        }

        if (message.isNotEmpty()) {
            Spacer(Modifier.height(15.dp))
            Text(message, color = Cyan, fontSize = 13.sp)
        }

        Spacer(Modifier.height(20.dp))

        Text(
            "Email verification will be activated when the backend is connected.",
            color = Muted,
            fontSize = 12.sp,
            lineHeight = 19.sp
        )
    }
}

@Composable
fun ForgotScreen(onBack: () -> Unit) {
    var email by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(26.dp),
        verticalArrangement = Arrangement.Center
    ) {
        TextButton(onClick = onBack) {
            Text("← Back to login", color = Cyan)
        }

        ScreenTitle(
            "Reset password",
            "Enter your registered college email address."
        )

        Spacer(Modifier.height(25.dp))

        AppTextField(
            email,
            { email = it },
            "College Email"
        )

        Spacer(Modifier.height(20.dp))

        PrimaryButton("Send Reset Link") {
            message = if (email.contains("@") && email.contains(".")) {
                "Password reset service is not connected yet."
            } else {
                "Please enter a valid email."
            }
        }

        if (message.isNotEmpty()) {
            Spacer(Modifier.height(15.dp))
            Text(message, color = Cyan, fontSize = 13.sp)
        }
    }
}
