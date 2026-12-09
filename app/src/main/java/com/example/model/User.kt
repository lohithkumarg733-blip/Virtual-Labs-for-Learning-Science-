package com.example.model

data class StudentProfile(
    val fullName: String = "",
    val gradeClass: String = "Class 10",
    val rollNumber: String = "",
    val schoolName: String = "",
    val role: String = "Student",
    val phoneNumber: String = "",
    val email: String = "",
    val isVerified: Boolean = false,
    val completedExperimentIds: Set<String> = emptySet(),
    val totalTrialsRecorded: Int = 0,
    val averageScorePercent: Int = 0
)

enum class Subject(val id: String, val titleEn: String, val titleKn: String, val titleHi: String) {
    PHYSICS("physics", "Physics", "ಭೌತಶಾಸ್ತ್ರ", "भौतिक विज्ञान"),
    CHEMISTRY("chemistry", "Chemistry", "ರಸಾಯನಶಾಸ್ತ್ರ", "रसायन विज्ञान"),
    BIOLOGY("biology", "Biology", "ಜೀವಶಾಸ್ತ್ರ", "जीव विज्ञान");

    fun localizedTitle(lang: AppLanguage): String = Strings.pick(lang, titleEn, titleKn, titleHi)
}

enum class ExperimentTab(val index: Int, val titleKey: String) {
    AIM(0, "tab_aim"),
    APPARATUS(1, "tab_apparatus"),
    SIMULATION(2, "tab_simulation"),
    OBSERVATION(3, "tab_observation"),
    GRAPH(4, "tab_graph"),
    ASSESSMENT(5, "tab_assessment")
}
