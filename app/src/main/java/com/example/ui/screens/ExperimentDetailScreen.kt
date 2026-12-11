package com.example.ui.screens

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.widget.Toast
import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Feedback
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExtendedFloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.ScrollableTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.model.AppLanguage
import com.example.model.Experiment
import com.example.model.ExperimentTab
import com.example.model.ObservationRow
import com.example.model.Strings
import com.example.ui.components.CoordinateGraphCanvas
import com.example.ui.simulations.MicroscopeSimulation
import com.example.ui.simulations.OhmsLawSimulation
import com.example.ui.simulations.PendulumSimulation
import com.example.ui.simulations.PhScaleSimulation
import com.example.ui.simulations.PhotosynthesisSimulation
import com.example.ui.simulations.TitrationSimulation

@Composable
fun ExperimentDetailScreen(
    experiment: Experiment,
    currentLanguage: AppLanguage,
    isTeacher: Boolean = false,
    observationRows: List<ObservationRow>,
    onAddObservation: (ObservationRow) -> Unit,
    onClearObservations: () -> Unit,
    onExperimentCompleted: (scorePercent: Int) -> Unit,
    onOpenFeedback: () -> Unit,
    onBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    BackHandler { onBack() }

    val context = LocalContext.current
    var selectedTab by remember { mutableStateOf(ExperimentTab.AIM) }

    // Quiz state
    val selectedAnswers = remember { mutableStateMapOf<Int, Int>() }
    var quizSubmitted by remember { mutableStateOf(false) }
    var showTeacherKey by remember { mutableStateOf(false) }

    val title = Strings.pick(currentLanguage, experiment.titleEn, experiment.titleKn, experiment.titleHi)
    val aim = Strings.pick(currentLanguage, experiment.aimEn, experiment.aimKn, experiment.aimHi)
    val syllabus = Strings.pick(currentLanguage, experiment.syllabusEn, experiment.syllabusKn, experiment.syllabusHi)

    Scaffold(
        topBar = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color(0xFF0D1B2A))
                    .statusBarsPadding()
            ) {
                // Nav Bar
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp, vertical = 6.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(
                        onClick = onBack,
                        modifier = Modifier.testTag("back_to_dashboard_btn")
                    ) {
                        Icon(
                            Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back",
                            tint = Color.White
                        )
                    }
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = title,
                            fontSize = 15.sp,
                            fontWeight = FontWeight.Bold,
                            color = Color.White,
                            maxLines = 1
                        )
                        Text(
                            text = "${experiment.gradeLevel} • ${experiment.difficulty}",
                            fontSize = 10.sp,
                            color = Color(0xFF00E5FF)
                        )
                    }
                }

                // 6-step tab bar
                ScrollableTabRow(
                    selectedTabIndex = selectedTab.index,
                    containerColor = Color(0xFF0A1524),
                    contentColor = Color(0xFF00E5FF),
                    edgePadding = 12.dp,
                    indicator = { tabPositions ->
                        TabRowDefaults.SecondaryIndicator(
                            Modifier.tabIndicatorOffset(tabPositions[selectedTab.index]),
                            color = Color(0xFF00E5FF)
                        )
                    }
                ) {
                    ExperimentTab.entries.forEach { tab ->
                        Tab(
                            selected = selectedTab == tab,
                            onClick = { selectedTab = tab },
                            text = {
                                Text(
                                    text = Strings.get(tab.titleKey, currentLanguage),
                                    fontSize = 11.sp,
                                    fontWeight = if (selectedTab == tab) FontWeight.Bold else FontWeight.Normal
                                )
                            },
                            modifier = Modifier.testTag("tab_${tab.name.lowercase()}")
                        )
                    }
                }
            }
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = onOpenFeedback,
                containerColor = Color(0xFF007A87),
                contentColor = Color.White,
                shape = RoundedCornerShape(16.dp),
                modifier = Modifier
                    .navigationBarsPadding()
                    .testTag("fab_feedback_detail")
            ) {
                Icon(Icons.Default.Feedback, contentDescription = "Feedback")
                Spacer(modifier = Modifier.width(6.dp))
                Text(Strings.get("feedback_fab", currentLanguage), fontSize = 11.sp)
            }
        },
        containerColor = Color(0xFF09131F),
        modifier = modifier
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = 14.dp, vertical = 8.dp)
        ) {
            when (selectedTab) {
                // TAB 1: AIM & SYLLABUS
                ExperimentTab.AIM -> {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(bottom = 60.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        // Stated Aim Card
                        Card(
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = Color(0xFF0F172A)),
                            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF1E293B)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Text(
                                    text = Strings.pick(currentLanguage, "Experimental Aim", "ಪ್ರಯೋಗದ ಮುಖ್ಯ ಉದ್ದೇಶ (Aim)", "प्रयोग का उद्देश्य (Aim)"),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp,
                                    color = Color(0xFF38BDF8)
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(aim, fontSize = 13.sp, color = Color(0xFFF1F5F9), lineHeight = 19.sp)
                            }
                        }

                        // Syllabus Alignment Card
                        Card(
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = Color(0xFF0F172A)),
                            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF1E293B)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Text(
                                    text = Strings.pick(currentLanguage, "Curriculum & Board Alignment", "ಪಠ್ಯಕ್ರಮ ಜೋಡಣೆ (Syllabus & Curriculum)", "पाठ्यक्रम संरेखण (Syllabus)"),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp,
                                    color = Color(0xFFFBBF24)
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(syllabus, fontSize = 12.sp, color = Color(0xFFCBD5E1), lineHeight = 18.sp)
                            }
                        }

                        // Learning Objectives List Card
                        Card(
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = Color(0xFF0F172A)),
                            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF1E293B)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Text(
                                    text = Strings.pick(currentLanguage, "Key Learning Objectives", "ಕಲಿಕಾ ಫಲಗಳು (Learning Outcomes)", "मुख्य शिक्षण उद्देश्य (Learning Outcomes)"),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp,
                                    color = Color(0xFF34D399)
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                val objectives = when (currentLanguage) {
                                    AppLanguage.KN -> experiment.learningObjectivesKn
                                    AppLanguage.HI -> experiment.learningObjectivesHi
                                    AppLanguage.EN -> experiment.learningObjectivesEn
                                }
                                objectives.forEachIndexed { i, obj ->
                                    Row(
                                        modifier = Modifier.padding(vertical = 4.dp),
                                        verticalAlignment = Alignment.Top
                                    ) {
                                        Text("${i + 1}.", color = Color(0xFF34D399), fontWeight = FontWeight.Bold, fontSize = 12.sp)
                                        Spacer(modifier = Modifier.width(8.dp))
                                        Text(obj, fontSize = 12.sp, color = Color(0xFFE2E8F0), lineHeight = 17.sp)
                                    }
                                }
                            }
                        }

                        // Forward Button
                        Button(
                            onClick = { selectedTab = ExperimentTab.APPARATUS },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("proceed_to_apparatus_btn"),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF007A87)),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Text("Next: 2. Apparatus & Theory ➔", fontWeight = FontWeight.Bold)
                        }
                    }
                }

                // TAB 2: APPARATUS & THEORY
                ExperimentTab.APPARATUS -> {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(bottom = 60.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        // Core Scientific Principle Card
                        Card(
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = Color(0xFF0F172A)),
                            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF1E293B)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Text(
                                    text = Strings.pick(currentLanguage, "Core Scientific Principle", "ವೈಜ್ಞಾನಿಕ ತತ್ವ ಮತ್ತು ಸಿದ್ಧಾಂತ", "मुख्य वैज्ञानिक सिद्धांत"),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp,
                                    color = Color(0xFF38BDF8)
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                val principle = Strings.pick(currentLanguage, experiment.corePrincipleEn, experiment.corePrincipleKn, experiment.corePrincipleHi)
                                Text(principle, fontSize = 12.sp, color = Color(0xFFF1F5F9), lineHeight = 18.sp)

                                Spacer(modifier = Modifier.height(10.dp))

                                // Formula Display Banner
                                Box(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .background(Color(0xFF070D18), RoundedCornerShape(8.dp))
                                        .border(1.dp, Color(0xFF0284C7), RoundedCornerShape(8.dp))
                                        .padding(10.dp),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = experiment.formulaDisplay,
                                        fontFamily = FontFamily.Monospace,
                                        fontSize = 14.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFF00E5FF)
                                    )
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                val formulaExpl = Strings.pick(currentLanguage, experiment.formulaExplanationEn, experiment.formulaExplanationKn, experiment.formulaExplanationHi)
                                Text(formulaExpl, fontSize = 11.sp, color = Color(0xFF94A3B8), lineHeight = 16.sp)
                            }
                        }

                        // Labeled Apparatus Cards
                        Text(
                            text = Strings.pick(currentLanguage, "Required Laboratory Apparatus", "ಅಗತ್ಯ ಉಪಕರಣಗಳ ವಿವರ (Apparatus Specifications)", "आवश्यक प्रयोगशाला उपकरण"),
                            fontWeight = FontWeight.Bold,
                            fontSize = 13.sp,
                            color = Color(0xFFE2E8F0)
                        )
                        experiment.apparatusList.forEach { app ->
                            Card(
                                shape = RoundedCornerShape(12.dp),
                                colors = CardDefaults.cardColors(containerColor = Color(0xFF0F172A)),
                                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF1E293B)),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(12.dp)) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Text(
                                            text = Strings.pick(currentLanguage, app.nameEn, app.nameKn, app.nameHi),
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 12.sp,
                                            color = Color(0xFFF1F5F9)
                                        )
                                        Spacer(modifier = Modifier.weight(1f))
                                        Box(
                                            modifier = Modifier
                                                .background(Color(0xFF1E293B), RoundedCornerShape(4.dp))
                                                .padding(horizontal = 6.dp, vertical = 2.dp)
                                        ) {
                                            Text(app.specification, fontSize = 10.sp, color = Color(0xFFFBBF24))
                                        }
                                    }
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = Strings.pick(currentLanguage, app.roleEn, app.roleKn, app.roleHi),
                                        fontSize = 11.sp,
                                        color = Color(0xFF94A3B8)
                                    )
                                }
                            }
                        }

                        // Precautions Card
                        Card(
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = Color(0xFF0F172A)),
                            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF1E293B)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Text(
                                    text = Strings.pick(currentLanguage, "Laboratory Safety & Precautions", "ಮುನ್ನೆಚ್ಚರಿಕೆಗಳು (Lab Precautions)", "प्रयोगशाला सावधानियाँ (Precautions)"),
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp,
                                    color = Color(0xFFEF4444)
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                val precautions = when (currentLanguage) {
                                    AppLanguage.KN -> experiment.precautionsKn
                                    AppLanguage.HI -> experiment.precautionsHi
                                    AppLanguage.EN -> experiment.precautionsEn
                                }
                                precautions.forEachIndexed { i, p ->
                                    Row(modifier = Modifier.padding(vertical = 3.dp)) {
                                        Text("•", color = Color(0xFFEF4444), fontSize = 14.sp)
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(p, fontSize = 11.sp, color = Color(0xFFE2E8F0), lineHeight = 16.sp)
                                    }
                                }
                            }
                        }

                        // Proceed to Simulation button
                        Button(
                            onClick = { selectedTab = ExperimentTab.SIMULATION },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("proceed_to_sim_btn"),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF007A87)),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Text("Next: 3. Interactive Simulation ➔", fontWeight = FontWeight.Bold)
                        }
                    }
                }

                // TAB 3: INTERACTIVE SIMULATION
                ExperimentTab.SIMULATION -> {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(bottom = 60.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        when (experiment.id) {
                            "physics_ohm" -> OhmsLawSimulation(
                                language = currentLanguage,
                                onLogObservation = { onAddObservation(it) }
                            )
                            "physics_pendulum" -> PendulumSimulation(
                                language = currentLanguage,
                                onLogObservation = { onAddObservation(it) }
                            )
                            "chem_titration" -> TitrationSimulation(
                                language = currentLanguage,
                                onLogObservation = { onAddObservation(it) }
                            )
                            "chem_ph" -> PhScaleSimulation(
                                language = currentLanguage,
                                onLogObservation = { onAddObservation(it) }
                            )
                            "bio_photosynthesis" -> PhotosynthesisSimulation(
                                language = currentLanguage,
                                onLogObservation = { onAddObservation(it) }
                            )
                            "bio_microscope" -> MicroscopeSimulation(
                                language = currentLanguage,
                                onLogObservation = { onAddObservation(it) }
                            )
                            else -> OhmsLawSimulation(
                                language = currentLanguage,
                                onLogObservation = { onAddObservation(it) }
                            )
                        }

                        Spacer(modifier = Modifier.height(6.dp))

                        Button(
                            onClick = { selectedTab = ExperimentTab.OBSERVATION },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("view_observations_btn"),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1E293B)),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Text("View Observation Table (${observationRows.size} logged) ➔", fontSize = 12.sp)
                        }
                    }
                }

                // TAB 4: OBSERVATION TABLE
                ExperimentTab.OBSERVATION -> {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(bottom = 60.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        // Table Action Bar
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "${Strings.get("tab_observation", currentLanguage)} (${observationRows.size} trials)",
                                fontWeight = FontWeight.Bold,
                                fontSize = 13.sp,
                                color = Color(0xFFE2E8F0),
                                modifier = Modifier.weight(1f)
                            )
                            IconButton(
                                onClick = onClearObservations,
                                modifier = Modifier.testTag("clear_table_btn")
                            ) {
                                Icon(Icons.Default.Delete, contentDescription = "Clear", tint = Color(0xFFEF4444))
                            }
                        }

                        if (observationRows.isEmpty()) {
                            Card(
                                shape = RoundedCornerShape(14.dp),
                                colors = CardDefaults.cardColors(containerColor = Color(0xFF0F172A)),
                                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF1E293B)),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(28.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text(
                                        text = "No trials logged yet.",
                                        fontSize = 13.sp,
                                        fontWeight = FontWeight.Bold,
                                        color = Color(0xFFCBD5E1)
                                    )
                                    Text(
                                        text = "Go to Tab 3 (Interactive Simulation) and click 'Log to Observation Table' to capture real-time readings.",
                                        fontSize = 11.sp,
                                        color = Color(0xFF94A3B8),
                                        textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                                        modifier = Modifier.padding(top = 4.dp, bottom = 12.dp)
                                    )
                                    Button(
                                        onClick = { selectedTab = ExperimentTab.SIMULATION },
                                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF007A87)),
                                        shape = RoundedCornerShape(8.dp)
                                    ) {
                                        Text("Open Simulation")
                                    }
                                }
                            }
                        } else {
                            // Table Header Card
                            Card(
                                shape = RoundedCornerShape(12.dp),
                                colors = CardDefaults.cardColors(containerColor = Color(0xFF0F172A)),
                                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF1E293B)),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(10.dp)) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .background(Color(0xFF1E293B), RoundedCornerShape(6.dp))
                                            .padding(horizontal = 8.dp, vertical = 6.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Text("#", fontWeight = FontWeight.Bold, fontSize = 11.sp, color = Color(0xFF38BDF8), modifier = Modifier.width(28.dp))
                                        Text(observationRows.firstOrNull()?.label1 ?: "Val 1", fontWeight = FontWeight.Bold, fontSize = 11.sp, color = Color.White, modifier = Modifier.weight(1f))
                                        Text(observationRows.firstOrNull()?.label2 ?: "Val 2", fontWeight = FontWeight.Bold, fontSize = 11.sp, color = Color.White, modifier = Modifier.weight(1f))
                                        Text(observationRows.firstOrNull()?.label3 ?: "Result", fontWeight = FontWeight.Bold, fontSize = 11.sp, color = Color(0xFF34D399), modifier = Modifier.weight(1f))
                                    }

                                    Spacer(modifier = Modifier.height(4.dp))

                                    observationRows.forEachIndexed { idx, row ->
                                        Row(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(horizontal = 8.dp, vertical = 6.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Text("${idx + 1}", fontSize = 11.sp, color = Color(0xFF94A3B8), modifier = Modifier.width(28.dp))
                                            Text(String.format(java.util.Locale.US, "%.2f", row.val1), fontSize = 11.sp, fontFamily = FontFamily.Monospace, color = Color(0xFFCBD5E1), modifier = Modifier.weight(1f))
                                            Text(String.format(java.util.Locale.US, "%.2f", row.val2), fontSize = 11.sp, fontFamily = FontFamily.Monospace, color = Color(0xFFCBD5E1), modifier = Modifier.weight(1f))
                                            Text(String.format(java.util.Locale.US, "%.2f", row.val3), fontSize = 11.sp, fontFamily = FontFamily.Monospace, fontWeight = FontWeight.Bold, color = Color(0xFF34D399), modifier = Modifier.weight(1f))
                                        }
                                    }
                                }
                            }

                            // Mean Average Calculation Card
                            val meanVal3 = observationRows.map { it.val3 }.average()
                            Card(
                                shape = RoundedCornerShape(12.dp),
                                colors = CardDefaults.cardColors(containerColor = Color(0xFF0B192C)),
                                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF00E5FF)),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text("Statistical Mean / Average Result:", fontSize = 11.sp, color = Color(0xFF94A3B8))
                                        Text(
                                            text = String.format(java.util.Locale.US, "Mean = %.3f", meanVal3),
                                            fontFamily = FontFamily.Monospace,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 15.sp,
                                            color = Color(0xFF00E5FF)
                                        )
                                    }
                                    Box(
                                        modifier = Modifier
                                            .background(Color(0xFF065F46), RoundedCornerShape(6.dp))
                                            .padding(horizontal = 8.dp, vertical = 4.dp)
                                    ) {
                                        Text("N = ${observationRows.size} Trials", fontSize = 10.sp, color = Color(0xFFA7F3D0), fontWeight = FontWeight.Bold)
                                    }
                                }
                            }

                            // Export CSV Button
                            Button(
                                onClick = {
                                    val csvContent = buildString {
                                        appendLine("Trial,${observationRows.first().label1},${observationRows.first().label2},${observationRows.first().label3}")
                                        observationRows.forEachIndexed { i, r ->
                                            appendLine("${i + 1},${r.val1},${r.val2},${r.val3}")
                                        }
                                        appendLine("Mean,,,${meanVal3}")
                                    }
                                    val clipboard = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
                                    clipboard.setPrimaryClip(ClipData.newPlainText("Lab Observation Table", csvContent))
                                    Toast.makeText(context, "Observation Table copied to clipboard (CSV Format)!", Toast.LENGTH_SHORT).show()
                                },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("export_csv_btn"),
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF007A87)),
                                shape = RoundedCornerShape(10.dp)
                            ) {
                                Icon(Icons.Default.ContentCopy, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(Strings.get("export_csv", currentLanguage), fontWeight = FontWeight.Bold, fontSize = 12.sp)
                            }
                        }

                        // Forward to Graph
                        Button(
                            onClick = { selectedTab = ExperimentTab.GRAPH },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("proceed_to_graph_btn"),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF1E293B)),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Text("Next: 5. Graph & Calculation ➔", fontWeight = FontWeight.Bold)
                        }
                    }
                }

                // TAB 5: GRAPH & CALCULATION
                ExperimentTab.GRAPH -> {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(bottom = 60.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        CoordinateGraphCanvas(
                            observationRows = observationRows,
                            xLabel = Strings.pick(currentLanguage, experiment.xLabelEn, experiment.xLabelKn, experiment.xLabelHi),
                            yLabel = Strings.pick(currentLanguage, experiment.yLabelEn, experiment.yLabelKn, experiment.yLabelHi),
                            xUnit = experiment.xUnit,
                            yUnit = experiment.yUnit,
                            modifier = Modifier.fillMaxWidth()
                        )

                        // Calculation Analysis Card
                        Card(
                            shape = RoundedCornerShape(16.dp),
                            colors = CardDefaults.cardColors(containerColor = Color(0xFF0F172A)),
                            border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF1E293B)),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(modifier = Modifier.padding(14.dp)) {
                                Text(
                                    text = "Mathematical Calculation & Error Analysis",
                                    fontWeight = FontWeight.Bold,
                                    fontSize = 13.sp,
                                    color = Color(0xFF38BDF8)
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "The slope of the linear best-fit regression line maps to the physical constant: ${experiment.formulaDisplay}.",
                                    fontSize = 12.sp,
                                    color = Color(0xFFCBD5E1),
                                    lineHeight = 17.sp
                                )

                                Spacer(modifier = Modifier.height(8.dp))

                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .background(Color(0xFF1E293B), RoundedCornerShape(8.dp))
                                        .padding(10.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text("Verification Status:", fontSize = 10.sp, color = Color(0xFF94A3B8))
                                        Text(
                                            text = if (observationRows.size >= 2) "Experiment Verified ✓" else "Needs ≥ 2 Observation points",
                                            fontSize = 12.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = if (observationRows.size >= 2) Color(0xFF34D399) else Color(0xFFFBBF24)
                                        )
                                    }
                                }
                            }
                        }

                        // Forward to Quiz
                        Button(
                            onClick = { selectedTab = ExperimentTab.ASSESSMENT },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("proceed_to_quiz_btn"),
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF007A87)),
                            shape = RoundedCornerShape(10.dp)
                        ) {
                            Text("Next: 6. Conceptual Assessment Quiz ➔", fontWeight = FontWeight.Bold)
                        }
                    }
                }

                // TAB 6: ASSESSMENT QUIZ
                ExperimentTab.ASSESSMENT -> {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .verticalScroll(rememberScrollState())
                            .padding(bottom = 60.dp),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = Strings.pick(
                                    currentLanguage,
                                    "Conceptual Self-Grading Assessment",
                                    "ಸ್ವಯಂ ಮೌಲ್ಯಮಾಪನ ರಸಪ್ರಶ್ನೆ (Conceptual Assessment)",
                                    "स्व-मूल्यांकन प्रश्नोत्तरी (Conceptual Assessment)"
                                ),
                                fontWeight = FontWeight.Bold,
                                fontSize = 14.sp,
                                color = Color(0xFFE2E8F0),
                                modifier = Modifier.weight(1f)
                            )
                            if (isTeacher) {
                                OutlinedButton(
                                    onClick = { showTeacherKey = !showTeacherKey },
                                    shape = RoundedCornerShape(8.dp),
                                    modifier = Modifier.testTag("teacher_answer_key_toggle")
                                ) {
                                    Text(
                                        text = if (showTeacherKey) "Hide Key" else Strings.get("teacher_answer_key", currentLanguage),
                                        fontSize = 11.sp,
                                        color = Color(0xFFA5B4FC)
                                    )
                                }
                            }
                        }

                        // Quiz Questions
                        experiment.quizQuestions.forEachIndexed { qIdx, question ->
                            val qText = Strings.pick(currentLanguage, question.questionEn, question.questionKn, question.questionHi)
                            val options = when (currentLanguage) {
                                AppLanguage.KN -> question.optionsKn
                                AppLanguage.HI -> question.optionsHi
                                AppLanguage.EN -> question.optionsEn
                            }
                            val explanation = Strings.pick(currentLanguage, question.explanationEn, question.explanationKn, question.explanationHi)
                            val userChoice = selectedAnswers[question.id]
                            val revealAnswers = quizSubmitted || (isTeacher && showTeacherKey)

                            Card(
                                shape = RoundedCornerShape(14.dp),
                                colors = CardDefaults.cardColors(containerColor = Color(0xFF0F172A)),
                                border = androidx.compose.foundation.BorderStroke(1.dp, Color(0xFF1E293B)),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Text(
                                        text = "Q${qIdx + 1}. $qText",
                                        fontWeight = FontWeight.Bold,
                                        fontSize = 13.sp,
                                        color = Color(0xFFF1F5F9),
                                        lineHeight = 18.sp
                                    )

                                    Spacer(modifier = Modifier.height(10.dp))

                                    options.forEachIndexed { optIdx, optText ->
                                        val isSelected = userChoice == optIdx
                                        val isCorrect = question.correctIndex == optIdx

                                        val optBgColor = when {
                                            revealAnswers && isCorrect -> Color(0xFF065F46)
                                            quizSubmitted && isSelected && !isCorrect -> Color(0xFF7F1D1D)
                                            isSelected -> Color(0xFF007A87).copy(alpha = 0.4f)
                                            else -> Color(0xFF1E293B)
                                        }

                                        val optBorderColor = when {
                                            revealAnswers && isCorrect -> Color(0xFF10B981)
                                            quizSubmitted && isSelected && !isCorrect -> Color(0xFFEF4444)
                                            isSelected -> Color(0xFF00E5FF)
                                            else -> Color(0xFF334155)
                                        }

                                        Box(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .padding(vertical = 4.dp)
                                                .background(optBgColor, RoundedCornerShape(8.dp))
                                                .border(1.dp, optBorderColor, RoundedCornerShape(8.dp))
                                                .clickable(enabled = !quizSubmitted) {
                                                    selectedAnswers[question.id] = optIdx
                                                }
                                                .padding(horizontal = 12.dp, vertical = 8.dp)
                                        ) {
                                            Row(verticalAlignment = Alignment.CenterVertically) {
                                                Text(
                                                    text = "${('A' + optIdx)}. $optText",
                                                    fontSize = 12.sp,
                                                    color = Color.White,
                                                    modifier = Modifier.weight(1f)
                                                )
                                                if (revealAnswers && isCorrect) {
                                                    Icon(Icons.Default.Check, contentDescription = "Correct", tint = Color(0xFFA7F3D0), modifier = Modifier.size(16.dp))
                                                }
                                            }
                                        }
                                    }

                                    // Explanation display post-submission or in Teacher Key mode
                                    if (revealAnswers) {
                                        Spacer(modifier = Modifier.height(8.dp))
                                        Box(
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .background(Color(0xFF0B192C), RoundedCornerShape(6.dp))
                                                .padding(8.dp)
                                        ) {
                                            Text(
                                                text = "Explanation: $explanation",
                                                fontSize = 11.sp,
                                                color = Color(0xFF90CDF4),
                                                lineHeight = 15.sp
                                            )
                                        }
                                    }
                                }
                            }
                        }

                        // Submit or Score Summary
                        if (!quizSubmitted) {
                            Button(
                                onClick = {
                                    quizSubmitted = true
                                    val total = experiment.quizQuestions.size
                                    val correct = experiment.quizQuestions.count { selectedAnswers[it.id] == it.correctIndex }
                                    val pct = if (total > 0) (correct * 100) / total else 0
                                    onExperimentCompleted(pct)
                                },
                                enabled = selectedAnswers.size == experiment.quizQuestions.size,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("submit_quiz_btn"),
                                colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF007A87)),
                                shape = RoundedCornerShape(10.dp)
                            ) {
                                Text(Strings.get("submit_answers", currentLanguage), fontWeight = FontWeight.Bold)
                            }
                        } else {
                            val total = experiment.quizQuestions.size
                            val correct = experiment.quizQuestions.count { selectedAnswers[it.id] == it.correctIndex }
                            val scorePercent = if (total > 0) (correct * 100) / total else 0

                            Card(
                                shape = RoundedCornerShape(16.dp),
                                colors = CardDefaults.cardColors(containerColor = Color(0xFF0B1F33)),
                                border = androidx.compose.foundation.BorderStroke(1.5.dp, Color(0xFF00E5FF)),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(
                                    modifier = Modifier.padding(16.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Text(
                                        text = "${Strings.get("quiz_score", currentLanguage)}: $correct / $total ($scorePercent%)",
                                        fontWeight = FontWeight.ExtraBold,
                                        fontSize = 16.sp,
                                        color = if (scorePercent >= 60) Color(0xFF34D399) else Color(0xFFFBBF24)
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = if (scorePercent >= 60) "Congratulations! Experiment module completed & logged offline." else "Review the conceptual explanations and retake to master.",
                                        fontSize = 11.sp,
                                        color = Color(0xFFCBD5E1),
                                        textAlign = androidx.compose.ui.text.style.TextAlign.Center
                                    )
                                    Spacer(modifier = Modifier.height(12.dp))
                                    OutlinedButton(
                                        onClick = {
                                            selectedAnswers.clear()
                                            quizSubmitted = false
                                        },
                                        shape = RoundedCornerShape(8.dp)
                                    ) {
                                        Icon(Icons.Default.Refresh, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(Strings.get("retake_quiz", currentLanguage), fontSize = 11.sp)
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
