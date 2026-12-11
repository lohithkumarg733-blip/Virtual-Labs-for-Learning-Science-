package com.example

import android.app.Application
import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.data.ExperimentsRepository
import com.example.model.StudentProfile
import com.example.viewmodel.LabViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

  @Test
  fun `read string from context`() {
    val context = ApplicationProvider.getApplicationContext<Context>()
    val appName = context.getString(R.string.app_name)
    assertEquals("Virtual Labs", appName)
  }

  @Test
  fun `experiments repository contains all three science subjects`() {
    val experiments = ExperimentsRepository.experiments
    assertTrue(experiments.isNotEmpty())
    val subjects = experiments.map { it.subject }.toSet()
    assertEquals(3, subjects.size)
  }

  @Test
  fun `login is rejected when details are missing or contact is invalid`() {
    val app = ApplicationProvider.getApplicationContext<Application>()
    val vm = LabViewModel(app)

    // Cold launch must start logged out
    assertNull(vm.studentProfile.value)

    // Blank profile must fail
    assertFalse(vm.authenticateUser(StudentProfile(isVerified = true)))
    assertNull(vm.studentProfile.value)

    // Missing school / grade / contact must fail
    assertFalse(
      vm.authenticateUser(
        StudentProfile(
          fullName = "Lohith",
          gradeClass = "",
          rollNumber = "101",
          schoolName = "Govt High School",
          phoneNumber = "9876543210",
          isVerified = true
        )
      )
    )
    assertNull(vm.studentProfile.value)

    // Invalid Gmail must fail
    assertFalse(
      vm.authenticateUser(
        StudentProfile(
          fullName = "Lohith",
          gradeClass = "Class 10",
          rollNumber = "101",
          schoolName = "Govt High School",
          email = "not-a-gmail@yahoo.com",
          isVerified = true
        )
      )
    )
    assertNull(vm.studentProfile.value)
  }

  @Test
  fun `login succeeds only when all details and phone or gmail are valid`() {
    val app = ApplicationProvider.getApplicationContext<Application>()
    val vm = LabViewModel(app)

    val studentOk = vm.authenticateUser(
      StudentProfile(
        fullName = "Lohith Kumar",
        gradeClass = "Class 10",
        rollNumber = "RN-101",
        schoolName = "Karnataka Public School",
        role = "Student",
        email = "lohith@gmail.com",
        isVerified = true
      )
    )
    assertTrue(studentOk)
    assertEquals("Student", vm.studentProfile.value?.role)
    assertEquals("lohith@gmail.com", vm.studentProfile.value?.email)

    val teacherOk = vm.authenticateUser(
      StudentProfile(
        fullName = "Ramesh Sir",
        gradeClass = "Physics",
        rollNumber = "TCH-45",
        schoolName = "Karnataka Public School",
        role = "Teacher",
        phoneNumber = "9876543210",
        isVerified = true
      )
    )
    assertTrue(teacherOk)
    assertEquals("Teacher", vm.studentProfile.value?.role)
  }
}
