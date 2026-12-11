package com.example

import com.example.data.ExperimentsRepository
import com.example.model.AppLanguage
import com.example.model.Strings
import com.example.model.Subject
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class ExperimentsRepositoryTest {

    @Test
    fun repository_containsAllSixCurriculumExperiments() {
        val expectedIds = setOf(
            "physics_ohm",
            "physics_pendulum",
            "chem_titration",
            "chem_ph",
            "bio_photosynthesis",
            "bio_microscope"
        )
        val actualIds = ExperimentsRepository.experiments.map { it.id }.toSet()
        assertEquals(expectedIds, actualIds)
    }

    @Test
    fun allExperiments_haveValidBilingualMetadataAndQuizzes() {
        ExperimentsRepository.experiments.forEach { exp ->
            assertTrue("${exp.id} titleEn blank", exp.titleEn.isNotBlank())
            assertTrue("${exp.id} titleKn blank", exp.titleKn.isNotBlank())
            assertTrue("${exp.id} aimEn blank", exp.aimEn.isNotBlank())
            assertTrue("${exp.id} aimKn blank", exp.aimKn.isNotBlank())
            assertTrue("${exp.id} apparatus empty", exp.apparatusList.isNotEmpty())
            assertTrue("${exp.id} quizQuestions empty", exp.quizQuestions.isNotEmpty())

            exp.quizQuestions.forEach { q ->
                assertTrue("${exp.id} q${q.id} options empty", q.optionsEn.isNotEmpty())
                assertEquals(
                    "${exp.id} q${q.id} EN/KN option count mismatch",
                    q.optionsEn.size,
                    q.optionsKn.size
                )
                assertTrue(
                    "${exp.id} q${q.id} invalid correctIndex ${q.correctIndex}",
                    q.correctIndex in q.optionsEn.indices
                )
            }
        }
    }

    @Test
    fun repository_coversAllThreeSubjectsEvenly() {
        val counts = ExperimentsRepository.experiments.groupingBy { it.subject }.eachCount()
        assertEquals(2, counts[Subject.PHYSICS])
        assertEquals(2, counts[Subject.CHEMISTRY])
        assertEquals(2, counts[Subject.BIOLOGY])
    }

    @Test
    fun strings_providesEnglishAndKannadaTranslations() {
        val keys = listOf("log_reading", "tab_simulation", "physics", "chemistry", "biology")
        keys.forEach { key ->
            val en = Strings.get(key, AppLanguage.EN)
            val kn = Strings.get(key, AppLanguage.KN)
            assertNotEquals("Missing EN translation for $key", key, en)
            assertNotEquals("Missing KN translation for $key", key, kn)
            assertNotEquals("EN and KN should differ for $key", en, kn)
        }
        assertEquals("unknown_key", Strings.get("unknown_key", AppLanguage.EN))
    }
}
