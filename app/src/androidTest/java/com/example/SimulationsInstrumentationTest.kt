package com.example

import androidx.compose.ui.test.assertIsDisplayed
import androidx.compose.ui.test.assertIsEnabled
import androidx.compose.ui.test.assertIsNotEnabled
import androidx.compose.ui.test.junit4.createComposeRule
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.test.ext.junit.runners.AndroidJUnit4
import com.example.model.AppLanguage
import com.example.model.ObservationRow
import com.example.ui.simulations.MicroscopeSimulation
import com.example.ui.simulations.OhmsLawSimulation
import com.example.ui.simulations.PendulumSimulation
import com.example.ui.simulations.PhScaleSimulation
import com.example.ui.simulations.PhotosynthesisSimulation
import com.example.ui.simulations.TitrationSimulation
import com.example.ui.theme.VirtualLabsTheme
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith

@RunWith(AndroidJUnit4::class)
class SimulationsInstrumentationTest {

    @get:Rule
    val composeTestRule = createComposeRule()

    @Test
    fun ohmsLawSimulation_logsCurrentVsVoltageAndDisablesWhenSwitchOpened() {
        val logged = mutableListOf<ObservationRow>()
        composeTestRule.setContent {
            VirtualLabsTheme(darkTheme = true) {
                OhmsLawSimulation(
                    language = AppLanguage.EN,
                    onLogObservation = { logged.add(it) }
                )
            }
        }

        composeTestRule.onNodeWithTag("log_observation_btn").assertIsEnabled().performClick()
        assertEquals(1, logged.size)
        assertEquals(0.3, logged[0].val1, 1e-3) // Current (I)
        assertEquals(3.0, logged[0].val2, 1e-3) // Voltage (V)
        assertEquals(10.0, logged[0].val3, 1e-3) // Resistance (R)

        composeTestRule.onNodeWithTag("circuit_switch").performClick()
        composeTestRule.onNodeWithTag("log_observation_btn").assertIsNotEnabled()
    }

    @Test
    fun pendulumSimulation_togglesPauseAndLogsTheoreticalPeriod() {
        val logged = mutableListOf<ObservationRow>()
        composeTestRule.setContent {
            VirtualLabsTheme(darkTheme = true) {
                PendulumSimulation(
                    language = AppLanguage.EN,
                    onLogObservation = { logged.add(it) }
                )
            }
        }

        // Pause ticker so Compose idle synchronization is immediate
        composeTestRule.onNodeWithTag("toggle_oscillation_btn").performClick()
        composeTestRule.onNodeWithText("Resume").assertIsDisplayed()

        composeTestRule.onNodeWithTag("log_pendulum_btn").performClick()
        assertEquals(1, logged.size)
        assertEquals(0.8, logged[0].val1, 1e-3)
        assertEquals(3.223, logged[0].val2, 1e-2)
        assertEquals(1.795, logged[0].val3, 1e-2)
    }

    @Test
    fun phScaleSimulation_requiresDippingBeforeLogging() {
        val logged = mutableListOf<ObservationRow>()
        composeTestRule.setContent {
            VirtualLabsTheme(darkTheme = true) {
                PhScaleSimulation(
                    language = AppLanguage.EN,
                    onLogObservation = { logged.add(it) }
                )
            }
        }

        composeTestRule.onNodeWithTag("log_ph_btn").assertIsNotEnabled()
        composeTestRule.onNodeWithTag("dip_strip_btn").performClick()
        composeTestRule.onNodeWithText("Measured pH: 1.2 (Acidic)").assertIsDisplayed()

        composeTestRule.onNodeWithTag("log_ph_btn").assertIsEnabled().performClick()
        assertEquals(1, logged.size)
        assertEquals(1.0, logged[0].val1, 1e-3)
        assertEquals(1.2, logged[0].val2, 1e-3)
        assertEquals(12.8, logged[0].val3, 1e-3)
    }

    @Test
    fun titrationSimulation_addsNaohAndLogsCalculatedMolarity() {
        val logged = mutableListOf<ObservationRow>()
        composeTestRule.setContent {
            VirtualLabsTheme(darkTheme = true) {
                TitrationSimulation(
                    language = AppLanguage.EN,
                    onLogObservation = { logged.add(it) }
                )
            }
        }

        composeTestRule.onNodeWithTag("log_titration_btn").assertIsNotEnabled()
        composeTestRule.onNodeWithTag("stopcock_stream").performClick()

        composeTestRule.waitUntil(timeoutMillis = 3000) {
            runCatching {
                composeTestRule.onNodeWithTag("log_titration_btn").assertIsEnabled()
                true
            }.getOrDefault(false)
        }

        composeTestRule.onNodeWithTag("stopcock_stop").performClick()
        composeTestRule.onNodeWithTag("log_titration_btn").performClick()

        assertEquals(1, logged.size)
        assertEquals(1.0, logged[0].val1, 1e-3)
        assertTrue(logged[0].val2 > 0.0)
        assertEquals((0.1 * logged[0].val2) / 10.0, logged[0].val3, 1e-4)
    }

    @Test
    fun photosynthesisSimulation_logsDefaultDistanceRateAndIntensity() {
        val logged = mutableListOf<ObservationRow>()
        composeTestRule.setContent {
            VirtualLabsTheme(darkTheme = true) {
                PhotosynthesisSimulation(
                    language = AppLanguage.EN,
                    onLogObservation = { logged.add(it) }
                )
            }
        }

        composeTestRule.onNodeWithTag("log_photosynthesis_btn").performClick()
        assertEquals(1, logged.size)
        assertEquals(20.0, logged[0].val1, 1e-3)
        assertEquals(60.0, logged[0].val2, 1e-3)
        assertEquals(25.0, logged[0].val3, 1e-3)
    }

    @Test
    fun microscopeSimulation_togglesLabelsSelectsUnstainedAndIncrementsCellNumber() {
        val logged = mutableListOf<ObservationRow>()
        composeTestRule.setContent {
            VirtualLabsTheme(darkTheme = true) {
                MicroscopeSimulation(
                    language = AppLanguage.EN,
                    onLogObservation = { logged.add(it) }
                )
            }
        }

        composeTestRule.onNodeWithText("SHARP FOCUS").assertIsDisplayed()
        composeTestRule.onNodeWithText("Cell Wall • Cytoplasm • Nucleus").assertIsDisplayed()
        composeTestRule.onNodeWithText("Unstained").performClick()
        composeTestRule.onNodeWithTag("organelle_labels_switch").performClick()
        composeTestRule.onNodeWithText("Cell Wall • Cytoplasm • Nucleus").assertDoesNotExist()

        composeTestRule.onNodeWithTag("log_microscope_btn").performClick()
        composeTestRule.onNodeWithTag("log_microscope_btn").performClick()

        assertEquals(2, logged.size)
        assertEquals(1.0, logged[0].val1, 1e-3)
        assertEquals(2.0, logged[1].val1, 1e-3)
        assertEquals(100.0, logged[0].val3, 1e-3)
    }
}
