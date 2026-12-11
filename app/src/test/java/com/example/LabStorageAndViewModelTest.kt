package com.example

import android.app.Application
import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.LabStorage
import com.example.model.AppLanguage
import com.example.model.FeedbackTicket
import com.example.model.ObservationRow
import com.example.model.StudentProfile
import com.example.viewmodel.LabViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class LabStorageAndViewModelTest {

    private lateinit var app: Application
    private lateinit var storage: LabStorage

    @Before
    fun setUp() {
        app = ApplicationProvider.getApplicationContext()
        app.getSharedPreferences("virtual_labs_prefs", Context.MODE_PRIVATE).edit().clear().commit()
        storage = LabStorage(app)
    }

    @Test
    fun storage_roundTripsProfileAndRejectsUnverifiedProfile() {
        val unverified = StudentProfile(
            fullName = "Asha",
            rollNumber = "101",
            schoolName = "Govt High School",
            phoneNumber = "9876543210",
            isVerified = false
        )
        storage.saveStudentProfile(unverified)
        assertNull(storage.getStudentProfile())

        val verified = unverified.copy(isVerified = true, completedExperimentIds = setOf("physics_ohm"))
        storage.saveStudentProfile(verified)
        val loaded = storage.getStudentProfile()
        assertNotNull(loaded)
        assertEquals("Asha", loaded?.fullName)
        assertEquals(setOf("physics_ohm"), loaded?.completedExperimentIds)
    }

    @Test
    fun viewModel_authenticateUserValidatesContactAndVerification() {
        val vm = LabViewModel(app)

        val badPhone = StudentProfile(
            fullName = "Ravi",
            rollNumber = "12",
            schoolName = "GHS",
            phoneNumber = "12345",
            isVerified = true
        )
        assertFalse(vm.authenticateUser(badPhone))
        assertNull(vm.studentProfile.value)

        val validGmail = StudentProfile(
            fullName = "Ravi",
            rollNumber = "12",
            schoolName = "GHS",
            email = "ravi.student@gmail.com",
            isVerified = true
        )
        assertTrue(vm.authenticateUser(validGmail))
        assertEquals("Ravi", vm.studentProfile.value?.fullName)
    }

    @Test
    fun viewModel_observationsIncrementTrialsAndPersist() {
        val vm = LabViewModel(app)
        vm.authenticateUser(
            StudentProfile(
                fullName = "Meena",
                rollNumber = "22",
                schoolName = "GHS",
                phoneNumber = "9876543210",
                isVerified = true
            )
        )

        vm.addObservation(
            "physics_ohm",
            ObservationRow(0, 0.3, 3.0, 10.0, "Current (I)", "Voltage (V)", "Resistance (Ω)")
        )
        vm.addObservation(
            "physics_ohm",
            ObservationRow(0, 0.6, 6.0, 10.0, "Current (I)", "Voltage (V)", "Resistance (Ω)")
        )

        val rows = vm.observationMap.value["physics_ohm"].orEmpty()
        assertEquals(2, rows.size)
        assertEquals(1, rows[0].trialNumber)
        assertEquals(2, rows[1].trialNumber)
        assertEquals(2, vm.studentProfile.value?.totalTrialsRecorded)
        assertEquals(2, storage.getObservationRows("physics_ohm").size)

        vm.clearObservations("physics_ohm")
        assertTrue(vm.observationMap.value["physics_ohm"].isNullOrEmpty())
        assertTrue(storage.getObservationRows("physics_ohm").isEmpty())
    }

    @Test
    fun viewModel_toggleLanguageAndFeedbackLifecycle() {
        val vm = LabViewModel(app)
        assertEquals(AppLanguage.EN, vm.language.value)

        vm.toggleLanguage()
        assertEquals(AppLanguage.KN, vm.language.value)
        assertEquals(AppLanguage.KN, storage.getLanguage())

        val ticket = FeedbackTicket(
            id = "t1",
            experimentTitle = "Ohm's Law",
            category = "Equipment / Canvas Glitch",
            severity = "Low",
            description = "Test ticket",
            timestamp = "Now"
        )
        vm.submitFeedbackTicket(ticket)
        assertEquals("Under Review", vm.feedbackTickets.value.first().status)

        vm.resolveFeedbackTicket("t1")
        assertEquals("Resolved", vm.feedbackTickets.value.first().status)
        assertEquals("Resolved", storage.getFeedbackTickets().first().status)
    }
}
