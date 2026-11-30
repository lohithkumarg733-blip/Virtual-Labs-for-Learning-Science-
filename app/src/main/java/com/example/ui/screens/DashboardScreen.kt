package com.example.ui.screens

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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.Biotech
import androidx.compose.material.icons.filled.Bolt
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.ElectricBolt
import androidx.compose.material.icons.filled.Feedback
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Science
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material.icons.filled.TaskAlt
import androidx.compose.material3.OutlinedButton
import com.example.model.AppLanguage
import com.example.model.Experiment
import com.example.model.FeedbackTicket
import com.example.model.Strings
import com.example.model.StudentProfile
import com.example.model.Subject
import com.example.ui.components.TopLabBar

@Composable
fun DashboardScreen(
    currentLanguage: AppLanguage,
    studentProfile: StudentProfile,
    experiments: List<Experiment>,
    feedbackTickets: List<FeedbackTicket>,
    unreadNotificationCount: Int,
    onToggleLanguage: () -> Unit,
    onOpenNotifications: () -> Unit,
    onOpenProfile: () -> Unit,
    onOpenFeedback: () -> Unit,
    onPostAnnouncement: (title: String, body: String) -> Unit,
    onResolveTicket: (ticketId: String) -> Unit,
    onSelectExperiment: (Experiment) -> Unit,
    modifier: Modifier = Modifier
) {
    var searchQuery by remember { mutableStateOf("") }
    var selectedSubjectFilter by remember { mutableStateOf<Subject?>(null) }
    var selectedDifficultyFilter by remember { mutableStateOf<String?>(null) }
    var announcementTitle by remember { mutableStateOf("") }
    var announcementBody by remember { mutableStateOf("") }
    var announcementPostedBanner by remember { mutableStateOf(false) }

    val isTeacher = studentProfile.role.equals("Teacher", ignoreCase = true)

    // Filtered experiment list
    val filteredExperiments = experiments.filter { exp ->
        val matchesSubject = selectedSubjectFilter == null || exp.subject == selectedSubjectFilter
        val matchesDifficulty = selectedDifficultyFilter == null || exp.difficulty.equals(selectedDifficultyFilter, ignoreCase = true)
        val query = searchQuery.trim().lowercase()
        val matchesSearch = query.isEmpty() ||
                exp.titleEn.lowercase().contains(query) ||
                exp.titleKn.lowercase().contains(query) ||
                exp.aimEn.lowercase().contains(query) ||
                exp.aimKn.lowercase().contains(query) ||
                exp.subject.titleEn.lowercase().contains(query)

        matchesSubject && matchesDifficulty && matchesSearch
    }

    Scaffold(
        topBar = {
            TopLabBar(
                currentLanguage = currentLanguage,
                onToggleLanguage = onToggleLanguage,
                unreadNotificationCount = unreadNotificationCount,
                onOpenNotifications = onOpenNotifications,
                studentProfile = studentProfile,
                onOpenProfile = onOpenProfile
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = onOpenFeedback,
                containerColor = Color(0xFF007A87),
                contentColor = Color.White,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .navigationBarsPadding()
                    .testTag("fab_feedback_btn")
            ) {
                Icon(Icons.Default.Feedback, contentDescription = "Feedback")
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = Strings.get("feedback_fab", currentLanguage),
                    fontWeight = FontWeight.Bold,
                    fontSize = 12.sp
                )
            }
        },
        containerColor = Color(0xFF09131F),
        modifier = modifier
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Item 1: Greeting & Academic Badge
            item {
                Spacer(modifier = Modifier.height(4.dp))
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF0F172A)),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF1E293B)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = "${Strings.get("welcome_back", currentLanguage)}, ${studentProfile.fullName}!",
                                    fontSize = 17.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color(0xFFF8FAFC)
                                )
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = studentProfile.schoolName,
                                    fontSize = 11.sp,
                                    color = Color(0xFF94A3B8)
                                )
                            }
                            Box(
                                modifier = Modifier
                                    .background(Color(0xFF065F46).copy(alpha = 0.25f), RoundedCornerShape(20.dp))
                                    .border(1.dp, Color(0xFF10B981), RoundedCornerShape(20.dp))
                                    .padding(horizontal = 8.dp, vertical = 4.dp)
                            ) {
                                Text(
                                    text = "OFFLINE ACTIVE",
                                    fontSize = 9.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = Color(0xFF34D399)
                                )
                            }
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        // Chips: Grade/Subject, Roll/Teacher ID, Role, Contact + Logout
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Box(
                                modifier = Modifier
                                    .background(Color(0xFF1E293B), RoundedCornerShape(6.dp))
                                    .padding(horizontal = 8.dp, vertical = 3.dp)
                            ) {
                                Text(studentProfile.gradeClass, fontSize = 10.sp, color = Color(0xFF38BDF8), fontWeight = FontWeight.Bold)
                            }
                            Box(
                                modifier = Modifier
                                    .background(Color(0xFF1E293B), RoundedCornerShape(6.dp))
                                    .padding(horizontal = 8.dp, vertical = 3.dp)
                            ) {
                                Text(
                                    text = if (isTeacher) "ID: ${studentProfile.rollNumber}" else "Roll: ${studentProfile.rollNumber}",
                                    fontSize = 10.sp,
                                    color = Color(0xFFCBD5E1)
                                )
                            }
                            Box(
                                modifier = Modifier
                                    .background(
                                        if (isTeacher) Color(0xFF4F46E5).copy(alpha = 0.35f) else Color(0xFF1E293B),
                                        RoundedCornerShape(6.dp)
                                    )
                                    .padding(horizontal = 8.dp, vertical = 3.dp)
                            ) {
                                Text(
                                    text = studentProfile.role,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = if (isTeacher) Color(0xFFA5B4FC) else Color(0xFFFBBF24)
                                )
                            }
                            Spacer(modifier = Modifier.weight(1f))
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                modifier = Modifier
                                    .clip(RoundedCornerShape(6.dp))
                                    .background(Color(0xFF7F1D1D).copy(alpha = 0.35f))
                                    .border(1.dp, Color(0xFFEF4444).copy(alpha = 0.6f), RoundedCornerShape(6.dp))
                                    .clickable { onOpenProfile() }
                                    .padding(horizontal = 8.dp, vertical = 4.dp)
                                    .testTag("dashboard_logout_btn")
                            ) {
                                Icon(Icons.Default.Logout, contentDescription = "Logout", tint = Color(0xFFFECACA), modifier = Modifier.size(12.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(Strings.get("logout", currentLanguage), fontSize = 10.sp, color = Color(0xFFFECACA), fontWeight = FontWeight.Bold)
                            }
                        }

                        val verifiedContact = studentProfile.email.ifBlank {
                            if (studentProfile.phoneNumber.isNotBlank()) "+91 ${studentProfile.phoneNumber}" else ""
                        }
                        if (verifiedContact.isNotBlank()) {
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = "Verified: $verifiedContact",
                                fontSize = 10.sp,
                                color = Color(0xFF64748B)
                            )
                        }
                    }
                }
            }

            // Teacher Control Panel (visible only when logged in as Teacher)
            if (isTeacher) {
                item {
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFF131B36)),
                        border = androidx.compose.foundation.BorderStroke(1.5.dp, Color(0xFF4F46E5)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("teacher_control_panel")
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Campaign, contentDescription = null, tint = Color(0xFFA5B4FC), modifier = Modifier.size(20.dp))
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = Strings.get("teacher_panel", currentLanguage),
                                    fontSize = 15.sp,
                                    fontWeight = FontWeight.ExtraBold,
                                    color = Color(0xFFE0E7FF)
                                )
                            }

                            Spacer(modifier = Modifier.height(10.dp))

                            // Publish Lab Announcement Form
                            Text(
                                text = Strings.get("post_announcement", currentLanguage),
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFA5B4FC)
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            OutlinedTextField(
                                value = announcementTitle,
                                onValueChange = {
                                    announcementTitle = it
                                    announcementPostedBanner = false
                                },
                                label = { Text("Announcement Title", fontSize = 11.sp) },
                                singleLine = true,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("teacher_announcement_title"),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = Color(0xFF818CF8),
                                    unfocusedBorderColor = Color(0xFF334155),
                                    focusedTextColor = Color.White,
                                    unfocusedTextColor = Color.White
                                )
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            OutlinedTextField(
                                value = announcementBody,
                                onValueChange = {
                                    announcementBody = it
                                    announcementPostedBanner = false
                                },
                                label = { Text("Instructions or Practical Schedule", fontSize = 11.sp) },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("teacher_announcement_body"),
                                colors = OutlinedTextFieldDefaults.colors(
                                    focusedBorderColor = Color(0xFF818CF8),
                                    unfocusedBorderColor = Color(0xFF334155),
                                    focusedTextColor = Color.White,
                                    unfocusedTextColor = Color.White
                                )
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Button(
                                onClick = {
                                    if (announcementTitle.isNotBlank() && announcementBody.isNotBlank()) {
                                        onPostAnnouncement(announcementTitle, announcementBody)
                                        announcementTitle = ""
                                        announcementBody = ""
                                        announcementPostedBanner = true
                                    }
                                },
                                enabled = announcementTitle.isNotBlank() && announcementBody.isNotBlank(),
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF4F46E5)),
                                shape = RoundedCornerShape(10.dp),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("teacher_post_announcement_btn")
                            ) {
                                Text(Strings.get("post_announcement", currentLanguage), fontWeight = FontWeight.Bold, fontSize = 12.sp)
                            }

                            if (announcementPostedBanner) {
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "Announcement published to Notification Center!",
                                    fontSize = 11.sp,
                                    color = Color(0xFF34D399),
                                    fontWeight = FontWeight.Bold
                                )
                            }

                            Spacer(modifier = Modifier.height(14.dp))

                            // Student Feedback & Issue Queue for Teachers
                            Text(
                                text = "${Strings.get("student_issues", currentLanguage)} (${feedbackTickets.size})",
                                fontSize = 12.sp,
                                fontWeight = FontWeight.Bold,
                                color = Color(0xFFA5B4FC)
                            )
                            Spacer(modifier = Modifier.height(6.dp))

                            if (feedbackTickets.isEmpty()) {
                                Text(
                                    text = "No pending student issues reported yet.",
                                    fontSize = 11.sp,
                                    color = Color(0xFF94A3B8)
                                )
                            } else {
                                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                    feedbackTickets.take(5).forEach { ticket ->
                                        val isResolved = ticket.status.equals("Resolved", ignoreCase = true)
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .background(Color(0xFF0F172A), RoundedCornerShape(10.dp))
                                                .border(1.dp, Color(0xFF1E293B), RoundedCornerShape(10.dp))
                                                .padding(10.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Column(modifier = Modifier.weight(1f)) {
                                                Text(
                                                    text = "${ticket.id} • ${ticket.category} (${ticket.severity})",
                                                    fontSize = 11.sp,
                                                    fontWeight = FontWeight.Bold,
                                                    color = Color(0xFFFBBF24)
                                                )
                                                Text(
                                                    text = ticket.description,
                                                    fontSize = 11.sp,
                                                    color = Color(0xFFCBD5E1),
                                                    maxLines = 2
                                                )
                                            }
                                            Spacer(modifier = Modifier.width(8.dp))
                                            if (isResolved) {
                                                Icon(
                                                    Icons.Default.TaskAlt,
                                                    contentDescription = "Resolved",
                                                    tint = Color(0xFF34D399),
                                                    modifier = Modifier.size(20.dp)
                                                )
                                            } else {
                                                OutlinedButton(
                                                    onClick = { onResolveTicket(ticket.id) },
                                                    shape = RoundedCornerShape(8.dp),
                                                    modifier = Modifier.testTag("resolve_ticket_${ticket.id}")
                                                ) {
                                                    Text("Resolve", fontSize = 10.sp)
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Item 2: Subject Cards Grid (Physics, Chemistry, Biology)
            item {
                Text(
                    text = if (currentLanguage == AppLanguage.KN) "ವಿಷಯ ವಿಭಾಗಗಳು (Subject Categories)" else "Subject Categories",
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFFE2E8F0)
                )
                Spacer(modifier = Modifier.height(8.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    val subjectMeta = listOf(
                        Triple(Subject.PHYSICS, Color(0xFF4F46E5), Icons.Default.ElectricBolt),
                        Triple(Subject.CHEMISTRY, Color(0xFFF97316), Icons.Default.Science),
                        Triple(Subject.BIOLOGY, Color(0xFF10B981), Icons.Default.Biotech)
                    )

                    subjectMeta.forEach { (sub, color, icon) ->
                        val count = experiments.count { it.subject == sub }
                        val isSelected = selectedSubjectFilter == sub

                        Card(
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = if (isSelected) color.copy(alpha = 0.25f) else Color(0xFF0F172A)
                            ),
                            border = androidx.compose.foundation.BorderStroke(
                                1.5.dp,
                                if (isSelected) color else Color(0xFF1E293B)
                            ),
                            modifier = Modifier
                                .weight(1f)
                                .clickable {
                                    selectedSubjectFilter = if (isSelected) null else sub
                                }
                                .testTag("subject_card_${sub.id}")
                        ) {
                            Column(modifier = Modifier.padding(10.dp)) {
                                Box(
                                    modifier = Modifier
                                        .size(32.dp)
                                        .background(color.copy(alpha = 0.2f), RoundedCornerShape(8.dp)),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(icon, contentDescription = null, tint = color, modifier = Modifier.size(20.dp))
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = if (currentLanguage == AppLanguage.KN) sub.titleKn else sub.titleEn,
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 12.sp,
                                    color = Color.White
                                )
                                Text(
                                    text = "$count ${Strings.get("experiments_count", currentLanguage)}",
                                    fontSize = 10.sp,
                                    color = Color(0xFF94A3B8)
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.AccessTime, contentDescription = null, tint = Color(0xFF64748B), modifier = Modifier.size(10.dp))
                                    Spacer(modifier = Modifier.width(3.dp))
                                    Text("15-25 min", fontSize = 9.sp, color = Color(0xFF64748B))
                                }
                            }
                        }
                    }
                }
            }

            // Item 3: Real-Time Search & Filter Bar
            item {
                Column(modifier = Modifier.fillMaxWidth()) {
                    OutlinedTextField(
                        value = searchQuery,
                        onValueChange = { searchQuery = it },
                        placeholder = { Text(Strings.get("search_hint", currentLanguage), fontSize = 11.sp, color = Color(0xFF64748B)) },
                        leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = Color(0xFF38BDF8)) },
                        trailingIcon = {
                            if (searchQuery.isNotEmpty()) {
                                IconButton(onClick = { searchQuery = "" }) {
                                    Icon(Icons.Default.Clear, contentDescription = "Clear", tint = Color(0xFF94A3B8))
                                }
                            }
                        },
                        singleLine = true,
                        shape = RoundedCornerShape(12.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("experiment_search_bar"),
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = Color(0xFF00E5FF),
                            unfocusedBorderColor = Color(0xFF1E293B),
                            focusedContainerColor = Color(0xFF0F172A),
                            unfocusedContainerColor = Color(0xFF0F172A),
                            focusedTextColor = Color.White,
                            unfocusedTextColor = Color.White
                        )
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    // Filter chips row
                    LazyRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        item {
                            FilterChip(
                                selected = selectedSubjectFilter == null && selectedDifficultyFilter == null,
                                onClick = {
                                    selectedSubjectFilter = null
                                    selectedDifficultyFilter = null
                                },
                                label = { Text(Strings.get("filter_all", currentLanguage), fontSize = 11.sp) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = Color(0xFF007A87),
                                    selectedLabelColor = Color.White
                                )
                            )
                        }

                        items(listOf("Easy", "Medium", "Advanced")) { diff ->
                            val isSel = selectedDifficultyFilter == diff
                            FilterChip(
                                selected = isSel,
                                onClick = {
                                    selectedDifficultyFilter = if (isSel) null else diff
                                },
                                label = { Text(diff, fontSize = 11.sp) },
                                colors = FilterChipDefaults.filterChipColors(
                                    selectedContainerColor = Color(0xFF007A87),
                                    selectedLabelColor = Color.White
                                )
                            )
                        }
                    }
                }
            }

            // Item 4: Header for filtered list
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (currentLanguage == AppLanguage.KN) "ಲಭ್ಯವಿರುವ ಪ್ರಯೋಗಗಳು (${filteredExperiments.size})" else "Experiment Modules (${filteredExperiments.size})",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFFE2E8F0),
                        modifier = Modifier.weight(1f)
                    )
                }
            }

            // Items: Experiment Module Cards
            items(filteredExperiments) { exp ->
                val title = if (currentLanguage == AppLanguage.KN) exp.titleKn else exp.titleEn
                val aim = if (currentLanguage == AppLanguage.KN) exp.aimKn else exp.aimEn
                val syllabus = if (currentLanguage == AppLanguage.KN) exp.syllabusKn else exp.syllabusEn

                val subColor = when (exp.subject) {
                    Subject.PHYSICS -> Color(0xFF4F46E5)
                    Subject.CHEMISTRY -> Color(0xFFF97316)
                    Subject.BIOLOGY -> Color(0xFF10B981)
                }

                Card(
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = Color(0xFF0F172A)),
                    border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF1E293B)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .clickable { onSelectExperiment(exp) }
                        .testTag("exp_card_${exp.id}")
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        // Header tags
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Box(
                                modifier = Modifier
                                    .background(subColor.copy(alpha = 0.2f), RoundedCornerShape(6.dp))
                                    .padding(horizontal = 8.dp, vertical = 3.dp)
                            ) {
                                Text(
                                    text = if (currentLanguage == AppLanguage.KN) exp.subject.titleKn else exp.subject.titleEn,
                                    fontSize = 10.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = subColor
                                )
                            }
                            Spacer(modifier = Modifier.width(6.dp))
                            Box(
                                modifier = Modifier
                                    .background(Color(0xFF1E293B), RoundedCornerShape(6.dp))
                                    .padding(horizontal = 8.dp, vertical = 3.dp)
                            ) {
                                Text(exp.difficulty, fontSize = 10.sp, color = Color(0xFFFBBF24), fontWeight = FontWeight.Bold)
                            }
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "${exp.estimatedDurationMin} mins",
                                fontSize = 10.sp,
                                color = Color(0xFF94A3B8)
                            )
                            Spacer(modifier = Modifier.weight(1f))
                            Text(exp.gradeLevel, fontSize = 10.sp, color = Color(0xFF38BDF8), fontWeight = FontWeight.Bold)
                        }

                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            text = title,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color(0xFFF8FAFC)
                        )

                        Spacer(modifier = Modifier.height(4.dp))

                        Text(
                            text = aim,
                            fontSize = 11.sp,
                            color = Color(0xFF94A3B8),
                            maxLines = 2,
                            lineHeight = 16.sp
                        )

                        Spacer(modifier = Modifier.height(6.dp))

                        // Syllabus badge
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Tune, contentDescription = null, tint = Color(0xFF64748B), modifier = Modifier.size(12.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(syllabus, fontSize = 10.sp, color = Color(0xFF64748B))
                        }

                        Spacer(modifier = Modifier.height(10.dp))

                        // Launch Virtual Lab Button
                        Button(
                            onClick = { onSelectExperiment(exp) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("launch_btn_${exp.id}"),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF007A87)),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Icon(Icons.Default.PlayArrow, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = Strings.get("launch_lab", currentLanguage),
                                fontWeight = FontWeight.Bold,
                                fontSize = 12.sp
                            )
                        }
                    }
                }
            }

            item {
                Spacer(modifier = Modifier.height(60.dp)) // padding for FAB
            }
        }
    }
}
