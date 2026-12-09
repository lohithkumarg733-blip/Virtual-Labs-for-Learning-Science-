package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.components.FeedbackDialog
import com.example.ui.components.NotificationCenterSheet
import com.example.ui.screens.AuthScreen
import com.example.ui.screens.DashboardScreen
import com.example.ui.screens.ExperimentDetailScreen
import com.example.ui.theme.VirtualLabsTheme
import com.example.viewmodel.LabViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            VirtualLabsTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = Color(0xFF09131F)
                ) {
                    VirtualLabsApp()
                }
            }
        }
    }
}

@Composable
fun VirtualLabsApp(
    viewModel: LabViewModel = viewModel()
) {
    val language by viewModel.language.collectAsState()
    val studentProfile by viewModel.studentProfile.collectAsState()
    val selectedExperiment by viewModel.selectedExperiment.collectAsState()
    val observationMap by viewModel.observationMap.collectAsState()
    val notifications by viewModel.notifications.collectAsState()
    val feedbackTickets by viewModel.feedbackTickets.collectAsState()
    val showFeedbackDialog by viewModel.showFeedbackDialog.collectAsState()
    val showNotificationCenter by viewModel.showNotificationCenter.collectAsState()

    val unreadNotifCount = notifications.count { !it.isRead }
    val activeProfile = studentProfile
    val isTeacher = activeProfile?.role.equals("Teacher", ignoreCase = true)

    // Screen Router
    when {
        // Step 1: Mandatory Onboarding & Phone/Gmail OTP Verification (never opens directly)
        activeProfile == null || !activeProfile.isVerified -> {
            AuthScreen(
                currentLanguage = language,
                onToggleLanguage = { viewModel.toggleLanguage() },
                onAuthenticated = { profile ->
                    viewModel.authenticateUser(profile)
                }
            )
        }

        // Step 2: Experiment Module 6-Step Workflow Screen
        selectedExperiment != null -> {
            val exp = selectedExperiment!!
            val rows = observationMap[exp.id] ?: emptyList()

            ExperimentDetailScreen(
                experiment = exp,
                currentLanguage = language,
                isTeacher = isTeacher,
                observationRows = rows,
                onAddObservation = { newRow ->
                    viewModel.addObservation(exp.id, newRow)
                },
                onClearObservations = {
                    viewModel.clearObservations(exp.id)
                },
                onExperimentCompleted = { score ->
                    viewModel.markExperimentCompleted(exp.id, score)
                },
                onOpenFeedback = { viewModel.openFeedbackDialog() },
                onBack = { viewModel.selectExperiment(null) }
            )
        }

        // Step 3: Main Dashboard Screen
        else -> {
            DashboardScreen(
                currentLanguage = language,
                studentProfile = activeProfile,
                experiments = viewModel.experiments,
                feedbackTickets = feedbackTickets,
                unreadNotificationCount = unreadNotifCount,
                onToggleLanguage = { viewModel.toggleLanguage() },
                onOpenNotifications = { viewModel.openNotificationCenter() },
                onOpenProfile = { viewModel.logout() },
                onOpenFeedback = { viewModel.openFeedbackDialog() },
                onPostAnnouncement = { title, body ->
                    viewModel.postTeacherAnnouncement(title, body)
                },
                onResolveTicket = { ticketId ->
                    viewModel.resolveFeedbackTicket(ticketId)
                },
                onSelectExperiment = { exp ->
                    viewModel.selectExperiment(exp)
                }
            )
        }
    }

    // Floating Action Feedback & Issue Reporting Dialog
    if (showFeedbackDialog) {
        FeedbackDialog(
            language = language,
            pastTickets = feedbackTickets,
            currentExperimentTitle = selectedExperiment?.let {
                com.example.model.Strings.pick(language, it.titleEn, it.titleKn, it.titleHi)
            } ?: "General Lab",
            onDismiss = { viewModel.closeFeedbackDialog() },
            onSubmitTicket = { ticket ->
                viewModel.submitFeedbackTicket(ticket)
            }
        )
    }

    // In-App Notification Center Bottom Sheet
    if (showNotificationCenter) {
        NotificationCenterSheet(
            language = language,
            notifications = notifications,
            onDismiss = { viewModel.closeNotificationCenter() },
            onMarkAllRead = { viewModel.markAllNotificationsRead() }
        )
    }
}
