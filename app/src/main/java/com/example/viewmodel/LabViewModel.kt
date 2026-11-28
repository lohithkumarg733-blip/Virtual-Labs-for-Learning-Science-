package com.example.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.ExperimentsRepository
import com.example.data.LabStorage
import com.example.model.AppLanguage
import com.example.model.Experiment
import com.example.model.FeedbackTicket
import com.example.model.NotificationItem
import com.example.model.ObservationRow
import com.example.model.StudentProfile
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class LabViewModel(application: Application) : AndroidViewModel(application) {
    private val storage = LabStorage(application)

    private val _language = MutableStateFlow(storage.getLanguage())
    val language: StateFlow<AppLanguage> = _language.asStateFlow()

    private val _studentProfile = MutableStateFlow(storage.getStudentProfile())
    val studentProfile: StateFlow<StudentProfile?> = _studentProfile.asStateFlow()

    val experiments: List<Experiment> = ExperimentsRepository.experiments

    private val _selectedExperiment = MutableStateFlow<Experiment?>(null)
    val selectedExperiment: StateFlow<Experiment?> = _selectedExperiment.asStateFlow()

    // Observation tables keyed by experiment id
    private val _observationMap = MutableStateFlow<Map<String, List<ObservationRow>>>(emptyMap())
    val observationMap: StateFlow<Map<String, List<ObservationRow>>> = _observationMap.asStateFlow()

    // Notifications
    private val _notifications = MutableStateFlow(ExperimentsRepository.sampleNotifications)
    val notifications: StateFlow<List<NotificationItem>> = _notifications.asStateFlow()

    // Feedback tickets
    private val _feedbackTickets = MutableStateFlow(storage.getFeedbackTickets())
    val feedbackTickets: StateFlow<List<FeedbackTicket>> = _feedbackTickets.asStateFlow()

    // Modals
    private val _showFeedbackDialog = MutableStateFlow(false)
    val showFeedbackDialog: StateFlow<Boolean> = _showFeedbackDialog.asStateFlow()

    private val _showNotificationCenter = MutableStateFlow(false)
    val showNotificationCenter: StateFlow<Boolean> = _showNotificationCenter.asStateFlow()

    init {
        // Preload cached observations for experiments
        val map = mutableMapOf<String, List<ObservationRow>>()
        experiments.forEach { exp ->
            val rows = storage.getObservationRows(exp.id)
            if (rows.isNotEmpty()) {
                map[exp.id] = rows
            }
        }
        _observationMap.value = map
    }

    fun toggleLanguage() {
        val next = if (_language.value == AppLanguage.EN) AppLanguage.KN else AppLanguage.EN
        _language.value = next
        storage.setLanguage(next)
    }

    fun authenticateStudent(profile: StudentProfile) {
        val studentOnlyProfile = profile.copy(role = "Student")
        _studentProfile.value = studentOnlyProfile
        storage.saveStudentProfile(studentOnlyProfile)
    }

    fun selectExperiment(exp: Experiment?) {
        _selectedExperiment.value = exp
    }

    fun addObservation(experimentId: String, row: ObservationRow) {
        val currentList = _observationMap.value[experimentId] ?: emptyList()
        val nextTrialNumber = currentList.size + 1
        val updatedRow = row.copy(trialNumber = nextTrialNumber)
        val updatedList = currentList + updatedRow

        val newMap = _observationMap.value.toMutableMap()
        newMap[experimentId] = updatedList
        _observationMap.value = newMap

        storage.saveObservationRows(experimentId, updatedList)

        // Increment student trials stat
        _studentProfile.value?.let { profile ->
            val updated = profile.copy(totalTrialsRecorded = profile.totalTrialsRecorded + 1)
            _studentProfile.value = updated
            storage.saveStudentProfile(updated)
        }
    }

    fun clearObservations(experimentId: String) {
        val newMap = _observationMap.value.toMutableMap()
        newMap.remove(experimentId)
        _observationMap.value = newMap
        storage.saveObservationRows(experimentId, emptyList())
    }

    fun markExperimentCompleted(experimentId: String, scorePercent: Int) {
        _studentProfile.value?.let { profile ->
            val updatedIds = profile.completedExperimentIds + experimentId
            val updated = profile.copy(
                completedExperimentIds = updatedIds,
                averageScorePercent = if (profile.averageScorePercent == 0) scorePercent else (profile.averageScorePercent + scorePercent) / 2
            )
            _studentProfile.value = updated
            storage.saveStudentProfile(updated)
        }
    }

    fun submitFeedbackTicket(ticket: FeedbackTicket) {
        val updated = listOf(ticket) + _feedbackTickets.value
        _feedbackTickets.value = updated
        storage.saveFeedbackTickets(updated)
    }

    fun markAllNotificationsRead() {
        _notifications.update { list -> list.map { it.copy(isRead = true) } }
    }

    fun openFeedbackDialog() {
        _showFeedbackDialog.value = true
    }

    fun closeFeedbackDialog() {
        _showFeedbackDialog.value = false
    }

    fun openNotificationCenter() {
        _showNotificationCenter.value = true
    }

    fun closeNotificationCenter() {
        _showNotificationCenter.value = false
    }

    fun logout() {
        storage.clearProfile()
        _studentProfile.value = null
    }
}
