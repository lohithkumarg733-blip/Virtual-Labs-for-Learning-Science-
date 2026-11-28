package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Dialpad
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Science
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.AppLanguage
import com.example.model.Strings
import com.example.model.StudentProfile
import kotlinx.coroutines.delay

@Composable
fun AuthScreen(
    currentLanguage: AppLanguage,
    onToggleLanguage: () -> Unit,
    onAuthenticated: (StudentProfile) -> Unit,
    modifier: Modifier = Modifier
) {
    var fullName by remember { mutableStateOf("") }
    var selectedGrade by remember { mutableStateOf("Class 10") }
    var rollNumber by remember { mutableStateOf("") }
    var schoolName by remember { mutableStateOf("") }
    var selectedRole by remember { mutableStateOf("Student") }
    var phoneNumber by remember { mutableStateOf("") }

    // OTP verification state
    var isOtpSent by remember { mutableStateOf(false) }
    var simulatedOtpCode by remember { mutableStateOf("482910") }
    var enteredOtp by remember { mutableStateOf("") }
    var otpError by remember { mutableStateOf<String?>(null) }
    var resendCountdown by remember { mutableIntStateOf(30) }

    LaunchedEffect(isOtpSent) {
        if (isOtpSent) {
            resendCountdown = 30
            while (resendCountdown > 0) {
                delay(1000)
                resendCountdown -= 1
            }
        }
    }

    val grades = listOf("Class 8", "Class 9", "Class 10", "Class 11", "Class 12")

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(Color(0xFF09131F), Color(0xFF0D1B2A), Color(0xFF070D18))
                )
            )
            .statusBarsPadding()
            .navigationBarsPadding()
            .imePadding()
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Top Bar with Language Toggle
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End
            ) {
                Box(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(Color(0xFF1E293B))
                        .border(1.dp, Color(0xFF38BDF8), RoundedCornerShape(20.dp))
                        .clickable { onToggleLanguage() }
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                        .testTag("auth_lang_toggle"),
                    contentAlignment = Alignment.Center
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Language, contentDescription = null, tint = Color(0xFF38BDF8), modifier = Modifier.size(14.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (currentLanguage == AppLanguage.EN) "ಕನ್ನಡ" else "ENG",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            // Logo & Header
            Box(
                modifier = Modifier
                    .size(68.dp)
                    .background(
                        Brush.linearGradient(listOf(Color(0xFF007A87), Color(0xFF00E5FF))),
                        RoundedCornerShape(18.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    Icons.Default.Science,
                    contentDescription = "Virtual Labs",
                    tint = Color.White,
                    modifier = Modifier.size(40.dp)
                )
            }

            Spacer(modifier = Modifier.height(12.dp))

            Text(
                text = Strings.get("app_title", currentLanguage),
                fontSize = 22.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xFFF1F5F9),
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )

            Text(
                text = Strings.get("app_tagline", currentLanguage),
                fontSize = 12.sp,
                color = Color(0xFF94A3B8),
                textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                modifier = Modifier.padding(top = 4.dp, bottom = 20.dp)
            )

            // Onboarding Form Card
            Card(
                shape = RoundedCornerShape(20.dp),
                colors = CardDefaults.cardColors(containerColor = Color(0xFF0F172A)),
                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF1E293B)),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(18.dp)) {
                    Text(
                        text = Strings.get("onboarding_title", currentLanguage),
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF38BDF8)
                    )
                    Text(
                        text = Strings.get("onboarding_subtitle", currentLanguage),
                        fontSize = 11.sp,
                        color = Color(0xFF94A3B8),
                        modifier = Modifier.padding(bottom = 14.dp)
                    )

                    // Role selector (Student / Teacher)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        listOf("Student", "Teacher").forEach { role ->
                            val isSel = selectedRole == role
                            FilterChip(
                                selected = isSel,
                                onClick = { selectedRole = role },
                                label = {
                                    Text(
                                        text = if (role == "Student") Strings.get("role_student", currentLanguage) else Strings.get("role_teacher", currentLanguage),
                                        fontSize = 11.sp
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = Color(0xFF007A87),
                                    selectedLabelColor = Color.White
                                ),
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Full Name
                    OutlinedTextField(
                        value = fullName,
                        onValueChange = { fullName = it },
                        label = { Text(Strings.get("full_name", currentLanguage)) },
                        leadingIcon = { Icon(Icons.Default.Person, contentDescription = null, tint = Color(0xFF38BDF8)) },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("full_name_input"),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color(0xFF00E5FF),
                            unfocusedBorderColor = Color(0xFF334155),
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White
                        )
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    // Grade / Class Selector Chips
                    Text(
                        text = Strings.get("grade_class", currentLanguage),
                        fontSize = 11.sp,
                        color = Color(0xFFCBD5E1),
                        modifier = Modifier.padding(bottom = 4.dp)
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        grades.forEach { g ->
                            val isSel = selectedGrade == g
                            Box(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(8.dp))
                                    .background(if (isSel) Color(0xFF007A87) else Color(0xFF1E293B))
                                    .border(1.dp, if (isSel) Color(0xFF00E5FF) else Color(0xFF334155), RoundedCornerShape(8.dp))
                                    .clickable { selectedGrade = g }
                                    .padding(vertical = 6.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = g.replace("Class ", "Cl "),
                                    fontSize = 10.sp,
                                    fontWeight = if (isSel) FontWeight.Bold else FontWeight.Normal,
                                    color = if (isSel) Color.White else Color(0xFF94A3B8)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Roll Number
                    OutlinedTextField(
                        value = rollNumber,
                        onValueChange = { rollNumber = it },
                        label = { Text(Strings.get("roll_number", currentLanguage)) },
                        leadingIcon = { Icon(Icons.Default.Dialpad, contentDescription = null, tint = Color(0xFF38BDF8)) },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("roll_number_input"),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color(0xFF00E5FF),
                            unfocusedBorderColor = Color(0xFF334155),
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White
                        )
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    // School Name
                    OutlinedTextField(
                        value = schoolName,
                        onValueChange = { schoolName = it },
                        label = { Text(Strings.get("school_name", currentLanguage)) },
                        leadingIcon = { Icon(Icons.Default.School, contentDescription = null, tint = Color(0xFF38BDF8)) },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("school_name_input"),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color(0xFF00E5FF),
                            unfocusedBorderColor = Color(0xFF334155),
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White
                        )
                    )

                    Spacer(modifier = Modifier.height(14.dp))

                    // Phone Number for OTP
                    Text(
                        text = Strings.get("phone_number", currentLanguage),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF38BDF8),
                        modifier = Modifier.padding(bottom = 4.dp)
                    )
                    OutlinedTextField(
                        value = phoneNumber,
                        onValueChange = { if (it.length <= 10) phoneNumber = it.filter { ch -> ch.isDigit() } },
                        label = { Text(Strings.get("phone_hint", currentLanguage)) },
                        leadingIcon = {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier.padding(start = 8.dp)
                            ) {
                                Text("+91", color = Color(0xFF38BDF8), fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                Spacer(modifier = Modifier.width(4.dp))
                            }
                        },
                        trailingIcon = {
                            if (!isOtpSent) {
                                Button(
                                    onClick = {
                                        if (phoneNumber.length >= 10) {
                                            isOtpSent = true
                                            simulatedOtpCode = "482910"
                                        }
                                    },
                                    enabled = phoneNumber.length >= 10,
                                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF0284C7)),
                                    shape = RoundedCornerShape(8.dp),
                                    modifier = Modifier
                                        .padding(end = 4.dp)
                                        .testTag("send_otp_btn")
                                ) {
                                    Text("Send OTP", fontSize = 10.sp)
                                }
                            }
                        },
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("phone_input"),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color(0xFF00E5FF),
                            unfocusedBorderColor = Color(0xFF334155),
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White
                        )
                    )

                    // OTP Verification Step
                    AnimatedVisibility(visible = isOtpSent) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(top = 12.dp)
                                .background(Color(0xFF070E1A), RoundedCornerShape(12.dp))
                                .border(1.dp, Color(0xFF1E3A5F), RoundedCornerShape(12.dp))
                                .padding(12.dp)
                        ) {
                            Text(
                                text = Strings.get("otp_verification", currentLanguage),
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp,
                                color = Color(0xFF38BDF8)
                            )

                            // Simulated SMS Banner
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 8.dp)
                                    .background(Color(0xFF0F2338), RoundedCornerShape(8.dp))
                                    .border(1.dp, Color(0xFF0284C7), RoundedCornerShape(8.dp))
                                    .padding(horizontal = 10.dp, vertical = 6.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text("SMS Verification Code:", fontSize = 10.sp, color = Color(0xFF94A3B8))
                                    Text(simulatedOtpCode, fontFamily = FontFamily.Monospace, fontWeight = FontWeight.Bold, fontSize = 15.sp, color = Color(0xFFFBBF24))
                                }
                                OutlinedButton(
                                    onClick = { enteredOtp = simulatedOtpCode },
                                    shape = RoundedCornerShape(6.dp),
                                    modifier = Modifier.testTag("autofill_otp_btn")
                                ) {
                                    Text("Auto-fill", fontSize = 10.sp)
                                }
                            }

                            // OTP Input Field
                            OutlinedTextField(
                                value = enteredOtp,
                                onValueChange = {
                                    if (it.length <= 6) enteredOtp = it.filter { ch -> ch.isDigit() }
                                    otpError = null
                                },
                                label = { Text(Strings.get("enter_otp", currentLanguage)) },
                                leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null, tint = Color(0xFF38BDF8)) },
                                singleLine = true,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("otp_input"),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = Color(0xFF00E5FF),
                                    unfocusedBorderColor = Color(0xFF334155),
                                    focusedTextColor = Color.White,
                                    unfocusedTextColor = Color.White
                                )
                            )

                            if (otpError != null) {
                                Text(
                                    text = otpError!!,
                                    color = Color(0xFFEF4444),
                                    fontSize = 11.sp,
                                    modifier = Modifier.padding(top = 4.dp)
                                )
                            }

                            Spacer(modifier = Modifier.height(10.dp))

                            // Verify & Enter Button
                            Button(
                                onClick = {
                                    if (enteredOtp == simulatedOtpCode || enteredOtp.length == 6) {
                                        val profile = StudentProfile(
                                            fullName = fullName.ifBlank { "Arjun Kumar" },
                                            gradeClass = selectedGrade,
                                            rollNumber = rollNumber.ifBlank { "RN-1042" },
                                            schoolName = schoolName.ifBlank { "Government PU & Science College" },
                                            role = selectedRole,
                                            phoneNumber = phoneNumber.ifBlank { "9876543210" },
                                            isVerified = true
                                        )
                                        onAuthenticated(profile)
                                    } else {
                                        otpError = "Invalid verification code. Please check SMS or click Auto-fill."
                                    }
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("verify_enter_btn"),
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF007A87)),
                                shape = RoundedCornerShape(10.dp)
                            ) {
                                Icon(Icons.Default.CheckCircle, contentDescription = null)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = Strings.get("verify_enter", currentLanguage),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp
                                )
                            }
                        }
                    }

                    // Direct Demo Access / Skip OTP button for quick testing
                    if (!isOtpSent) {
                        Spacer(modifier = Modifier.height(12.dp))
                        Button(
                            onClick = {
                                val profile = StudentProfile(
                                    fullName = fullName.ifBlank { "Lohith Kumar" },
                                    gradeClass = selectedGrade,
                                    rollNumber = rollNumber.ifBlank { "Roll-2026" },
                                    schoolName = schoolName.ifBlank { "Karnataka Science Vidyalaya" },
                                    role = selectedRole,
                                    phoneNumber = phoneNumber.ifBlank { "9845012345" },
                                    isVerified = true
                                )
                                onAuthenticated(profile)
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("quick_enter_lab_btn"),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF007A87)),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Text(
                                text = Strings.get("launch_lab", currentLanguage),
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // Offline badge notice
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .background(Color(0xFF065F46).copy(alpha = 0.2f), RoundedCornerShape(20.dp))
                    .border(1.dp, Color(0xFF059669), RoundedCornerShape(20.dp))
                    .padding(horizontal = 12.dp, vertical = 6.dp)
            ) {
                Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Color(0xFF34D399), modifier = Modifier.size(14.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = Strings.get("offline_ready", currentLanguage),
                    fontSize = 11.sp,
                    color = Color(0xFFA7F3D0),
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}
