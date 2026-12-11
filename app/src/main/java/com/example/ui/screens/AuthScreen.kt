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
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Dialpad
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Email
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
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import java.security.SecureRandom
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.AppLanguage
import com.example.model.Strings
import com.example.model.StudentProfile
import kotlinx.coroutines.delay

private enum class ContactMethod {
    PHONE,
    GMAIL
}

private val GMAIL_REGEX = Regex("^[A-Za-z0-9._%+-]+@gmail\\.com$", RegexOption.IGNORE_CASE)

@Composable
fun AuthScreen(
    currentLanguage: AppLanguage,
    onToggleLanguage: () -> Unit,
    onAuthenticated: (StudentProfile) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedRole by remember { mutableStateOf("Student") }
    var fullName by remember { mutableStateOf("") }
    var selectedGrade by remember { mutableStateOf("") }
    var selectedTeacherSubject by remember { mutableStateOf("") }
    var rollOrEmployeeId by remember { mutableStateOf("") }
    var schoolName by remember { mutableStateOf("") }

    var contactMethod by remember { mutableStateOf(ContactMethod.PHONE) }
    var phoneNumber by remember { mutableStateOf("") }
    var gmailAddress by remember { mutableStateOf("") }

    // Validation display state
    var showValidationErrors by remember { mutableStateOf(false) }
    var formErrorBanner by remember { mutableStateOf<String?>(null) }

    // OTP verification state
    var isOtpSent by remember { mutableStateOf(false) }
    var simulatedOtpCode by remember { mutableStateOf("") }
    var otpTargetContact by remember { mutableStateOf("") }
    val issuedOtpsByContact = remember { mutableStateMapOf<String, String>() }
    var enteredOtp by remember { mutableStateOf("") }
    var otpError by remember { mutableStateOf<String?>(null) }
    var resendCountdown by remember { mutableIntStateOf(30) }

    val isTeacher = selectedRole == "Teacher"

    val isFullNameValid = fullName.trim().length >= 2
    val isGradeOrSubjectValid = if (isTeacher) selectedTeacherSubject.isNotEmpty() else selectedGrade.isNotEmpty()
    val isIdValid = rollOrEmployeeId.trim().isNotEmpty()
    val isSchoolValid = schoolName.trim().length >= 2
    val isPhoneValid = phoneNumber.length == 10 && phoneNumber.all { it.isDigit() }
    val isGmailValid = GMAIL_REGEX.matches(gmailAddress.trim())
    val isContactValid = if (contactMethod == ContactMethod.PHONE) isPhoneValid else isGmailValid

    val completedFieldsCount = listOf(
        isFullNameValid,
        isGradeOrSubjectValid,
        isIdValid,
        isSchoolValid,
        isContactValid
    ).count { it }
    val areAllDetailsValid = completedFieldsCount == 5

    fun resetOtpIfNeeded() {
        if (isOtpSent) {
            isOtpSent = false
            enteredOtp = ""
            otpError = null
        }
    }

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
    val teacherSubjects = listOf("All Science", "Physics", "Chemistry", "Biology")
    val secureRandom = remember { SecureRandom() }

    fun activeContactKey(): String = if (contactMethod == ContactMethod.PHONE) {
        "phone:$phoneNumber"
    } else {
        "gmail:${gmailAddress.trim().lowercase()}"
    }

    fun generateUniqueOtp(contactKey: String): String {
        val existingForOthers = issuedOtpsByContact
            .filterKeys { it != contactKey }
            .values
            .toSet()
        val previousForSame = issuedOtpsByContact[contactKey]
        var candidate: String
        do {
            candidate = (100000 + secureRandom.nextInt(900000)).toString()
        } while (candidate == previousForSame || candidate in existingForOthers)
        issuedOtpsByContact[contactKey] = candidate
        return candidate
    }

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
                            text = currentLanguage.next().shortLabel,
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
                    .size(64.dp)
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
                    modifier = Modifier.size(38.dp)
                )
            }

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = Strings.get("app_title", currentLanguage),
                fontSize = 21.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color(0xFFF1F5F9),
                textAlign = TextAlign.Center
            )

            Text(
                text = Strings.get("app_tagline", currentLanguage),
                fontSize = 12.sp,
                color = Color(0xFF94A3B8),
                textAlign = TextAlign.Center,
                modifier = Modifier.padding(top = 4.dp, bottom = 18.dp)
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
                        modifier = Modifier.padding(bottom = 10.dp)
                    )

                    // Required Details Progress Bar (0/5 to 5/5)
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "${Strings.get("fields_progress", currentLanguage)}: $completedFieldsCount / 5",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (areAllDetailsValid) Color(0xFF34D399) else Color(0xFFFBBF24),
                            modifier = Modifier.weight(1f)
                        )
                        if (areAllDetailsValid) {
                            Icon(
                                Icons.Default.CheckCircle,
                                contentDescription = null,
                                tint = Color(0xFF34D399),
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    LinearProgressIndicator(
                        progress = { completedFieldsCount / 5f },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(6.dp)
                            .clip(RoundedCornerShape(4.dp)),
                        color = if (areAllDetailsValid) Color(0xFF10B981) else Color(0xFF00E5FF),
                        trackColor = Color(0xFF1E293B)
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // Role Selector: Student / Teacher
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        listOf("Student", "Teacher").forEach { role ->
                            val isSel = selectedRole == role
                            FilterChip(
                                selected = isSel,
                                onClick = {
                                    selectedRole = role
                                    resetOtpIfNeeded()
                                    formErrorBanner = null
                                },
                                label = {
                                    Text(
                                        text = if (role == "Student") {
                                            Strings.get("role_student", currentLanguage)
                                        } else {
                                            Strings.get("role_teacher", currentLanguage)
                                        },
                                        fontSize = 12.sp,
                                        fontWeight = if (isSel) FontWeight.Bold else FontWeight.Normal
                                    )
                                },
                                leadingIcon = {
                                    Icon(
                                        imageVector = if (role == "Student") Icons.Default.Person else Icons.Default.Badge,
                                        contentDescription = null,
                                        modifier = Modifier.size(16.dp)
                                    )
                                },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = if (role == "Teacher") Color(0xFF4F46E5) else Color(0xFF007A87),
                                    selectedLabelColor = Color.White,
                                    selectedLeadingIconColor = Color.White
                                ),
                                modifier = Modifier
                                    .weight(1f)
                                    .testTag("role_chip_${role.lowercase()}")
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // 1. Full Name (Required)
                    OutlinedTextField(
                        value = fullName,
                        onValueChange = {
                            fullName = it
                            formErrorBanner = null
                            resetOtpIfNeeded()
                        },
                        label = { Text("${Strings.get("full_name", currentLanguage)} *") },
                        leadingIcon = { Icon(Icons.Default.Person, contentDescription = null, tint = Color(0xFF38BDF8)) },
                        isError = showValidationErrors && !isFullNameValid,
                        supportingText = if (showValidationErrors && !isFullNameValid) {
                            { Text(Strings.get("err_full_name", currentLanguage), color = Color(0xFFEF4444), fontSize = 11.sp) }
                        } else null,
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("full_name_input"),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color(0xFF00E5FF),
                            unfocusedBorderColor = Color(0xFF334155),
                            errorBorderColor = Color(0xFFEF4444),
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White
                        )
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    // 2. Grade (for Student) or Subject Specialty (for Teacher) — MUST be explicitly selected
                    Text(
                        text = if (isTeacher) {
                            "${Strings.get("subject_specialty", currentLanguage)} *"
                        } else {
                            "${Strings.get("grade_class", currentLanguage)} *"
                        },
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = if (showValidationErrors && !isGradeOrSubjectValid) Color(0xFFEF4444) else Color(0xFFCBD5E1),
                        modifier = Modifier.padding(bottom = 4.dp)
                    )

                    if (!isTeacher) {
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
                                        .border(
                                            1.dp,
                                            when {
                                                isSel -> Color(0xFF00E5FF)
                                                showValidationErrors && !isGradeOrSubjectValid -> Color(0xFFEF4444)
                                                else -> Color(0xFF334155)
                                            },
                                            RoundedCornerShape(8.dp)
                                        )
                                        .clickable {
                                            selectedGrade = g
                                            formErrorBanner = null
                                            resetOtpIfNeeded()
                                        }
                                        .padding(vertical = 8.dp)
                                        .testTag("grade_chip_${g.replace(" ", "_").lowercase()}"),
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
                    } else {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            teacherSubjects.forEach { subj ->
                                val isSel = selectedTeacherSubject == subj
                                Box(
                                    modifier = Modifier
                                        .weight(1f)
                                        .clip(RoundedCornerShape(8.dp))
                                        .background(if (isSel) Color(0xFF4F46E5) else Color(0xFF1E293B))
                                        .border(
                                            1.dp,
                                            when {
                                                isSel -> Color(0xFF818CF8)
                                                showValidationErrors && !isGradeOrSubjectValid -> Color(0xFFEF4444)
                                                else -> Color(0xFF334155)
                                            },
                                            RoundedCornerShape(8.dp)
                                        )
                                        .clickable {
                                            selectedTeacherSubject = subj
                                            formErrorBanner = null
                                            resetOtpIfNeeded()
                                        }
                                        .padding(vertical = 8.dp)
                                        .testTag("subject_chip_${subj.replace(" ", "_").lowercase()}"),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = subj.replace("All Science", "All"),
                                        fontSize = 10.sp,
                                        fontWeight = if (isSel) FontWeight.Bold else FontWeight.Normal,
                                        color = if (isSel) Color.White else Color(0xFF94A3B8)
                                    )
                                }
                            }
                        }
                    }

                    if (showValidationErrors && !isGradeOrSubjectValid) {
                        Text(
                            text = if (isTeacher) {
                                Strings.get("err_subject_specialty", currentLanguage)
                            } else {
                                Strings.get("err_grade_class", currentLanguage)
                            },
                            color = Color(0xFFEF4444),
                            fontSize = 11.sp,
                            modifier = Modifier.padding(top = 4.dp)
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // 3. Roll Number (Student) or Teacher / Employee ID (Teacher) (Required)
                    OutlinedTextField(
                        value = rollOrEmployeeId,
                        onValueChange = {
                            rollOrEmployeeId = it
                            formErrorBanner = null
                            resetOtpIfNeeded()
                        },
                        label = {
                            Text(
                                if (isTeacher) {
                                    "${Strings.get("teacher_id", currentLanguage)} *"
                                } else {
                                    "${Strings.get("roll_number", currentLanguage)} *"
                                }
                            )
                        },
                        leadingIcon = { Icon(Icons.Default.Dialpad, contentDescription = null, tint = Color(0xFF38BDF8)) },
                        isError = showValidationErrors && !isIdValid,
                        supportingText = if (showValidationErrors && !isIdValid) {
                            {
                                Text(
                                    if (isTeacher) Strings.get("err_teacher_id", currentLanguage)
                                    else Strings.get("err_roll_number", currentLanguage),
                                    color = Color(0xFFEF4444),
                                    fontSize = 11.sp
                                )
                            }
                        } else null,
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("roll_number_input"),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color(0xFF00E5FF),
                            unfocusedBorderColor = Color(0xFF334155),
                            errorBorderColor = Color(0xFFEF4444),
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White
                        )
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    // 4. School / Institute Name (Required)
                    OutlinedTextField(
                        value = schoolName,
                        onValueChange = {
                            schoolName = it
                            formErrorBanner = null
                            resetOtpIfNeeded()
                        },
                        label = { Text("${Strings.get("school_name", currentLanguage)} *") },
                        leadingIcon = { Icon(Icons.Default.School, contentDescription = null, tint = Color(0xFF38BDF8)) },
                        isError = showValidationErrors && !isSchoolValid,
                        supportingText = if (showValidationErrors && !isSchoolValid) {
                            { Text(Strings.get("err_school_name", currentLanguage), color = Color(0xFFEF4444), fontSize = 11.sp) }
                        } else null,
                        singleLine = true,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("school_name_input"),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color(0xFF00E5FF),
                            unfocusedBorderColor = Color(0xFF334155),
                            errorBorderColor = Color(0xFFEF4444),
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White
                        )
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // 5. Verification Contact Method Switcher: Phone Number OR Gmail
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "${Strings.get("verify_via", currentLanguage)} *",
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFF38BDF8),
                            modifier = Modifier.weight(1f)
                        )
                        if (isOtpSent) {
                            TextButton(
                                onClick = { resetOtpIfNeeded() },
                                modifier = Modifier.testTag("change_contact_btn")
                            ) {
                                Icon(Icons.Default.Edit, contentDescription = null, tint = Color(0xFFFBBF24), modifier = Modifier.size(14.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = Strings.get("change_contact", currentLanguage),
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFFFBBF24)
                                )
                            }
                        }
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        FilterChip(
                            selected = contactMethod == ContactMethod.PHONE,
                            onClick = {
                                contactMethod = ContactMethod.PHONE
                                resetOtpIfNeeded()
                                formErrorBanner = null
                            },
                            label = { Text(Strings.get("phone_number", currentLanguage), fontSize = 11.sp) },
                            leadingIcon = { Icon(Icons.Default.Phone, contentDescription = null, modifier = Modifier.size(15.dp)) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = Color(0xFF0284C7),
                                selectedLabelColor = Color.White,
                                selectedLeadingIconColor = Color.White
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("method_phone_chip")
                        )

                        FilterChip(
                            selected = contactMethod == ContactMethod.GMAIL,
                            onClick = {
                                contactMethod = ContactMethod.GMAIL
                                resetOtpIfNeeded()
                                formErrorBanner = null
                            },
                            label = { Text("Gmail", fontSize = 11.sp) },
                            leadingIcon = { Icon(Icons.Default.Email, contentDescription = null, modifier = Modifier.size(15.dp)) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = Color(0xFF0284C7),
                                selectedLabelColor = Color.White,
                                selectedLeadingIconColor = Color.White
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .testTag("method_gmail_chip")
                        )
                    }

                    Spacer(modifier = Modifier.height(6.dp))

                    // Contact Input (Phone or Gmail)
                    if (contactMethod == ContactMethod.PHONE) {
                        OutlinedTextField(
                            value = phoneNumber,
                            onValueChange = {
                                if (!isOtpSent && it.length <= 10) {
                                    phoneNumber = it.filter { ch -> ch.isDigit() }
                                    formErrorBanner = null
                                }
                            },
                            enabled = !isOtpSent,
                            label = { Text("${Strings.get("phone_hint", currentLanguage)} *") },
                            leadingIcon = {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    modifier = Modifier.padding(start = 10.dp)
                                ) {
                                    Text("+91", color = Color(0xFF38BDF8), fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                }
                            },
                            isError = showValidationErrors && !isPhoneValid,
                            supportingText = if (showValidationErrors && !isPhoneValid) {
                                { Text(Strings.get("err_phone_invalid", currentLanguage), color = Color(0xFFEF4444), fontSize = 11.sp) }
                            } else null,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Phone),
                            singleLine = true,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("phone_input"),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = Color(0xFF00E5FF),
                                unfocusedBorderColor = Color(0xFF334155),
                                errorBorderColor = Color(0xFFEF4444),
                                focusedTextColor = Color.White,
                                unfocusedTextColor = Color.White,
                                disabledTextColor = Color(0xFF94A3B8),
                                disabledBorderColor = Color(0xFF1E3A5F)
                            )
                        )
                    } else {
                        OutlinedTextField(
                            value = gmailAddress,
                            onValueChange = {
                                if (!isOtpSent) {
                                    gmailAddress = it.trim()
                                    formErrorBanner = null
                                }
                            },
                            enabled = !isOtpSent,
                            label = { Text("${Strings.get("gmail_address", currentLanguage)} *") },
                            placeholder = { Text(Strings.get("gmail_hint", currentLanguage), color = Color(0xFF64748B)) },
                            leadingIcon = { Icon(Icons.Default.Email, contentDescription = null, tint = Color(0xFF38BDF8)) },
                            isError = showValidationErrors && !isGmailValid,
                            supportingText = if (showValidationErrors && !isGmailValid) {
                                { Text(Strings.get("err_gmail_invalid", currentLanguage), color = Color(0xFFEF4444), fontSize = 11.sp) }
                            } else null,
                            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
                            singleLine = true,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("gmail_input"),
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = Color(0xFF00E5FF),
                                unfocusedBorderColor = Color(0xFF334155),
                                errorBorderColor = Color(0xFFEF4444),
                                focusedTextColor = Color.White,
                                unfocusedTextColor = Color.White,
                                disabledTextColor = Color(0xFF94A3B8),
                                disabledBorderColor = Color(0xFF1E3A5F)
                            )
                        )
                    }

                    // Global error banner if user tries to proceed with incomplete fields
                    if (formErrorBanner != null) {
                        Spacer(modifier = Modifier.height(6.dp))
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .background(Color(0xFF7F1D1D).copy(alpha = 0.4f), RoundedCornerShape(8.dp))
                                .border(1.dp, Color(0xFFEF4444), RoundedCornerShape(8.dp))
                                .padding(10.dp)
                        ) {
                            Text(
                                text = formErrorBanner!!,
                                color = Color(0xFFFECACA),
                                fontSize = 11.sp,
                                fontWeight = FontWeight.Medium
                            )
                        }
                    }

                    // Send OTP Button (ONLY proceeds when EVERY required field is filled & valid)
                    if (!isOtpSent) {
                        Spacer(modifier = Modifier.height(12.dp))
                        Button(
                            onClick = {
                                showValidationErrors = true
                                if (areAllDetailsValid) {
                                    formErrorBanner = null
                                    val contactKey = activeContactKey()
                                    otpTargetContact = contactKey
                                    simulatedOtpCode = generateUniqueOtp(contactKey)
                                    enteredOtp = ""
                                    otpError = null
                                    isOtpSent = true
                                } else {
                                    formErrorBanner = Strings.get("err_fill_all", currentLanguage)
                                }
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = if (areAllDetailsValid) Color(0xFF007A87) else Color(0xFF334155)
                            ),
                            shape = RoundedCornerShape(10.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("send_otp_btn")
                        ) {
                            Text(
                                text = if (contactMethod == ContactMethod.PHONE) {
                                    "${Strings.get("send_otp", currentLanguage)} (+91)"
                                } else {
                                    "${Strings.get("send_otp", currentLanguage)} (Gmail)"
                                },
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp,
                                color = Color.White
                            )
                        }

                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = Strings.get("fill_all_hint", currentLanguage),
                            fontSize = 10.sp,
                            color = Color(0xFF94A3B8),
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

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
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = Strings.get("otp_verification", currentLanguage),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 12.sp,
                                    color = Color(0xFF38BDF8),
                                    modifier = Modifier.weight(1f)
                                )
                                Text(
                                    text = if (contactMethod == ContactMethod.PHONE) "+91 $phoneNumber" else gmailAddress,
                                    fontSize = 10.sp,
                                    color = Color(0xFF94A3B8)
                                )
                            }

                            // Verification Code Display Banner (Offline OTP Delivery)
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
                                    Text(
                                        text = if (contactMethod == ContactMethod.PHONE) {
                                            "SMS ${Strings.get("simulated_otp", currentLanguage)}:"
                                        } else {
                                            "Gmail ${Strings.get("simulated_otp", currentLanguage)}:"
                                        },
                                        fontSize = 10.sp,
                                        color = Color(0xFF94A3B8)
                                    )
                                    Text(
                                        text = simulatedOtpCode,
                                        fontFamily = FontFamily.Monospace,
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 15.sp,
                                        color = Color(0xFFFBBF24)
                                    )
                                }
                                OutlinedButton(
                                    onClick = {
                                        enteredOtp = simulatedOtpCode
                                        otpError = null
                                    },
                                    shape = RoundedCornerShape(6.dp),
                                    modifier = Modifier.testTag("autofill_otp_btn")
                                ) {
                                    Text(Strings.get("autofill_otp", currentLanguage), fontSize = 10.sp)
                                }
                            }

                            // OTP Input Field
                            OutlinedTextField(
                                value = enteredOtp,
                                onValueChange = {
                                    if (it.length <= 6) enteredOtp = it.filter { ch -> ch.isDigit() }
                                    otpError = null
                                },
                                label = { Text("${Strings.get("enter_otp", currentLanguage)} *") },
                                leadingIcon = { Icon(Icons.Default.Lock, contentDescription = null, tint = Color(0xFF38BDF8)) },
                                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                                isError = otpError != null,
                                singleLine = true,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("otp_input"),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = Color(0xFF00E5FF),
                                    unfocusedBorderColor = Color(0xFF334155),
                                    errorBorderColor = Color(0xFFEF4444),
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

                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.End
                            ) {
                                TextButton(
                                    onClick = {
                                        val contactKey = activeContactKey()
                                        otpTargetContact = contactKey
                                        simulatedOtpCode = generateUniqueOtp(contactKey)
                                        resendCountdown = 30
                                        enteredOtp = ""
                                        otpError = null
                                    },
                                    enabled = resendCountdown == 0,
                                    modifier = Modifier.testTag("resend_otp_btn")
                                ) {
                                    Text(
                                        text = if (resendCountdown > 0) {
                                            "${Strings.get("resend_otp", currentLanguage)} (${resendCountdown}s)"
                                        } else {
                                            Strings.get("resend_otp", currentLanguage)
                                        },
                                        fontSize = 11.sp,
                                        color = if (resendCountdown == 0) Color(0xFF38BDF8) else Color(0xFF64748B)
                                    )
                                }
                            }

                            // Verify & Login Button (Strictly disabled & blocked unless ALL 5 details + exact 6-digit OTP match)
                            val canSubmitLogin = areAllDetailsValid && enteredOtp.length == 6
                            Button(
                                onClick = {
                                    showValidationErrors = true
                                    if (!areAllDetailsValid) {
                                        formErrorBanner = Strings.get("err_fill_all", currentLanguage)
                                        resetOtpIfNeeded()
                                        return@Button
                                    }
                                    if (enteredOtp.isNotEmpty() &&
                                        enteredOtp == simulatedOtpCode &&
                                        otpTargetContact == activeContactKey()
                                    ) {
                                        val profile = StudentProfile(
                                            fullName = fullName.trim(),
                                            gradeClass = if (isTeacher) selectedTeacherSubject else selectedGrade,
                                            rollNumber = rollOrEmployeeId.trim(),
                                            schoolName = schoolName.trim(),
                                            role = selectedRole,
                                            phoneNumber = if (contactMethod == ContactMethod.PHONE) phoneNumber.trim() else "",
                                            email = if (contactMethod == ContactMethod.GMAIL) gmailAddress.trim() else "",
                                            isVerified = true
                                        )
                                        onAuthenticated(profile)
                                    } else {
                                        otpError = Strings.get("err_otp_invalid", currentLanguage)
                                    }
                                },
                                enabled = canSubmitLogin,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(48.dp)
                                    .testTag("verify_enter_btn"),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color(0xFF007A87),
                                    disabledContainerColor = Color(0xFF334155)
                                ),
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
