package com.example.model

data class QuizQuestion(
    val id: Int,
    val questionEn: String,
    val questionKn: String,
    val optionsEn: List<String>,
    val optionsKn: List<String>,
    val correctIndex: Int,
    val explanationEn: String,
    val explanationKn: String
)

data class ApparatusItem(
    val nameEn: String,
    val nameKn: String,
    val specification: String,
    val roleEn: String,
    val roleKn: String
)

data class Experiment(
    val id: String,
    val subject: Subject,
    val titleEn: String,
    val titleKn: String,
    val gradeLevel: String,
    val estimatedDurationMin: Int,
    val difficulty: String, // Easy, Medium, Advanced
    val aimEn: String,
    val aimKn: String,
    val syllabusEn: String,
    val syllabusKn: String,
    val learningObjectivesEn: List<String>,
    val learningObjectivesKn: List<String>,
    val apparatusList: List<ApparatusItem>,
    val corePrincipleEn: String,
    val corePrincipleKn: String,
    val formulaDisplay: String,
    val formulaExplanationEn: String,
    val formulaExplanationKn: String,
    val precautionsEn: List<String>,
    val precautionsKn: List<String>,
    val xLabelEn: String,
    val xLabelKn: String,
    val yLabelEn: String,
    val yLabelKn: String,
    val xUnit: String,
    val yUnit: String,
    val quizQuestions: List<QuizQuestion>
)

data class ObservationRow(
    val trialNumber: Int,
    val val1: Double, // e.g. Voltage, Length, Burette initial, Distance, etc.
    val val2: Double, // e.g. Current, Time, Burette final, Bubble count, etc.
    val val3: Double, // Calculated result e.g. Resistance, T^2, Volume used, Rate
    val label1: String = "X",
    val label2: String = "Y",
    val label3: String = "Result"
)

data class FeedbackTicket(
    val id: String,
    val experimentTitle: String,
    val category: String,
    val severity: String,
    val description: String,
    val timestamp: String,
    val status: String = "Under Review"
)

data class NotificationItem(
    val id: String,
    val titleEn: String,
    val titleKn: String,
    val bodyEn: String,
    val bodyKn: String,
    val timeAgo: String,
    val isRead: Boolean = false,
    val tag: String = "Curriculum"
)
